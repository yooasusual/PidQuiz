package com.satrio.pidquiz

enum class Screen {
    SPLASH,
    MENU,
    GAME_HUB,      // [BARU] Portal pilihan game ala Papan Interaktif
    CATEGORY,
    LEVEL,
    INSTRUCTIONS,
    QUIZ,
    MINI_GAME,     // [BARU] Layar untuk menjalankan ScienceLink, Duel, & Target
    RESULT
}

enum class GameMode(
    val emoji: String,
    val title: String,
    val tag: String,
    val desc: String,
    val isHot: Boolean = false
) {
    CLASSIC_QUIZ(
        emoji = "🧠",
        title = "Kuis Papan Interaktif",
        tag = "KONSEP SMA",
        desc = "Kuis pilihan ganda bertingkat lengkap dengan pembahasan materi",
        isHot = false
    ),
    SCIENCE_LINK(
        emoji = "🔗",
        title = "ScienceLink SMA",
        tag = "SAINS & LOGIKA",
        desc = "Tarik garis energi untuk menghubungkan rumus, senyawa, & konsep",
        isHot = true
    ),
    SPACE_DUEL(
        emoji = "🚀",
        title = "Perang Antariksa",
        tag = "ICE BREAKING 2 TIM",
        desc = "Duel layar sentuh Tim Biru vs Tim Merah adu cepat numerasi SMA",
        isHot = true
    ),
    TARGET_BLITZ(
        emoji = "🎯",
        title = "Ketapel Target",
        tag = "TANGKAS HITUNG",
        desc = "Bidik & ketuk gelembung jawaban yang melayang sebelum waktu habis",
        isHot = true
    )
}

enum class Category(
    val emoji: String,
    val title: String,
    val desc: String
) {
    MATEMATIKA("📐", "Matematika SMA", "Aljabar, trigonometri, logaritma, & kalkulus dasar"),
    FISIKA("⚡", "Fisika SMA", "Hukum Newton, usaha-energi, fluida, & listrik dinamis"),
    KIMIA("🧪", "Kimia SMA", "Stoikiometri, ikatan kimia, asam-basa, & reaksi redoks"),
    BIOLOGI("🧬", "Biologi SMA", "Struktur sel, metabolisme, genetika, & sistem organ"),
    INFORMATIKA("💻", "Informatika SMA", "Algoritma, struktur data, logika digital, & jaringan"),
    LITERASI("📚", "Literasi & Bahasa", "Analisis teks kritis, EYD V, & pemahaman Bahasa Inggris")
}

enum class Level(
    val stars: String,
    val title: String,
    val points: Int,
    val desc: String
) {
    MUDAH("★☆☆", "Mudah", 10, "Konsep dasar kelas X untuk pemanasan"),
    SEDANG("★★☆", "Sedang", 20, "Analisis & penerapan rumus kelas XI"),
    SULIT("★★★", "Sulit", 30, "Penalaran tingkat lanjut kelas XII & UTBK")
}

data class Question(
    val category: Category,
    val level: Level,
    val text: String,
    val options: List<String>,
    val answerIndex: Int,
    val explanation: String
) {
    fun withShuffledOptions(): Question {
        val correctAnswer = options[answerIndex]
        val shuffled = options.shuffled()
        val newAnswerIndex = shuffled.indexOf(correctAnswer)
        return copy(options = shuffled, answerIndex = newAnswerIndex)
    }
}

data class LinkPair(
    val id: Int,
    val category: Category,
    val leftText: String,
    val rightText: String
)

data class TargetChallenge(
    val category: Category,
    val prompt: String,
    val correctAnswer: String,
    val distractors: List<String>
)