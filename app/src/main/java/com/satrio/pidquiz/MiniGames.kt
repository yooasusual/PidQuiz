package com.satrio.pidquiz

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import kotlinx.coroutines.delay
import kotlin.math.sin
import kotlin.random.Random

/* =========================================================================
   1. MINI-GAME: SCIENCE LINK SMA (Hubungkan Konsep dengan Garis Laser)
   ========================================================================= */
@Composable
fun ScienceLinkGameScreen(
    category: Category,
    onBack: () -> Unit
) {
    val pairs = remember(category) {
        SmaGameBank.linkPairs
            .filter { it.category == category }
            .ifEmpty { SmaGameBank.linkPairs.take(4) }
            .shuffled()
            .take(4)
    }
    val rightColumnItems = remember(pairs) { pairs.shuffled() }

    var selectedLeftId by remember { mutableStateOf<Int?>(null) }
    var matchedIds by remember { mutableStateOf(setOf<Int>()) }
    var wrongShake by remember { mutableStateOf(false) }
    var burstTrigger by remember { mutableIntStateOf(0) }

    val leftAnchors = remember { mutableStateMapOf<Int, Offset>() }
    val rightAnchors = remember { mutableStateMapOf<Int, Offset>() }

    LaunchedEffect(wrongShake) {
        if (wrongShake) {
            delay(300)
            wrongShake = false
        }
    }

    val isCompleted = matchedIds.size == pairs.size

    Box(Modifier.fillMaxSize()) {
        ScreenFrame("🔗 ScienceLink — ${category.title}", onBack) {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (isCompleted) "🎉 Hebat! Semua konsep terhubung!"
                    else "Sentuh kartu di kiri, lalu pasangkan dengan konsepnya di kanan.",
                    fontSize = tx(28),
                    fontWeight = FontWeight.SemiBold,
                    color = if (isCompleted) Palette.Correct else Palette.TextSoft
                )
                Box(
                    Modifier
                        .clip(RoundedCornerShape(dx(20)))
                        .background(Palette.Accent)
                        .padding(horizontal = dx(24), vertical = dx(8))
                ) {
                    Text(
                        "Terhubung: ${matchedIds.size} / ${pairs.size}",
                        fontSize = tx(28),
                        fontWeight = FontWeight.Bold,
                        color = Palette.TextDark
                    )
                }
            }

            Spacer(Modifier.height(dx(24)))

            Box(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .shakeOnTrue(wrongShake)
            ) {
                // Canvas garis laser penghubung
                val activeLines = matchedIds.mapNotNull { id ->
                    val s = leftAnchors[id]
                    val e = rightAnchors[id]
                    if (s != null && e != null) s to e else null
                }
                LaserConnectionCanvas(connections = activeLines)

                Row(
                    Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Kolom Kiri
                    Column(
                        Modifier.weight(1f).fillMaxHeight(),
                        verticalArrangement = Arrangement.SpaceEvenly
                    ) {
                        pairs.forEachIndexed { idx, item ->
                            val matched = item.id in matchedIds
                            val selected = selectedLeftId == item.id
                            LinkNodeCard(
                                text = item.leftText,
                                isMatched = matched,
                                isSelected = selected,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(end = dx(72))
                                    .entrance(idx + 1)
                                    .onGloballyPositioned { coords ->
                                        val pos = coords.positionInParent()
                                        leftAnchors[item.id] = Offset(
                                            x = pos.x + coords.size.width,
                                            y = pos.y + coords.size.height / 2f
                                        )
                                    },
                                onClick = {
                                    if (!matched) selectedLeftId = item.id
                                }
                            )
                        }
                    }

                    // Kolom Kanan
                    Column(
                        Modifier.weight(1f).fillMaxHeight(),
                        verticalArrangement = Arrangement.SpaceEvenly
                    ) {
                        rightColumnItems.forEachIndexed { idx, item ->
                            val matched = item.id in matchedIds
                            LinkNodeCard(
                                text = item.rightText,
                                isMatched = matched,
                                isSelected = false,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = dx(72))
                                    .entrance(idx + 1)
                                    .onGloballyPositioned { coords ->
                                        val pos = coords.positionInParent()
                                        rightAnchors[item.id] = Offset(
                                            x = pos.x,
                                            y = pos.y + coords.size.height / 2f
                                        )
                                    },
                                onClick = {
                                    val leftId = selectedLeftId
                                    if (leftId != null && !matched) {
                                        if (leftId == item.id) {
                                            matchedIds = matchedIds + item.id
                                            selectedLeftId = null
                                            burstTrigger++
                                        } else {
                                            wrongShake = true
                                            selectedLeftId = null
                                        }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }

        Confetti(trigger = burstTrigger, rain = isCompleted)
    }
}

@Composable
private fun LinkNodeCard(
    text: String,
    isMatched: Boolean,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val bg = when {
        isMatched -> Palette.CorrectBg
        isSelected -> Color(0xFFBBDEFB)
        else -> Color.White
    }
    val border = when {
        isMatched -> Palette.Correct
        isSelected -> Palette.Accent
        else -> Palette.Primary
    }
    val shape = RoundedCornerShape(dx(22))
    Box(
        modifier = modifier
            .height(dx(105))
            .pulseOnTrue(isMatched)
            .bounceClickable(enabled = !isMatched, onClick = onClick)
            .clip(shape)
            .background(bg)
            .border(BorderStroke(dx(4), border), shape)
            .padding(horizontal = dx(20)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (isMatched) "✔ $text" else text,
            fontSize = tx(30),
            fontWeight = FontWeight.Bold,
            color = Palette.TextDark,
            textAlign = TextAlign.Center
        )
    }
}

/* =========================================================================
   2. MINI-GAME: PERANG ANTARIKSA (Duel 2 Tim Layar Sentuh IFP)
   ========================================================================= */
@Composable
fun SpaceDuelGameScreen(onBack: () -> Unit) {
    var battleBalance by remember { mutableFloatStateOf(0.5f) }
    val animatedBalance by animateFloatAsState(
        targetValue = battleBalance,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "battleBalance"
    )
    var problem by remember { mutableStateOf(nextDuelProblem()) }
    var winTrigger by remember { mutableIntStateOf(0) }

    val winner = when {
        battleBalance <= 0.05f -> "TIM BIRU MENANG! 🚀🔵"
        battleBalance >= 0.95f -> "TIM MERAH MENANG! 🚀🔴"
        else -> null
    }

    Box(Modifier.fillMaxSize()) {
        ScreenFrame("🚀 Perang Antariksa — Duel Numerasi SMA", onBack) {
            // Arena Animasi Roket
            RocketBattleArena(
                progress = animatedBalance,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dx(130))
                    .clip(RoundedCornerShape(dx(24)))
                    .border(BorderStroke(dx(3), Palette.PrimaryDark), RoundedCornerShape(dx(24)))
            )

            Spacer(Modifier.height(dx(20)))

            if (winner != null) {
                Column(
                    Modifier.weight(1f).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Mascot(MascotMood.CHEER, Modifier.size(dx(180)))
                    Spacer(Modifier.height(dx(16)))
                    Text(winner, fontSize = tx(52), fontWeight = FontWeight.ExtraBold, color = Palette.PrimaryDark)
                    Spacer(Modifier.height(dx(24)))
                    AppButton("🔁  Duel Ulang", {
                        battleBalance = 0.5f
                        problem = nextDuelProblem()
                    })
                }
            } else {
                // Panel Soal Tengah
                Box(
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(dx(24)))
                        .background(Palette.Primary)
                        .padding(dx(24)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = problem.first,
                        fontSize = tx(42),
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(Modifier.height(dx(20)))

                // Panel Kontrol 2 Tim (Kiri vs Kanan)
                Row(
                    Modifier.weight(1f).fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(dx(32))
                ) {
                    // Tim Biru (Mendorong ke kanan -> battleBalance berkurang)
                    DuelTeamPanel(
                        teamTitle = "🔵 TIM BIRU",
                        teamColor = Color(0xFF1565C0),
                        options = problem.second,
                        correctAnswer = problem.third,
                        onCorrect = {
                            battleBalance = (battleBalance - 0.15f).coerceIn(0f, 1f)
                            winTrigger++
                            problem = nextDuelProblem()
                        },
                        onWrong = {
                            battleBalance = (battleBalance + 0.06f).coerceIn(0f, 1f)
                        },
                        modifier = Modifier.weight(1f).fillMaxHeight()
                    )

                    // Tim Merah (Mendorong ke kiri -> battleBalance bertambah)
                    DuelTeamPanel(
                        teamTitle = "🔴 TIM MERAH",
                        teamColor = Color(0xFFC62828),
                        options = problem.second,
                        correctAnswer = problem.third,
                        onCorrect = {
                            battleBalance = (battleBalance + 0.15f).coerceIn(0f, 1f)
                            winTrigger++
                            problem = nextDuelProblem()
                        },
                        onWrong = {
                            battleBalance = (battleBalance - 0.06f).coerceIn(0f, 1f)
                        },
                        modifier = Modifier.weight(1f).fillMaxHeight()
                    )
                }
            }
        }

        Confetti(trigger = if (winner != null) 1 else 0, rain = true)
    }
}

@Composable
private fun DuelTeamPanel(
    teamTitle: String,
    teamColor: Color,
    options: List<String>,
    correctAnswer: String,
    onCorrect: () -> Unit,
    onWrong: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(dx(28)))
            .background(Color.White)
            .border(BorderStroke(dx(4), teamColor), RoundedCornerShape(dx(28)))
            .padding(dx(20)),
        verticalArrangement = Arrangement.spacedBy(dx(14)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(teamTitle, fontSize = tx(32), fontWeight = FontWeight.ExtraBold, color = teamColor)
        options.forEach { opt ->
            AppButton(
                text = opt,
                onClick = {
                    if (opt == correctAnswer) onCorrect() else onWrong()
                },
                container = teamColor,
                modifier = Modifier.fillMaxWidth().weight(1f)
            )
        }
    }
}

private fun nextDuelProblem(): Triple<String, List<String>, String> {
    val questions = listOf(
        Triple("²log 32 + ³log 27 = ?", listOf("7", "8", "9"), "8"),
        Triple("Turunan f(x) = 3x² + 4x di x = 2", listOf("12", "16", "20"), "16"),
        Triple("Gaya (F) jika m = 5 kg dan a = 6 m/s²", listOf("11 N", "30 N", "1,2 N"), "30 N"),
        Triple("pH larutan HCl 0,001 M adalah...", listOf("2", "3", "11"), "3"),
        Triple("sin 90° + cos 0° = ?", listOf("0", "1", "2"), "2"),
        Triple("Hasil dari 2⁶ - 3³ = ?", listOf("37", "27", "45"), "37")
    )
    val picked = questions.random()
    return Triple(picked.first, picked.second.shuffled(), picked.third)
}

/* =========================================================================
   3. MINI-GAME: KETAPEL TARGET JAWABAN (Gelembung Bergerak + Combo)
   ========================================================================= */
@Composable
fun TargetBlitzGameScreen(
    category: Category,
    onBack: () -> Unit
) {
    val pool = remember(category) {
        SmaGameBank.targetChallenges
            .filter { it.category == category }
            .ifEmpty { SmaGameBank.targetChallenges }
            .shuffled()
    }
    var qIndex by remember { mutableIntStateOf(0) }
    val current = pool[qIndex % pool.size]
    val options = remember(qIndex) { (current.distractors + current.correctAnswer).shuffled() }

    var score by remember { mutableIntStateOf(0) }
    var combo by remember { mutableIntStateOf(0) }
    var timeLeft by remember { mutableIntStateOf(45) }
    var burstTrigger by remember { mutableIntStateOf(0) }
    var wrongShake by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1000)
            timeLeft--
        }
    }

    LaunchedEffect(wrongShake) {
        if (wrongShake) {
            delay(300)
            wrongShake = false
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "bubbleMotion")
    val wave by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(3200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wave"
    )

    Box(Modifier.fillMaxSize()) {
        ScreenFrame("🎯 Ketapel Target — ${category.title}", onBack) {
            // Bar Status Atas
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    Modifier
                        .clip(RoundedCornerShape(dx(20)))
                        .background(if (timeLeft <= 10) Palette.Wrong else Palette.PrimaryDark)
                        .padding(horizontal = dx(24), vertical = dx(8))
                ) {
                    Text("⏱️ Waktu: ${timeLeft}d", fontSize = tx(30), fontWeight = FontWeight.Bold, color = Color.White)
                }

                ComboBadge(combo = combo)

                Box(
                    Modifier
                        .clip(RoundedCornerShape(dx(20)))
                        .background(Palette.Accent)
                        .padding(horizontal = dx(24), vertical = dx(8))
                ) {
                    Text("Skor: $score", fontSize = tx(30), fontWeight = FontWeight.Bold, color = Palette.TextDark)
                }
            }

            Spacer(Modifier.height(dx(20)))

            if (timeLeft <= 0) {
                Column(
                    Modifier.weight(1f).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Mascot(MascotMood.CHEER, Modifier.size(dx(180)))
                    Text("Waktu Habis!", fontSize = tx(52), fontWeight = FontWeight.Bold, color = Palette.PrimaryDark)
                    Text("Skor Akhir Ketapel Target: $score", fontSize = tx(36), color = Palette.TextSoft)
                    Spacer(Modifier.height(dx(24)))
                    AppButton("🔁  Main Lagi", {
                        score = 0
                        combo = 0
                        timeLeft = 45
                        qIndex = 0
                    })
                }
            } else {
                // Soal Target
                Box(
                    Modifier
                        .fillMaxWidth()
                        .shakeOnTrue(wrongShake)
                        .clip(RoundedCornerShape(dx(24)))
                        .background(Palette.Primary)
                        .padding(dx(24)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(current.prompt, fontSize = tx(38), fontWeight = FontWeight.Bold, color = Color.White, textAlign = TextAlign.Center)
                }

                Spacer(Modifier.height(dx(20)))

                // Arena Target Melayang
                BoxWithConstraints(
                    Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(dx(28)))
                        .background(Color.White.copy(alpha = 0.7f))
                        .border(BorderStroke(dx(3), Palette.Primary), RoundedCornerShape(dx(28)))
                ) {
                    val bubbleColors = listOf(Color(0xFF1E88E5), Color(0xFF8E24AA), Color(0xFF00897B), Color(0xFFEF6C00))
                    val slotWidth = maxWidth / 4

                    options.forEachIndexed { i, opt ->
                        val dyOffset = dx((sin(wave + i * 1.5f) * 45).toInt())
                        val baseX = slotWidth * i + (slotWidth - dx(220)) / 2
                        val baseY = (maxHeight - dx(220)) / 2 + dyOffset

                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .offset(x = baseX.coerceAtLeast(dx(8)), y = baseY.coerceAtLeast(dx(8)))
                                .size(dx(220))
                                .bounceClickable {
                                    if (opt == current.correctAnswer) {
                                        combo++
                                        score += 15 + (combo * 5)
                                        burstTrigger++
                                        qIndex++
                                    } else {
                                        combo = 0
                                        wrongShake = true
                                    }
                                }
                                .clip(CircleShape)
                                .background(bubbleColors[i % bubbleColors.size])
                                .border(BorderStroke(dx(6), Color.White), CircleShape)
                                .padding(dx(16))
                        ) {
                            Text(
                                text = opt,
                                fontSize = tx(30),
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }

        Confetti(trigger = burstTrigger)
    }
}