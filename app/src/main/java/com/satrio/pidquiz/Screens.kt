package com.satrio.pidquiz

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.math.min

object Palette {
    val Primary = Color(0xFF1A3A8A)
    val PrimaryDark = Color(0xFF0F2460)
    val Accent = Color(0xFFFFB300)
    val Correct = Color(0xFF2E7D32)
    val CorrectBg = Color(0xFFC8E6C9)
    val Wrong = Color(0xFFC62828)
    val WrongBg = Color(0xFFFFCDD2)
    val Orange = Color(0xFFEF6C00)
    val TextDark = Color(0xFF1B1B1F)
    val TextSoft = Color(0xFF444B66)
    val Background = Brush.verticalGradient(listOf(Color(0xFFE8EEFF), Color(0xFFF7F9FF)))
}

/* ============================== ROOT ============================== */
@Composable
fun PidQuizApp(vm: QuizViewModel, onExit: () -> Unit) {
    MaterialTheme(colorScheme = lightColorScheme(primary = Palette.Primary)) {
        CompositionLocalProvider(LocalScale provides rememberUiScale()) {
            BackHandler(enabled = vm.screen != Screen.SPLASH && vm.screen != Screen.MENU) {
                vm.back()
            }
            Box(Modifier.fillMaxSize()) {
                // Latar bergerak dipasang sekali di sini; semua halaman transparan di atasnya
                AnimatedBackground(dark = vm.screen == Screen.SPLASH)

                // Transisi antarhalaman: memudar + membesar sedikit
                AnimatedContent(
                    targetState = vm.screen,
                    modifier = Modifier.fillMaxSize(),
                    transitionSpec = {
                        (fadeIn(tween(350)) + scaleIn(initialScale = 0.96f, animationSpec = tween(350))) togetherWith
                                fadeOut(tween(200))
                    },
                    label = "screen"
                ) { screen ->
                    when (screen) {
                        Screen.SPLASH -> SplashScreen(onFinish = { vm.goTo(Screen.MENU) })
                        Screen.MENU -> MenuScreen(
                            onStart = { vm.goTo(Screen.GAME_HUB) },
                            onHelp = { vm.goTo(Screen.INSTRUCTIONS) },
                            onExit = onExit
                        )
                        Screen.GAME_HUB -> GameHubScreen(onSelectMode = { vm.selectGameMode(it) }, onBack = { vm.back() })
                        Screen.CATEGORY -> CategoryScreen(onSelect = { vm.selectCategory(it) }, onBack = { vm.back() })
                        Screen.LEVEL -> vm.category?.let { c ->
                            LevelScreen(c, onSelect = { vm.selectLevel(it) }, onBack = { vm.back() })
                        }
                        Screen.INSTRUCTIONS -> InstructionsScreen(onBack = { vm.back() })
                        Screen.QUIZ -> QuizScreen(vm)
                        Screen.MINI_GAME -> {
                            val cat = vm.category ?: Category.MATEMATIKA
                            when (vm.gameMode) {
                                GameMode.SCIENCE_LINK -> ScienceLinkGameScreen(cat, onBack = { vm.back() })
                                GameMode.SPACE_DUEL -> SpaceDuelGameScreen(onBack = { vm.back() })
                                GameMode.TARGET_BLITZ -> TargetBlitzGameScreen(cat, onBack = { vm.back() })
                                else -> vm.goTo(Screen.GAME_HUB)
                            }
                        }
                        Screen.RESULT -> ResultScreen(vm)
                    }
                }
            }
        }
    }
}

/* ========================== KOMPONEN UMUM ========================== */
@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    container: Color = Palette.Primary,
    content: Color = Color.White
) {
    // Tombol mengecil sesaat saat disentuh (umpan balik visual di layar sentuh)
    val src = remember { MutableInteractionSource() }
    val pressed by src.collectIsPressedAsState()
    val sc = animateFloatAsState(
        targetValue = if (pressed) 0.94f else 1f,
        animationSpec = spring(dampingRatio = 0.5f, stiffness = 600f),
        label = "btnPress"
    )
    Button(
        onClick = onClick,
        interactionSource = src,
        modifier = modifier
            .heightIn(min = dx(96))                           // target sentuh besar
            .graphicsLayer { scaleX = sc.value; scaleY = sc.value },
        shape = RoundedCornerShape(dx(24)),
        colors = ButtonDefaults.buttonColors(containerColor = container, contentColor = content),
        contentPadding = PaddingValues(horizontal = dx(32), vertical = dx(16))
    ) {
        Text(text, fontSize = tx(32), fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
    }
}

@Composable
fun ScreenFrame(title: String, onBack: (() -> Unit)?, content: @Composable ColumnScope.() -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(dx(40))
    ) {
        Row(Modifier.entrance(0), verticalAlignment = Alignment.CenterVertically) {
            if (onBack != null) {
                AppButton("◀ Kembali", onBack, container = Palette.Accent, content = Palette.TextDark)
                Spacer(Modifier.width(dx(32)))
            }
            Text(title, fontSize = tx(40), fontWeight = FontWeight.Bold, color = Palette.PrimaryDark)
        }
        Spacer(Modifier.height(dx(32)))
        content()
    }
}

/* =============================== SPLASH =============================== */
@Composable
fun SplashScreen(onFinish: () -> Unit) {
    val progress = remember { Animatable(0f) }
    val logo = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        progress.animateTo(1f, tween(2600, easing = LinearEasing))
        onFinish()
    }
    LaunchedEffect(Unit) {
        logo.animateTo(1f, spring(dampingRatio = 0.45f, stiffness = Spring.StiffnessLow))
    }
    Column(
        Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Mascot(
            MascotMood.IDLE,
            Modifier.size(dx(280)).graphicsLayer { scaleX = logo.value; scaleY = logo.value }
        )
        Spacer(Modifier.height(dx(8)))
        Text("Kuis Pengetahuan Umum", fontSize = tx(64), fontWeight = FontWeight.Bold,
            color = Color.White, modifier = Modifier.entrance(2))
        Text("Game Edukasi untuk Papan Interaktif Digital", fontSize = tx(32),
            color = Color(0xFFDDE6FF), modifier = Modifier.entrance(3))
        Spacer(Modifier.height(dx(40)))
        // Bar pemuatan
        Box(
            Modifier
                .width(dx(520))
                .height(dx(16))
                .clip(RoundedCornerShape(dx(8)))
                .background(Color(0x33FFFFFF))
        ) {
            Box(
                Modifier
                    .fillMaxWidth(progress.value.coerceIn(0f, 1f))
                    .fillMaxHeight()
                    .background(Palette.Accent)
            )
        }
    }
}

/* ============================ MENU UTAMA ============================ */
@Composable
fun MenuScreen(onStart: () -> Unit, onHelp: () -> Unit, onExit: () -> Unit) {
    Row(
        Modifier
            .fillMaxSize()
            .padding(dx(64)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Mascot(MascotMood.IDLE, Modifier.size(dx(240)).entrance(0))
            Text("Kuis Pengetahuan Umum", fontSize = tx(60), fontWeight = FontWeight.Bold,
                color = Palette.PrimaryDark, modifier = Modifier.entrance(1))
            Spacer(Modifier.height(dx(12)))
            Text(
                "Uji wawasanmu di ${Category.entries.size} kategori pengetahuan umum untuk siswa SMA.",
                fontSize = tx(30), color = Palette.TextSoft, modifier = Modifier.entrance(2)
            )
            Spacer(Modifier.height(dx(24)))
            // Ikon kategori yang melayang bergantian
            Row(horizontalArrangement = Arrangement.spacedBy(dx(20))) {
                Category.entries.forEachIndexed { i, c ->
                    Text(
                        c.emoji, fontSize = tx(52),
                        modifier = Modifier
                            .entrance(3 + i)
                            .floating(dx(10), 2000 + i * 300, i * 250)
                    )
                }
            }
        }
        Spacer(Modifier.width(dx(64)))
        Column(Modifier.weight(0.8f), verticalArrangement = Arrangement.spacedBy(dx(28))) {
            AppButton("▶  Mulai Bermain", onStart, Modifier.fillMaxWidth().entrance(2))
            AppButton("❓  Petunjuk Permainan", onHelp, Modifier.fillMaxWidth().entrance(3),
                container = Palette.Accent, content = Palette.TextDark)
            AppButton("✖  Keluar", onExit, Modifier.fillMaxWidth().entrance(4), container = Palette.Wrong)
        }
    }
}

/* ========================= GAME HUB (PILISAN MODE) ========================= */
@Composable
fun GameHubScreen(onSelectMode: (GameMode) -> Unit, onBack: () -> Unit) {
    ScreenFrame("Pilih Mode Permainan", onBack) {
        Column(
            Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(dx(24))
        ) {
            GameMode.entries.chunked(2).forEach { rowItems ->
                Row(
                    Modifier.weight(1f).fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(dx(24))
                ) {
                    rowItems.forEach { mode ->
                        GameModeCard(
                            mode = mode,
                            index = GameMode.entries.indexOf(mode) + 1,
                            onClick = { onSelectMode(mode) },
                            modifier = Modifier.weight(1f).fillMaxHeight()
                        )
                    }
                    repeat(2 - rowItems.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
fun GameModeCard(mode: GameMode, index: Int, onClick: () -> Unit, modifier: Modifier) {
    val shape = RoundedCornerShape(dx(28))
    Column(
        modifier
            .entrance(index)
            .bounceClickable(onClick = onClick)
            .clip(shape)
            .background(Color.White)
            .border(BorderStroke(dx(4), Palette.Primary), shape)
            .padding(dx(24)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(mode.emoji, fontSize = tx(56), modifier = Modifier.floating(dx(6), 2200, index * 200))
            if (mode.isHot) {
                Spacer(Modifier.width(dx(12)))
                Box(
                    Modifier
                        .clip(RoundedCornerShape(dx(12)))
                        .background(Palette.Orange)
                        .padding(horizontal = dx(12), vertical = dx(4))
                ) {
                    Text("HOT 🔥", fontSize = tx(18), fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
        Spacer(Modifier.height(dx(8)))
        Text(mode.title, fontSize = tx(32), fontWeight = FontWeight.Bold,
            color = Palette.PrimaryDark, textAlign = TextAlign.Center)
        Spacer(Modifier.height(dx(4)))
        Box(
            Modifier
                .clip(RoundedCornerShape(dx(10)))
                .background(Palette.Primary.copy(alpha = 0.1f))
                .padding(horizontal = dx(12), vertical = dx(4))
        ) {
            Text(mode.tag, fontSize = tx(18), fontWeight = FontWeight.SemiBold, color = Palette.Primary)
        }
        Spacer(Modifier.height(dx(8)))
        Text(mode.desc, fontSize = tx(20), color = Palette.TextSoft, textAlign = TextAlign.Center)
    }
}

/* ========================= PEMILIHAN KATEGORI ========================= */
@Composable
fun CategoryScreen(onSelect: (Category) -> Unit, onBack: () -> Unit) {
    ScreenFrame("Pilih Kategori", onBack) {
        Column(
            Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(dx(24))
        ) {
            Category.entries.chunked(3).forEach { rowItems ->
                Row(
                    Modifier.weight(1f).fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(dx(24))
                ) {
                    rowItems.forEach { c ->
                        CategoryCard(
                            c, Category.entries.indexOf(c) + 1, { onSelect(c) },
                            Modifier.weight(1f).fillMaxHeight()
                        )
                    }
                    repeat(3 - rowItems.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
fun CategoryCard(c: Category, index: Int, onClick: () -> Unit, modifier: Modifier) {
    val shape = RoundedCornerShape(dx(28))
    Column(
        modifier
            .entrance(index)
            .bounceClickable(onClick = onClick)
            .clip(shape)
            .background(Color.White)
            .border(BorderStroke(dx(4), Palette.Primary), shape)
            .padding(dx(24)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(c.emoji, fontSize = tx(72), modifier = Modifier.floating(dx(8), 2200, index * 200))
        Spacer(Modifier.height(dx(8)))
        Text(c.title, fontSize = tx(34), fontWeight = FontWeight.Bold,
            color = Palette.PrimaryDark, textAlign = TextAlign.Center)
        Spacer(Modifier.height(dx(8)))
        Text(c.desc, fontSize = tx(22), color = Palette.TextSoft, textAlign = TextAlign.Center)
    }
}

/* =========================== PEMILIHAN LEVEL =========================== */
@Composable
fun LevelScreen(category: Category, onSelect: (Level) -> Unit, onBack: () -> Unit) {
    ScreenFrame("Pilih Level — ${category.title}", onBack) {
        Row(
            Modifier.weight(1f).fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(dx(32))
        ) {
            Level.entries.forEachIndexed { i, lv ->
                val color = when (lv) {
                    Level.MUDAH -> Palette.Correct
                    Level.SEDANG -> Palette.Orange
                    Level.SULIT -> Palette.Wrong
                }
                Column(
                    Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .entrance(i + 1)
                        .bounceClickable { onSelect(lv) }
                        .clip(RoundedCornerShape(dx(32)))
                        .background(color)
                        .padding(dx(24)),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(lv.stars, fontSize = tx(64), color = Color.White,
                        modifier = Modifier.floating(dx(8), 1800, i * 300))
                    Spacer(Modifier.height(dx(16)))
                    Text(lv.title, fontSize = tx(56), fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(Modifier.height(dx(12)))
                    Text("${lv.points} poin / jawaban benar", fontSize = tx(30), color = Color.White)
                    Spacer(Modifier.height(dx(12)))
                    Text(lv.desc, fontSize = tx(26), color = Color(0xFFF5F5F5), textAlign = TextAlign.Center)
                }
            }
        }
    }
}

/* ============================== PETUNJUK ============================== */
@Composable
fun InstructionsScreen(onBack: () -> Unit) {
    val pointsInfo = Level.entries.joinToString(", ") { "${it.title} ${it.points} poin" }
    val steps = listOf(
        "Sentuh \"Mulai Bermain\", lalu pilih salah satu dari ${Category.entries.size} kategori pengetahuan umum.",
        "Pilih level permainan. Poin untuk setiap jawaban benar: $pointsInfo.",
        "Baca pertanyaan, lalu sentuh salah satu dari empat pilihan jawaban.",
        "Jawaban yang sudah dipilih tidak dapat diubah. Aplikasi langsung menampilkan umpan balik benar atau salah beserta penjelasannya.",
        "Sentuh \"Soal Berikutnya\" untuk melanjutkan. Setiap permainan terdiri dari ${QuizViewModel.QUESTIONS_PER_SESSION} soal.",
        "Di akhir permainan, skor akhir ditampilkan. Kamu dapat bermain lagi atau memilih kategori lain."
    )
    ScreenFrame("Petunjuk Permainan", onBack) {
        Row(Modifier.weight(1f).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(
                Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(dx(28)))
                    .background(Color.White)
                    .verticalScroll(rememberScrollState())
                    .padding(dx(32)),
                verticalArrangement = Arrangement.spacedBy(dx(20))
            ) {
                steps.forEachIndexed { i, s ->
                    Row(Modifier.entrance(i + 1), verticalAlignment = Alignment.Top) {
                        Box(
                            Modifier.size(dx(56)).clip(CircleShape).background(Palette.Primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("${i + 1}", fontSize = tx(30), fontWeight = FontWeight.Bold, color = Color.White)
                        }
                        Spacer(Modifier.width(dx(24)))
                        Text(s, fontSize = tx(30), color = Palette.TextDark, modifier = Modifier.weight(1f))
                    }
                }
            }
            Spacer(Modifier.width(dx(32)))
            Mascot(MascotMood.IDLE, Modifier.size(dx(260)).entrance(3))
        }
    }
}

/* ========================= HALAMAN PERTANYAAN ========================= */
enum class OptionState { NEUTRAL, CORRECT, WRONG, DIMMED }

fun optionState(i: Int, answer: Int, selected: Int?): OptionState = when {
    selected == null -> OptionState.NEUTRAL
    i == answer -> OptionState.CORRECT
    i == selected -> OptionState.WRONG
    else -> OptionState.DIMMED
}

@Composable
fun QuizScreen(vm: QuizViewModel) {
    val q = vm.questions.getOrNull(vm.index) ?: return
    val level = vm.level ?: return
    val selected = vm.selected
    val isCorrect = selected != null && selected == q.answerIndex
    val progressTarget = (vm.index + if (selected != null) 1 else 0) / vm.questions.size.toFloat()
    val progress = animateFloatAsState(
        targetValue = progressTarget, animationSpec = tween(600), label = "progress"
    )
    val shownScore = animateIntAsState(
        targetValue = vm.score, animationSpec = tween(700), label = "score"
    )
    val mood = when {
        selected == null -> MascotMood.IDLE
        isCorrect -> MascotMood.CHEER
        else -> MascotMood.SAD
    }

    Box(Modifier.fillMaxSize()) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(dx(32)),
            verticalArrangement = Arrangement.spacedBy(dx(20))
        ) {
            // Header: kategori, nomor soal, skor
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "${q.category.emoji} ${q.category.title} • ${level.title}",
                    fontSize = tx(26), color = Palette.TextSoft,
                    maxLines = 1, overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Text("Soal ${vm.index + 1}/${vm.questions.size}", fontSize = tx(30),
                    fontWeight = FontWeight.Bold, color = Palette.PrimaryDark)
                Spacer(Modifier.width(dx(32)))
                Box(contentAlignment = Alignment.Center) {
                    Box(
                        Modifier
                            .clip(RoundedCornerShape(dx(20)))
                            .background(Palette.Accent)
                            .padding(horizontal = dx(24), vertical = dx(8))
                    ) {
                        Text("Skor: ${shownScore.value}", fontSize = tx(30),
                            fontWeight = FontWeight.Bold, color = Palette.TextDark)
                    }
                    PointsPopup("+${level.points}", vm.correctCount, Modifier.align(Alignment.BottomCenter))
                }
            }

            // Progress bar beranimasi
            Box(
                Modifier.fillMaxWidth().height(dx(12))
                    .clip(RoundedCornerShape(dx(6))).background(Color(0xFFD5DCF5))
            ) {
                Box(
                    Modifier.fillMaxWidth(progress.value.coerceIn(0f, 1f))
                        .fillMaxHeight().background(Palette.Primary)
                )
            }

            // Pertanyaan (masuk dengan efek membal setiap ganti soal)
            Box(
                Modifier
                    .fillMaxWidth()
                    .weight(1.1f)
                    .entrance(0, key = vm.index)
                    .clip(RoundedCornerShape(dx(28)))
                    .background(Palette.Primary)
                    .padding(dx(32)),
                contentAlignment = Alignment.Center
            ) {
                Text(q.text, fontSize = tx(40), fontWeight = FontWeight.Bold,
                    color = Color.White, textAlign = TextAlign.Center)
            }

            // Pilihan jawaban (grid 2 x 2), masuk berurutan
            Column(
                Modifier.fillMaxWidth().weight(1.4f),
                verticalArrangement = Arrangement.spacedBy(dx(20))
            ) {
                q.options.chunked(2).forEachIndexed { rowIdx, pair ->
                    Row(
                        Modifier.fillMaxWidth().weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(dx(20))
                    ) {
                        pair.forEachIndexed { colIdx, opt ->
                            val i = rowIdx * 2 + colIdx
                            OptionButton(
                                letter = "ABCD"[i].toString(),
                                text = opt,
                                state = optionState(i, q.answerIndex, selected),
                                enabled = selected == null,
                                onClick = { vm.answer(i) },
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .entrance(i + 1, key = vm.index)
                            )
                        }
                    }
                }
            }

            // Maskot + umpan balik + tombol lanjut
            Row(
                Modifier.fillMaxWidth().heightIn(min = dx(110)),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Mascot(mood, Modifier.size(dx(104)))
                Spacer(Modifier.width(dx(16)))
                if (selected != null) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            if (isCorrect) "✔ Benar! +${level.points} poin"
                            else "✘ Kurang tepat. Jawaban benar: ${q.options[q.answerIndex]}",
                            fontSize = tx(30), fontWeight = FontWeight.Bold,
                            color = if (isCorrect) Palette.Correct else Palette.Wrong
                        )
                        Text(q.explanation, fontSize = tx(24), color = Palette.TextSoft,
                            maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                    Spacer(Modifier.width(dx(24)))
                    AppButton(
                        if (vm.isLastQuestion) "Lihat Hasil ▶" else "Soal Berikutnya ▶",
                        onClick = { vm.next() }
                    )
                } else {
                    Text("Sentuh salah satu jawaban.", fontSize = tx(26),
                        color = Palette.TextSoft, modifier = Modifier.weight(1f))
                }
            }
        }

        // Letusan konfeti setiap jawaban benar (tidak menghalangi sentuhan)
        Confetti(trigger = vm.correctCount, originX = 0.08f, originY = 0.9f)
    }
}

@Composable
fun OptionButton(
    letter: String, text: String, state: OptionState,
    enabled: Boolean, onClick: () -> Unit, modifier: Modifier
) {
    val bg = when (state) {
        OptionState.NEUTRAL -> Color.White
        OptionState.CORRECT -> Palette.CorrectBg
        OptionState.WRONG -> Palette.WrongBg
        OptionState.DIMMED -> Color(0xFFF0F0F0)
    }
    val edge = when (state) {
        OptionState.NEUTRAL -> Palette.Primary
        OptionState.CORRECT -> Palette.Correct
        OptionState.WRONG -> Palette.Wrong
        OptionState.DIMMED -> Color(0xFFBDBDBD)
    }
    // Ikon ✔/✘ ditambahkan agar umpan balik tidak hanya bergantung pada warna
    val badge = when (state) {
        OptionState.CORRECT -> "✔"
        OptionState.WRONG -> "✘"
        else -> letter
    }
    val shape = RoundedCornerShape(dx(24))
    Row(
        modifier
            .shakeOnTrue(state == OptionState.WRONG)       // salah -> bergetar
            .pulseOnTrue(state == OptionState.CORRECT)     // benar -> membal
            .bounceClickable(enabled = enabled, onClick = onClick)
            .clip(shape)
            .background(bg)
            .border(BorderStroke(dx(4), edge), shape)
            .padding(horizontal = dx(24)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(dx(64)).clip(CircleShape).background(edge),
            contentAlignment = Alignment.Center
        ) {
            Text(badge, fontSize = tx(32), fontWeight = FontWeight.Bold, color = Color.White)
        }
        Spacer(Modifier.width(dx(24)))
        Text(text, fontSize = tx(32), color = Palette.TextDark,
            maxLines = 3, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
    }
}

/* ========================== HASIL PERMAINAN ========================== */
@Composable
fun ResultScreen(vm: QuizViewModel) {
    val total = vm.questions.size
    val maxScore = total * (vm.level?.points ?: 0)
    val percent = if (total == 0) 0 else vm.correctCount * 100 / total
    val message = when {
        percent >= 80 -> "Luar biasa! 🏆"
        percent >= 50 -> "Bagus, terus berlatih! 👍"
        else -> "Ayo coba lagi! 💪"
    }
    val stars = when {
        percent >= 80 -> 3
        percent >= 50 -> 2
        vm.correctCount > 0 -> 1
        else -> 0
    }

    // Skor dihitung naik dari 0 sampai skor akhir
    var target by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        delay(300)
        target = vm.score
    }
    val shownScore = animateIntAsState(
        targetValue = target,
        animationSpec = tween(1400, easing = FastOutSlowInEasing),
        label = "resultScore"
    )

    Box(Modifier.fillMaxSize()) {
        Row(
            Modifier
                .fillMaxSize()
                .padding(dx(64)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Hasil Permainan", fontSize = tx(44), fontWeight = FontWeight.Bold,
                    color = Palette.PrimaryDark, modifier = Modifier.entrance(0))
                Text(message, fontSize = tx(40), color = Palette.TextSoft, modifier = Modifier.entrance(1))
                StarRating(stars)
                Text("${shownScore.value}", fontSize = tx(120), fontWeight = FontWeight.Bold,
                    color = Palette.Primary)
                Text("dari $maxScore poin", fontSize = tx(32), color = Palette.TextSoft)
                Spacer(Modifier.height(dx(12)))
                Text("Jawaban benar: ${vm.correctCount} dari $total soal", fontSize = tx(32),
                    color = Palette.TextDark)
                Text("${vm.category?.title ?: ""} • ${vm.level?.title ?: ""}", fontSize = tx(26),
                    color = Palette.TextSoft)
            }
            Spacer(Modifier.width(dx(48)))
            Column(
                Modifier.weight(0.8f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(dx(20))
            ) {
                Mascot(
                    if (percent >= 50) MascotMood.CHEER else MascotMood.IDLE,
                    Modifier.size(dx(180)).entrance(1)
                )
                AppButton("🔁  Main Lagi", { vm.startQuiz() }, Modifier.fillMaxWidth().entrance(2))
                AppButton("📂  Pilih Kategori Lain", { vm.goTo(Screen.CATEGORY) },
                    Modifier.fillMaxWidth().entrance(3),
                    container = Palette.Accent, content = Palette.TextDark)
                AppButton("🏠  Menu Utama", { vm.goTo(Screen.MENU) },
                    Modifier.fillMaxWidth().entrance(4), container = Palette.PrimaryDark)
            }
        }

        // Hujan konfeti jika hasil baik (>= 50%)
        Confetti(trigger = if (percent >= 50) 1 else 0, rain = true)
    }
}