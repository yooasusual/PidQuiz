package com.satrio.pidquiz

object SmaGameBank {

    // 1. DATA PASANGAN KONSEP UNTUK MINIGAME "SCIENCELINK SMA"
    val linkPairs: List<LinkPair> = listOf(
        // Matematika SMA
        LinkPair(1, Category.MATEMATIKA, "sin²x + cos²x", "Identitas = 1"),
        LinkPair(2, Category.MATEMATIKA, "f(x) = x³ → f'(x)", "3x²"),
        LinkPair(3, Category.MATEMATIKA, "ᵃlog(b × c)", "ᵃlog b + ᵃlog c"),
        LinkPair(4, Category.MATEMATIKA, "det Matriks [a b; c d]", "ad - bc"),
        LinkPair(5, Category.MATEMATIKA, "∫ 2x dx", "x² + C"),

        // Fisika SMA
        LinkPair(11, Category.FISIKA, "ΣF = m · a", "Hukum II Newton"),
        LinkPair(12, Category.FISIKA, "Eₖ = ½ m v²", "Energi Kinetik"),
        LinkPair(13, Category.FISIKA, "V = I · R", "Hukum Ohm"),
        LinkPair(14, Category.FISIKA, "P = ρ · g · h", "Tekanan Hidrostatis"),
        LinkPair(15, Category.FISIKA, "p = m · v", "Momentum Linear"),

        // Kimia SMA
        LinkPair(21, Category.KIMIA, "H₂SO₄", "Asam Sulfat"),
        LinkPair(22, Category.KIMIA, "CH₃COOH", "Asam Asetat"),
        LinkPair(23, Category.KIMIA, "pH < 7", "Larutan Asam"),
        LinkPair(24, Category.KIMIA, "Reduksi", "Penerimaan Elektron"),
        LinkPair(25, Category.KIMIA, "Ikatan Ion", "Serah Terima Elektron"),

        // Biologi SMA
        LinkPair(31, Category.BIOLOGI, "Mitokondria", "Respirasi Sel (ATP)"),
        LinkPair(32, Category.BIOLOGI, "Ribosom", "Sintesis Protein"),
        LinkPair(33, Category.BIOLOGI, "Xilem", "Angkut Air & Mineral"),
        LinkPair(34, Category.BIOLOGI, "Kloroplas", "Tempat Fotosintesis"),
        LinkPair(35, Category.BIOLOGI, "DNA → mRNA", "Proses Transkripsi"),

        // Informatika SMA
        LinkPair(41, Category.INFORMATIKA, "Stack", "Prinsip LIFO"),
        LinkPair(42, Category.INFORMATIKA, "Queue", "Prinsip FIFO"),
        LinkPair(43, Category.INFORMATIKA, "Binary Search", "Kompleksitas O(log n)"),
        LinkPair(44, Category.INFORMATIKA, "Gerbang AND", "Bernilai 1 jika Semua 1"),
        LinkPair(45, Category.INFORMATIKA, "IPv4", "Alamat 32-bit"),

        // Literasi SMA
        LinkPair(51, Category.LITERASI, "Deduktif", "Ide Pokok di Awal Paragraf"),
        LinkPair(52, Category.LITERASI, "Induktif", "Ide Pokok di Akhir Paragraf"),
        LinkPair(53, Category.LITERASI, "Thesis Statement", "Gagasan Utama Esai"),
        LinkPair(54, Category.LITERASI, "Majas Personifikasi", "Benda Mati Seolah Hidup"),
        LinkPair(55, Category.LITERASI, "Passive Voice", "To Be + Past Participle")
    )

    // 2. DATA TANTANGAN UNTUK "KETAPEL TARGET"
    val targetChallenges: List<TargetChallenge> = listOf(
        TargetChallenge(Category.MATEMATIKA, "Nilai dari ²log 64 adalah...", "6", listOf("5", "8", "4")),
        TargetChallenge(Category.MATEMATIKA, "Nilai sin 30° + cos 60° = ...", "1", listOf("0", "½√3", "2")),
        TargetChallenge(Category.MATEMATIKA, "Turunan pertama f(x) = 5x² - 2x adalah...", "10x - 2", listOf("5x - 2", "10x", "5x²")),
        TargetChallenge(Category.FISIKA, "Satuan SI untuk daya listrik adalah...", "Watt", listOf("Joule", "Newton", "Volt")),
        TargetChallenge(Category.FISIKA, "Benda 4 kg dipercepat 3 m/s². Gaya totalnya...", "12 N", listOf("7 N", "1,3 N", "24 N")),
        TargetChallenge(Category.KIMIA, "Nomor atom unsur Karbon (C) adalah...", "6", listOf("12", "8", "14")),
        TargetChallenge(Category.KIMIA, "Kertas lakmus biru dicelup ke asam berubah menjadi...", "Merah", listOf("Tetap Biru", "Hijau", "Kuning")),
        TargetChallenge(Category.BIOLOGI, "Fase pembelahan sel saat kromosom berjajar di ekuator...", "Metafase", listOf("Profase", "Anafase", "Telofase")),
        TargetChallenge(Category.INFORMATIKA, "Hasil konversi bilangan biner 1010₂ ke desimal...", "10", listOf("8", "12", "6")),
        TargetChallenge(Category.LITERASI, "Penulisan kata baku sesuai EYD V yang tepat adalah...", "Analisis", listOf("Analisa", "Aktifitas", "Apotik"))
    )

    // 3. BANK SOAL KUIS UTAMA LINGKUP SMA
    val smaQuestions: List<Question> = listOf(
        // MATEMATIKA
        Question(Category.MATEMATIKA, Level.MUDAH,
            "Jika f(x) = 3x - 5, maka nilai dari f(4) adalah...",
            listOf("7", "12", "17", "2"), 0,
            "f(4) = 3(4) - 5 = 12 - 5 = 7."),
        Question(Category.MATEMATIKA, Level.MUDAH,
            "Nilai dari ³log 81 adalah...",
            listOf("3", "4", "9", "27"), 1,
            "3⁴ = 81, sehingga ³log 81 = 4."),
        Question(Category.MATEMATIKA, Level.SEDANG,
            "Akar-akar persamaan kuadrat x² - 5x + 6 = 0 adalah...",
            listOf("2 dan 3", "-2 dan -3", "1 dan 6", "-1 dan 6"), 0,
            "(x - 2)(x - 3) = 0 menghasilkan x = 2 atau x = 3."),
        Question(Category.MATEMATIKA, Level.SULIT,
            "Nilai dari lim (x→3) (x² - 9) / (x - 3) adalah...",
            listOf("0", "3", "6", "9"), 2,
            "Faktorkan (x - 3)(x + 3)/(x - 3) = x + 3. Substitusi x = 3 menghasilkan 6."),

        // FISIKA
        Question(Category.FISIKA, Level.MUDAH,
            "Besaran berikut yang termasuk besaran vektor adalah...",
            listOf("Kecepatan", "Kelajuan", "Massa", "Suhu"), 0,
            "Kecepatan memiliki nilai dan arah sehingga termasuk besaran vektor."),
        Question(Category.FISIKA, Level.SEDANG,
            "Sebuah benda bermassa 2 kg bergerak dengan kecepatan 4 m/s. Energi kinetiknya adalah...",
            listOf("8 Joule", "16 Joule", "32 Joule", "4 Joule"), 1,
            "Ek = ½ × m × v² = ½ × 2 × 4² = 16 Joule."),
        Question(Category.FISIKA, Level.SULIT,
            "Dua hambatan 6 Ω dan 3 Ω disusun paralel. Hambatan penggantinya adalah...",
            listOf("9 Ω", "2 Ω", "4,5 Ω", "18 Ω"), 1,
            "1/Rp = 1/6 + 1/3 = 3/6 → Rp = 6/3 = 2 Ω."),

        // KIMIA
        Question(Category.KIMIA, Level.MUDAH,
            "Partikel penyusun inti atom terdiri atas...",
            listOf("Proton dan Neutron", "Proton dan Elektron", "Neutron dan Elektron", "Elektron dan Positron"), 0,
            "Inti atom (nukleus) tersusun atas proton bermuatan positif dan neutron bermuatan netral."),
        Question(Category.KIMIA, Level.SEDANG,
            "Larutan HCl 0,01 M merupakan asam kuat dengan nilai pH sebesar...",
            listOf("1", "2", "12", "13"), 1,
            "[H⁺] = 10⁻² M, maka pH = -log(10⁻²) = 2."),
        Question(Category.KIMIA, Level.SULIT,
            "Bilangan oksidasi atom Mn dalam senyawa KMnO₄ adalah...",
            listOf("+4", "+5", "+6", "+7"), 3,
            "K (+1) + Mn + 4×O (-2) = 0 → +1 + Mn - 8 = 0 → Mn = +7."),

        // BIOLOGI
        Question(Category.BIOLOGI, Level.MUDAH,
            "Organel sel tumbuhan yang tidak dimiliki oleh sel hewan adalah...",
            listOf("Dinding sel dan Kloroplas", "Mitokondria dan Ribosom", "Inti sel dan Membran plasma", "Badan Golgi dan Lisosom"), 0,
            "Sel tumbuhan memiliki dinding sel selulosa dan kloroplas untuk fotosintesis."),
        Question(Category.BIOLOGI, Level.SEDANG,
            "Enzim ptialin (amilase) di dalam rongga mulut berfungsi mengubah amilum menjadi...",
            listOf("Maltosa / Glukosa", "Asam amino", "Asam lemak", "Pepton"), 0,
            "Amilase memecah pati (amilum) menjadi gula sederhana seperti maltosa."),
        Question(Category.BIOLOGI, Level.SULIT,
            "Persilangan monohibrid dominan penuh Aa × Aa menghasilkan rasio fenotipe...",
            listOf("3 : 1", "1 : 2 : 1", "9 : 3 : 3 : 1", "1 : 1"), 0,
            "Genotipe AA, Aa, Aa menunjukkan sifat dominan (3), sedangkan aa resesif (1)."),

        // INFORMATIKA
        Question(Category.INFORMATIKA, Level.MUDAH,
            "Gerbang logika yang hanya menghasilkan output 1 jika semua inputnya bernilai 1 adalah...",
            listOf("AND", "OR", "XOR", "NOT"), 0,
            "Gerbang AND membutuhkan seluruh masukan bernilai True (1) untuk menghasilkan 1."),
        Question(Category.INFORMATIKA, Level.SEDANG,
            "Dalam pemrograman, struktur perulangan yang memeriksa kondisi di awal sebelum menjalankan blok kode adalah...",
            listOf("while", "do-while", "switch-case", "try-catch"), 0,
            "Perulangan while mengevaluasi syarat boolean terlebih dahulu sebelum iterasi dijalankan."),
        Question(Category.INFORMATIKA, Level.SULIT,
            "Perangkat jaringan yang bekerja pada Layer 3 (Network Layer) OSI untuk menentukan rute paket data adalah...",
            listOf("Router", "Hub", "Repeater", "Switch Unmanaged"), 0,
            "Router menggunakan alamat IP pada Layer 3 untuk meneruskan paket antarjaringan."),

        // LITERASI
        Question(Category.LITERASI, Level.MUDAH,
            "Paragraf yang kalimat utamanya terletak di awal paragraf disebut paragraf...",
            listOf("Deduktif", "Induktif", "Campuran", "Ineratif"), 0,
            "Paragraf deduktif diawali pernyataan umum lalu diikuti kalimat-kalimat penjelas."),
        Question(Category.LITERASI, Level.SEDANG,
            "Manakah penulisan kata serapan yang baku menurut EYD V?",
            listOf("Sistem, Risiko, Praktik", "Sistim, Resiko, Praktek", "Sistem, Resiko, Praktik", "Sistim, Risiko, Praktek"), 0,
            "Bentuk baku dalam KBBI dan EYD V adalah sistem, risiko, dan praktik."),
        Question(Category.LITERASI, Level.SULIT,
            "\"Had the students studied harder, they would have passed the exam.\" Makna kalimat pengandaian tersebut adalah...",
            listOf("The students did not study harder and failed", "The students studied hard and passed", "The students will study hard tomorrow", "The students are studying right now"), 0,
            "Conditional Sentence Type 3 menyatakan penyesalan atas kejadian yang tidak terjadi di masa lampau.")
    )
}