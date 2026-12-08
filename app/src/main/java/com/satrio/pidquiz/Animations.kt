package com.satrio.pidquiz

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin
import kotlin.random.Random

/* ============================ SKALA LAYAR IFP ============================ */

val LocalScale = compositionLocalOf { 1f }

@Composable
fun rememberUiScale(): Float {
    val cfg = LocalConfiguration.current
    return min(cfg.screenWidthDp / 1280f, cfg.screenHeightDp / 720f).coerceIn(0.4f, 4f)
}

@Composable
fun dx(v: Int): Dp = (v * LocalScale.current).dp

@Composable
fun tx(v: Int): TextUnit = (v * LocalScale.current).sp

/* ============================ MODIFIER EXTENSIONS ============================ */

fun Modifier.entrance(index: Int = 0, key: Any? = null): Modifier = composed {
    var visible by remember(key) { mutableStateOf(false) }
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 350, delayMillis = index * 50, easing = FastOutSlowInEasing),
        label = "entranceAlpha"
    )
    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.92f,
        animationSpec = spring(dampingRatio = 0.7f, stiffness = Spring.StiffnessLow),
        label = "entranceScale"
    )
    val offsetY by animateFloatAsState(
        targetValue = if (visible) 0f else 30f,
        animationSpec = spring(dampingRatio = 0.7f, stiffness = Spring.StiffnessLow),
        label = "entranceOffsetY"
    )
    LaunchedEffect(key) {
        visible = true
    }
    this.graphicsLayer {
        this.alpha = alpha
        scaleX = scale
        scaleY = scale
        translationY = offsetY
    }
}

fun Modifier.floating(dy: Dp = 8.dp, durationMs: Int = 2000, delayMs: Int = 0): Modifier = composed {
    val infiniteTransition = rememberInfiniteTransition(label = "floating")
    val dyPx = with(LocalDensity.current) { dy.toPx() }
    val offsetY by infiniteTransition.animateFloat(
        initialValue = -dyPx,
        targetValue = dyPx,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMs, delayMillis = delayMs, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatingY"
    )
    this.graphicsLayer {
        translationY = offsetY
    }
}

fun Modifier.bounceClickable(
    enabled: Boolean = true,
    onClick: () -> Unit
): Modifier = composed {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.94f else 1f,
        animationSpec = spring(dampingRatio = 0.5f, stiffness = Spring.StiffnessMedium),
        label = "bounceClickScale"
    )
    this
        .graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
        .clickable(
            interactionSource = interactionSource,
            indication = null,
            enabled = enabled,
            onClick = onClick
        )
}

fun Modifier.shakeOnTrue(condition: Boolean): Modifier = composed {
    val anim = remember { Animatable(0f) }
    LaunchedEffect(condition) {
        if (condition) {
            val keyframes = listOf(0f, -18f, 18f, -12f, 12f, -6f, 6f, 0f)
            for (x in keyframes) {
                anim.animateTo(x, tween(35))
            }
        } else {
            anim.snapTo(0f)
        }
    }
    this.graphicsLayer {
        translationX = anim.value
    }
}

fun Modifier.pulseOnTrue(condition: Boolean): Modifier = composed {
    val scale = remember { Animatable(1f) }
    LaunchedEffect(condition) {
        if (condition) {
            scale.animateTo(1.12f, spring(dampingRatio = 0.4f, stiffness = Spring.StiffnessHigh))
            scale.animateTo(1f, spring(dampingRatio = 0.6f, stiffness = Spring.StiffnessMedium))
        } else {
            scale.snapTo(1f)
        }
    }
    this.graphicsLayer {
        scaleX = scale.value
        scaleY = scale.value
    }
}

/* ============================ VISUAL COMPONENTS ============================ */

enum class MascotMood { IDLE, CHEER, SAD }

@Composable
fun Mascot(mood: MascotMood, modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "mascotBreathe")
    val bounceY by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -6f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "mascotBounce"
    )

    val moodScale by animateFloatAsState(
        targetValue = when (mood) {
            MascotMood.CHEER -> 1.08f
            MascotMood.SAD -> 0.95f
            MascotMood.IDLE -> 1.0f
        },
        animationSpec = spring(dampingRatio = 0.5f, stiffness = Spring.StiffnessLow),
        label = "mascotMoodScale"
    )

    Box(
        modifier = modifier
            .graphicsLayer {
                translationY = bounceY
                scaleX = moodScale
                scaleY = moodScale
            },
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w / 2f
            val cy = h / 2f
            val r = minOf(w, h) * 0.42f

            drawCircle(
                color = Color.Black.copy(alpha = 0.12f),
                radius = r * 0.88f,
                center = Offset(cx, cy + r * 0.85f)
            )

            val bodyGradient = when (mood) {
                MascotMood.CHEER -> Brush.radialGradient(
                    colors = listOf(Color(0xFFFFD54F), Color(0xFFFF8F00)),
                    center = Offset(cx - r * 0.2f, cy - r * 0.2f),
                    radius = r * 1.5f
                )
                MascotMood.SAD -> Brush.radialGradient(
                    colors = listOf(Color(0xFF90CAF9), Color(0xFF1565C0)),
                    center = Offset(cx - r * 0.2f, cy - r * 0.2f),
                    radius = r * 1.5f
                )
                MascotMood.IDLE -> Brush.radialGradient(
                    colors = listOf(Color(0xFF4FC3F7), Color(0xFF0277BD)),
                    center = Offset(cx - r * 0.2f, cy - r * 0.2f),
                    radius = r * 1.5f
                )
            }
            drawCircle(brush = bodyGradient, radius = r, center = Offset(cx, cy))

            val cheekColor = Color(0xFFFF80AB).copy(alpha = 0.55f)
            drawCircle(color = cheekColor, radius = r * 0.15f, center = Offset(cx - r * 0.48f, cy + r * 0.14f))
            drawCircle(color = cheekColor, radius = r * 0.15f, center = Offset(cx + r * 0.48f, cy + r * 0.14f))

            val eyeRadius = r * 0.14f
            val leftEye = Offset(cx - r * 0.3f, cy - r * 0.1f)
            val rightEye = Offset(cx + r * 0.3f, cy - r * 0.1f)

            when (mood) {
                MascotMood.CHEER -> {
                    val pathL = Path().apply {
                        moveTo(leftEye.x - eyeRadius, leftEye.y + eyeRadius * 0.4f)
                        quadraticTo(leftEye.x, leftEye.y - eyeRadius * 0.9f, leftEye.x + eyeRadius, leftEye.y + eyeRadius * 0.4f)
                    }
                    val pathR = Path().apply {
                        moveTo(rightEye.x - eyeRadius, rightEye.y + eyeRadius * 0.4f)
                        quadraticTo(rightEye.x, rightEye.y - eyeRadius * 0.9f, rightEye.x + eyeRadius, rightEye.y + eyeRadius * 0.4f)
                    }
                    drawPath(pathL, color = Color.White, style = Stroke(width = r * 0.08f))
                    drawPath(pathR, color = Color.White, style = Stroke(width = r * 0.08f))
                }
                MascotMood.SAD -> {
                    val pathL = Path().apply {
                        moveTo(leftEye.x - eyeRadius, leftEye.y - eyeRadius * 0.3f)
                        quadraticTo(leftEye.x, leftEye.y + eyeRadius * 0.8f, leftEye.x + eyeRadius, leftEye.y - eyeRadius * 0.3f)
                    }
                    val pathR = Path().apply {
                        moveTo(rightEye.x - eyeRadius, rightEye.y - eyeRadius * 0.3f)
                        quadraticTo(rightEye.x, rightEye.y + eyeRadius * 0.8f, rightEye.x + eyeRadius, rightEye.y - eyeRadius * 0.3f)
                    }
                    drawPath(pathL, color = Color.White, style = Stroke(width = r * 0.08f))
                    drawPath(pathR, color = Color.White, style = Stroke(width = r * 0.08f))
                }
                MascotMood.IDLE -> {
                    drawCircle(color = Color.White, radius = eyeRadius * 1.3f, center = leftEye)
                    drawCircle(color = Color.White, radius = eyeRadius * 1.3f, center = rightEye)
                    drawCircle(color = Color(0xFF1A237E), radius = eyeRadius * 0.7f, center = leftEye)
                    drawCircle(color = Color(0xFF1A237E), radius = eyeRadius * 0.7f, center = rightEye)
                    drawCircle(color = Color.White, radius = eyeRadius * 0.25f, center = Offset(leftEye.x - eyeRadius * 0.2f, leftEye.y - eyeRadius * 0.2f))
                    drawCircle(color = Color.White, radius = eyeRadius * 0.25f, center = Offset(rightEye.x - eyeRadius * 0.2f, rightEye.y - eyeRadius * 0.2f))
                }
            }

            val mouthPath = Path()
            when (mood) {
                MascotMood.CHEER -> {
                    mouthPath.moveTo(cx - r * 0.24f, cy + r * 0.22f)
                    mouthPath.quadraticTo(cx, cy + r * 0.55f, cx + r * 0.24f, cy + r * 0.22f)
                    drawPath(mouthPath, color = Color.White, style = Stroke(width = r * 0.08f))
                }
                MascotMood.SAD -> {
                    mouthPath.moveTo(cx - r * 0.2f, cy + r * 0.42f)
                    mouthPath.quadraticTo(cx, cy + r * 0.24f, cx + r * 0.2f, cy + r * 0.42f)
                    drawPath(mouthPath, color = Color.White, style = Stroke(width = r * 0.08f))
                }
                MascotMood.IDLE -> {
                    mouthPath.moveTo(cx - r * 0.18f, cy + r * 0.25f)
                    mouthPath.quadraticTo(cx, cy + r * 0.42f, cx + r * 0.18f, cy + r * 0.25f)
                    drawPath(mouthPath, color = Color.White, style = Stroke(width = r * 0.07f))
                }
            }
        }
    }
}

@Composable
fun AnimatedBackground(dark: Boolean) {
    val infiniteTransition = rememberInfiniteTransition(label = "bgAnim")
    val shift by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 2f * Math.PI.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(14000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "bgShift"
    )

    val bgGradient = if (dark) {
        Brush.verticalGradient(listOf(Color(0xFF0F2460), Color(0xFF09143C)))
    } else {
        Palette.Background
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgGradient)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val orbColor = if (dark) Color(0x1AFFFFFF) else Color(0x1F1A3A8A)

            for (i in 0..4) {
                val phase = shift + i * 1.25f
                val cx = w * (0.2f + 0.6f * ((sin(phase) + 1f) / 2f))
                val cy = h * (0.2f + 0.6f * ((cos(phase * 0.8f) + 1f) / 2f))
                val radius = minOf(w, h) * (0.15f + 0.08f * sin(phase * 1.3f))
                drawCircle(
                    color = orbColor,
                    radius = radius,
                    center = Offset(cx, cy)
                )
            }
        }
    }
}

@Composable
fun PointsPopup(text: String, trigger: Int, modifier: Modifier = Modifier) {
    val animY = remember { Animatable(0f) }
    val animAlpha = remember { Animatable(0f) }

    LaunchedEffect(trigger) {
        if (trigger > 0) {
            animY.snapTo(0f)
            animAlpha.snapTo(1f)
            animY.animateTo(-60f, tween(800, easing = FastOutSlowInEasing))
            animAlpha.animateTo(0f, tween(400))
        }
    }

    if (animAlpha.value > 0f) {
        Text(
            text = text,
            fontSize = tx(36),
            fontWeight = FontWeight.ExtraBold,
            color = Palette.Correct,
            modifier = modifier
                .graphicsLayer {
                    translationY = animY.value
                    alpha = animAlpha.value
                }
        )
    }
}

private data class ConfettiParticle(
    var x: Float,
    var y: Float,
    var vx: Float,
    var vy: Float,
    val color: Color,
    val size: Float,
    var rotation: Float,
    val vRot: Float,
    val isCircle: Boolean
)

@Composable
fun Confetti(
    trigger: Int,
    originX: Float = 0.5f,
    originY: Float = 0.5f,
    rain: Boolean = false,
    modifier: Modifier = Modifier
) {
    val particles = remember { mutableStateListOf<ConfettiParticle>() }
    val colors = remember {
        listOf(
            Color(0xFFFF5252), Color(0xFFFF4081), Color(0xFFE040FB),
            Color(0xFF7C4DFF), Color(0xFF536DFE), Color(0xFF448AFF),
            Color(0xFF1DE9B6), Color(0xFF76FF03), Color(0xFFFFD700),
            Color(0xFFFF9100)
        )
    }

    LaunchedEffect(trigger) {
        if (trigger > 0) {
            particles.clear()
            val count = if (rain) 70 else 45
            for (i in 0 until count) {
                val color = colors[i % colors.size]
                val particleSize = Random.nextFloat() * 16f + 12f
                val isCircle = Random.nextBoolean()
                val rot = Random.nextFloat() * 360f
                val vRot = (Random.nextFloat() - 0.5f) * 20f

                if (rain) {
                    particles.add(
                        ConfettiParticle(
                            x = Random.nextFloat(),
                            y = -0.1f - Random.nextFloat() * 0.3f,
                            vx = (Random.nextFloat() - 0.5f) * 0.003f,
                            vy = Random.nextFloat() * 0.012f + 0.008f,
                            color = color,
                            size = particleSize,
                            rotation = rot,
                            vRot = vRot,
                            isCircle = isCircle
                        )
                    )
                } else {
                    val angle = Random.nextFloat() * 2f * Math.PI.toFloat()
                    val speed = Random.nextFloat() * 0.025f + 0.01f
                    particles.add(
                        ConfettiParticle(
                            x = originX,
                            y = originY,
                            vx = cos(angle) * speed,
                            vy = sin(angle) * speed - 0.015f,
                            color = color,
                            size = particleSize,
                            rotation = rot,
                            vRot = vRot,
                            isCircle = isCircle
                        )
                    )
                }
            }

            val gravity = if (rain) 0.0002f else 0.0008f
            val startTime = System.currentTimeMillis()
            while (isActive && System.currentTimeMillis() - startTime < 3000) {
                particles.forEach { p ->
                    p.x += p.vx
                    p.y += p.vy
                    p.vy += gravity
                    p.rotation += p.vRot
                }
                delay(16)
            }
            particles.clear()
        }
    }

    if (particles.isNotEmpty()) {
        Canvas(modifier = modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            particles.forEach { p ->
                val px = p.x * w
                val py = p.y * h
                if (px in -50f..w + 50f && py in -50f..h + 50f) {
                    withTransform({
                        translate(px, py)
                        rotate(p.rotation, Offset.Zero)
                    }) {
                        if (p.isCircle) {
                            drawCircle(color = p.color, radius = p.size / 2)
                        } else {
                            drawRect(
                                color = p.color,
                                topLeft = Offset(-p.size / 2, -p.size / 2),
                                size = Size(p.size, p.size * 0.7f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StarRating(stars: Int, modifier: Modifier = Modifier) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(dx(12))) {
        for (i in 1..3) {
            val filled = i <= stars
            val scale by animateFloatAsState(
                targetValue = if (filled) 1.1f else 0.9f,
                animationSpec = spring(dampingRatio = 0.5f, stiffness = Spring.StiffnessLow),
                label = "starScale"
            )
            Text(
                text = if (filled) "★" else "☆",
                fontSize = tx(72),
                color = if (filled) Palette.Accent else Color(0xFFBDBDBD),
                modifier = Modifier.graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
            )
        }
    }
}

/* ==================== ANIMASI TAMBAHAN GAME INTERAKTIF ==================== */

@Composable
fun ComboBadge(combo: Int, modifier: Modifier = Modifier) {
    if (combo < 2) return
    val infiniteTransition = rememberInfiniteTransition(label = "comboPulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(450, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "comboScale"
    )

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .background(
                brush = Brush.horizontalGradient(listOf(Color(0xFFFF6D00), Color(0xFFD50000))),
                shape = RoundedCornerShape(dx(20))
            )
            .padding(horizontal = dx(20), vertical = dx(8)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "🔥 COMBO ${combo}x",
            fontSize = tx(26),
            fontWeight = FontWeight.ExtraBold,
            color = Color.White
        )
    }
}

@Composable
fun RocketBattleArena(
    progress: Float,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "spaceAnim")
    val starShift by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "starShift"
    )
    val flameFlicker by infiniteTransition.animateFloat(
        initialValue = 0.7f,
        targetValue = 1.3f,
        animationSpec = infiniteRepeatable(
            animation = tween(180, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "flame"
    )

    val stars = remember {
        List(28) { Triple(Random.nextFloat(), Random.nextFloat(), Random.nextFloat() * 3f + 1.5f) }
    }

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cy = h / 2f

        drawRect(
            brush = Brush.horizontalGradient(
                listOf(Color(0xFF0D47A1), Color(0xFF090D24), Color(0xFFB71C1C))
            )
        )

        stars.forEach { (sx, sy, r) ->
            val animX = ((sx + starShift) % 1f) * w
            drawCircle(
                color = Color.White.copy(alpha = 0.65f),
                radius = r,
                center = Offset(animX, sy * h)
            )
        }

        val clashX = (w * 0.15f) + (w * 0.70f * progress.coerceIn(0f, 1f))

        drawLine(
            color = Color(0xFF40C4FF),
            start = Offset(w * 0.08f, cy),
            end = Offset(clashX, cy),
            strokeWidth = 14f
        )
        drawLine(
            color = Color(0xFFFF5252),
            start = Offset(w * 0.92f, cy),
            end = Offset(clashX, cy),
            strokeWidth = 14f
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color.White, Color(0xFFFFD740), Color.Transparent),
                center = Offset(clashX, cy),
                radius = 46f * flameFlicker
            ),
            radius = 46f * flameFlicker,
            center = Offset(clashX, cy)
        )

        val blueShipX = w * 0.08f
        val bluePath = Path().apply {
            moveTo(blueShipX + 34f, cy)
            lineTo(blueShipX - 24f, cy - 24f)
            lineTo(blueShipX - 12f, cy)
            lineTo(blueShipX - 24f, cy + 24f)
            close()
        }
        drawPath(bluePath, color = Color(0xFF80D8FF))

        val redShipX = w * 0.92f
        val redPath = Path().apply {
            moveTo(redShipX - 34f, cy)
            lineTo(redShipX + 24f, cy - 24f)
            lineTo(redShipX + 12f, cy)
            lineTo(redShipX + 24f, cy + 24f)
            close()
        }
        drawPath(redPath, color = Color(0xFFFF8A80))
    }
}

@Composable
fun LaserConnectionCanvas(
    connections: List<Pair<Offset, Offset>>,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "laserFlow")
    val pulseT by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "laserPulse"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        connections.forEach { (start, end) ->
            drawLine(
                color = Color(0xFF69F0AE).copy(alpha = 0.35f),
                start = start,
                end = end,
                strokeWidth = 18f
            )
            drawLine(
                color = Color(0xFF00E676),
                start = start,
                end = end,
                strokeWidth = 7f
            )
            val px = start.x + (end.x - start.x) * pulseT
            val py = start.y + (end.y - start.y) * pulseT
            drawCircle(
                color = Color.White,
                radius = 9f,
                center = Offset(px, py)
            )
        }
    }
}