package com.satrio.pidquiz

object QuestionBank {
    val all: List<Question> = listOf(
        // ==========================================
        // KATEGORI: PENGETAHUAN UMUM
        // ==========================================
        // MUDAH
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Apa nama ibu kota negara Indonesia saat ini berdasarkan UU No. 3 Tahun 2022?",
            options = listOf("Nusantara", "Jakarta", "Bandung", "Surabaya"),
            answerIndex = 0,
            explanation = "Ibu Kota Negara Indonesia secara resmi ditetapkan berpindah ke Nusantara (IKN) di Kalimantan Timur."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Berapa jumlah provinsi di Republik Indonesia saat ini setelah pemekaran di Papua?",
            options = listOf("34", "38", "36", "40"),
            answerIndex = 1,
            explanation = "Indonesia memiliki 38 provinsi setelah peresmian 4 provinsi baru di wilayah Papua pada tahun 2022."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Mata uang resmi yang digunakan oleh negara Jepang adalah...",
            options = listOf("Yuan", "Won", "Yen", "Ringgit"),
            answerIndex = 2,
            explanation = "Yen (¥) adalah mata uang resmi negara Jepang."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Manakah samudra terluas dan terdalam di bumi?",
            options = listOf("Samudra Atlantik", "Samudra Hindia", "Samudra Pasifik", "Samudra Arktik"),
            answerIndex = 2,
            explanation = "Samudra Pasifik adalah samudra terbesar dan terdalam di dunia."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Benua manakah yang memiliki jumlah populasi penduduk terbanyak di dunia?",
            options = listOf("Afrika", "Eropa", "Amerika", "Asia"),
            answerIndex = 3,
            explanation = "Benua Asia dihuni oleh lebih dari 4,7 miliar jiwa atau sekitar 60% penduduk dunia."
        ),

        // SEDANG
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Gunung tertinggi di atas permukaan laut di dunia adalah...",
            options = listOf("Gunung Kilimanjaro", "Gunung Everest", "Gunung K2", "Gunung Fuji"),
            answerIndex = 1,
            explanation = "Gunung Everest di pegunungan Himalaya memiliki ketinggian 8.848 meter di atas permukaan laut."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Selat yang memisahkan Pulau Sumatra dan Pulau Jawa adalah...",
            options = listOf("Selat Malaka", "Selat Bali", "Selat Sunda", "Selat Makassar"),
            answerIndex = 2,
            explanation = "Selat Sunda menghubungkan Laut Jawa dengan Samudra Hindia di antara Sumatra dan Jawa."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Negara manakah yang dijuluki sebagai \"Negeri Kincir Angin\"?",
            options = listOf("Belanda", "Jerman", "Swiss", "Denmark"),
            answerIndex = 0,
            explanation = "Belanda terkenal dengan kincir angin historisnya yang digunakan untuk memompa air dan menggiling gandum."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Danau vulkanik terbesar di dunia yang terletak di Sumatera Utara adalah...",
            options = listOf("Danau Singkarak", "Danau Toba", "Danau Maninjau", "Danau Poso"),
            answerIndex = 1,
            explanation = "Danau Toba adalah danau vulkanik terbesar di dunia yang terbentuk dari letusan gunung berapi super."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Mata uang Euro digunakan secara resmi oleh sebagian besar negara anggota...",
            options = listOf("Uni Afrika", "Uni Eropa", "ASEAN", "OAPEC"),
            answerIndex = 1,
            explanation = "Euro (€) adalah mata uang bersama bagi negara-negara zona Euro di Uni Eropa."
        ),

        // SULIT
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Negara manakah yang memiliki garis pantai terpanjang di dunia?",
            options = listOf("Indonesia", "Rusia", "Kanada", "Australia"),
            answerIndex = 2,
            explanation = "Kanada memiliki garis pantai terpanjang di dunia mencapai lebih dari 202.080 km."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Organisasi PBB yang khusus menangani masalah Pendidikan, Ilmu Pengetahuan, dan Kebudayaan adalah...",
            options = listOf("UNICEF", "UNESCO", "UNHCR", "WHO"),
            answerIndex = 1,
            explanation = "UNESCO (United Nations Educational, Scientific and Cultural Organization) berpusat di Paris, Prancis."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Terusan buatan yang menghubungkan Laut Tengah dengan Laut Merah adalah...",
            options = listOf("Terusan Panama", "Terusan Suez", "Terusan Kiel", "Terusan Korintus"),
            answerIndex = 1,
            explanation = "Terusan Suez di Mesir dibuka pada tahun 1869 untuk mempersingkat rute pelayaran Eropa ke Asia."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Gurun terbesar di bumi (termasuk kategori gurun dingin) adalah...",
            options = listOf("Gurun Sahara", "Gurun Gobi", "Gurun Antartika", "Gurun Kalahari"),
            answerIndex = 2,
            explanation = "Gurun Antartika adalah gurun terbesar di bumi berdasarkan curah hujan tahunan yang sangat rendah."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Kota manakah yang dikenal sebagai kota paling selatan di dunia?",
            options = listOf("Punta Arenas", "Ushuaia", "Cape Town", "Christchurch"),
            answerIndex = 1,
            explanation = "Ushuaia di Argentina merupakan kota paling selatan di dunia yang terletak di pulau Tierra del Fuego."
        ),

        // ==========================================
        // KATEGORI: SAINS & ALAM
        // ==========================================
        // MUDAH
        Question(
            category = Category.FISIKA,
            level = Level.MUDAH,
            text = "Planet terdekat dari Matahari dalam sistem Tata Surya adalah...",
            options = listOf("Venus", "Merkurius", "Mars", "Bumi"),
            answerIndex = 1,
            explanation = "Merkurius adalah planet terkecil sekaligus paling dekat dengan Matahari."
        ),
        Question(
            category = Category.FISIKA,
            level = Level.MUDAH,
            text = "Gas yang paling dibutuhkan manusia dan hewan untuk proses pernapasan adalah...",
            options = listOf("Karbon Dioksida", "Nitrogen", "Oksigen", "Hidrogen"),
            answerIndex = 2,
            explanation = "Oksigen (O2) digunakan sel-sel tubuh untuk pembakaran zat makanan menghasilkan energi."
        ),
        Question(
            category = Category.FISIKA,
            level = Level.MUDAH,
            text = "Proses pembuatan makanan pada tumbuhan hijau menggunakan cahaya matahari disebut...",
            options = listOf("Respirasi", "Fotosintesis", "Transpirasi", "Evaporasi"),
            answerIndex = 1,
            explanation = "Fotosintesis mengolah air dan karbon dioksida menjadi glukosa dan oksigen dengan bantuan klorofil."
        ),
        Question(
            category = Category.FISIKA,
            level = Level.MUDAH,
            text = "Pada suhu berapakah air murni membeku pada tekanan udara standar 1 atmosfer?",
            options = listOf("0 °C", "100 °C", "-10 °C", "4 °C"),
            answerIndex = 0,
            explanation = "Titik beku air pada tekanan standar adalah 0 derajat Celsius (32 derajat Fahrenheit)."
        ),
        Question(
            category = Category.FISIKA,
            level = Level.MUDAH,
            text = "Organ tubuh manusia yang berfungsi utama memompa darah ke seluruh tubuh adalah...",
            options = listOf("Paru-paru", "Hati", "Jantung", "Ginjal"),
            answerIndex = 2,
            explanation = "Jantung berdetak secara ritmis untuk mengalirkan darah beroksigen dan bernutrisi."
        ),

        // SEDANG
        Question(
            category = Category.FISIKA,
            level = Level.SEDANG,
            text = "Rumus kimia dari senyawa asam sulfat adalah...",
            options = listOf("HCl", "HNO3", "H2SO4", "NaOH"),
            answerIndex = 2,
            explanation = "H2SO4 merupakan rumus kimia untuk Asam Sulfat yang banyak digunakan dalam industri dan aki."
        ),
        Question(
            category = Category.FISIKA,
            level = Level.SEDANG,
            text = "Satuan Internasional (SI) untuk mengukur besaran gaya adalah...",
            options = listOf("Joule", "Watt", "Pascal", "Newton"),
            answerIndex = 3,
            explanation = "Newton (N) adalah satuan gaya yang dinamai sesuai ilmuwan Sir Isaac Newton."
        ),
        Question(
            category = Category.FISIKA,
            level = Level.SEDANG,
            text = "Organel sel yang dijuluki sebagai \"pembangkit tenaga sel\" (powerhouse of cell) adalah...",
            options = listOf("Ribosom", "Mitokondria", "Lisosom", "Badan Golgi"),
            answerIndex = 1,
            explanation = "Mitokondria menghasilkan sebagian besar ATP (energi kimia) yang dibutuhkan sel."
        ),
        Question(
            category = Category.FISIKA,
            level = Level.SEDANG,
            text = "Kecepatan merambat cahaya di ruang hampa udara adalah sekitar...",
            options = listOf("300.000 km/detik", "150.000 km/detik", "1.000.000 km/detik", "340 m/detik"),
            answerIndex = 0,
            explanation = "Kecepatan cahaya (c) adalah tepat 299.792.458 m/detik atau sekitar 300.000 km/detik."
        ),
        Question(
            category = Category.FISIKA,
            level = Level.SEDANG,
            text = "Bagian terkecil dari suatu unsur kimia yang masih mempertahankan sifat unsur tersebut adalah...",
            options = listOf("Molekul", "Atom", "Elektron", "Proton"),
            answerIndex = 1,
            explanation = "Atom terdiri atas inti (proton dan neutron) yang dikelilingi oleh elektron."
        ),

        // SULIT
        Question(
            category = Category.FISIKA,
            level = Level.SULIT,
            text = "Hukum fisika yang menyatakan bahwa percepatan benda berbanding lurus dengan gaya total (F = m * a) adalah...",
            options = listOf("Hukum I Newton", "Hukum II Newton", "Hukum III Newton", "Hukum Kepler"),
            answerIndex = 1,
            explanation = "Hukum II Newton menyatakan percepatan sebuah benda berbanding lurus dengan resultan gaya dan berbanding terbalik dengan massanya."
        ),
        Question(
            category = Category.FISIKA,
            level = Level.SULIT,
            text = "Partikel subatomik yang bermuatan listrik negatif adalah...",
            options = listOf("Proton", "Neutron", "Elektron", "Positron"),
            answerIndex = 2,
            explanation = "Elektron bermuatan negatif (-1e) dan mengelilingi inti atom."
        ),
        Question(
            category = Category.FISIKA,
            level = Level.SULIT,
            text = "Jenis gelombang elektromagnetik dengan frekuensi tertinggi dan daya tembus paling besar adalah...",
            options = listOf("Sinar Ultraviolet", "Sinar-X", "Sinar Gamma", "Gelombang Mikro"),
            answerIndex = 2,
            explanation = "Sinar Gamma memiliki energi dan frekuensi tertinggi dalam spektrum elektromagnetik."
        ),
        Question(
            category = Category.FISIKA,
            level = Level.SULIT,
            text = "Pigmen hijau pada daun yang berperan penting menangkap energi cahaya matahari adalah...",
            options = listOf("Karotenoid", "Klorofil", "Antosianin", "Xantofil"),
            answerIndex = 1,
            explanation = "Klorofil menyerap gelombang cahaya merah dan biru, serta memantulkan warna hijau."
        ),
        Question(
            category = Category.FISIKA,
            level = Level.SULIT,
            text = "Unsur kimia paling ringan dengan nomor atom 1 pada tabel periodik adalah...",
            options = listOf("Helium", "Lithium", "Hidrogen", "Karbon"),
            answerIndex = 2,
            explanation = "Hidrogen (H) memiliki nomor atom 1 dan merupakan unsur paling melimpah di alam semesta."
        ),

        // ==========================================
        // KATEGORI: SEJARAH & BUDAYA
        // ==========================================
        // MUDAH
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Kapan tanggal dan tahun Proklamasi Kemerdekaan Republik Indonesia?",
            options = listOf("17 Agustus 1945", "18 Agustus 1945", "28 Oktober 1928", "20 Mei 1908"),
            answerIndex = 0,
            explanation = "Indonesia memproklamasikan kemerdekaan pada Jumat, 17 Agustus 1945 di Jalan Pegangsaan Timur No. 56 Jakarta."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Siapakah Presiden pertama Republik Indonesia?",
            options = listOf("Drs. Mohammad Hatta", "Ir. Soekarno", "Jenderal Soedirman", "Sutan Sjahrir"),
            answerIndex = 1,
            explanation = "Ir. Soekarno dilantik menjadi Presiden pertama RI pada tanggal 18 Agustus 1945."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Tokoh wanita legendaris yang menjahit Bendera Pusaka Merah Putih adalah...",
            options = listOf("R.A. Kartini", "Cut Nyak Dien", "Ibu Fatmawati", "Dewi Sartika"),
            answerIndex = 2,
            explanation = "Ibu Fatmawati (istri Presiden Soekarno) menjahit bendera merah putih yang dikibarkan saat proklamasi."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Kerajaan Hindu tertua di Indonesia yang dibuktikan dengan penemuan prasasti Yupa adalah...",
            options = listOf("Kerajaan Kutai", "Kerajaan Tarumanagara", "Kerajaan Majapahit", "Kerajaan Sriwijaya"),
            answerIndex = 0,
            explanation = "Kerajaan Kutai Martadipura berdiri di Muara Kaman, Kalimantan Timur sekitar abad ke-4 Masehi."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Teks Proklamasi Kemerdekaan Indonesia diketik oleh tokoh pemuda bernama...",
            options = listOf("Sukarni", "Sayuti Melik", "Chaerul Saleh", "B.M. Diah"),
            answerIndex = 1,
            explanation = "Sayuti Melik mengetik naskah proklamasi dengan sedikit perubahan kata dari tulisan tangan Soekarno."
        ),

        // SEDANG
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Candi Buddha terbesar di dunia yang dibangun pada masa Kerajaan Syailendra di Jawa Tengah adalah...",
            options = listOf("Candi Prambanan", "Candi Borobudur", "Candi Mendut", "Candi Sewu"),
            answerIndex = 1,
            explanation = "Candi Borobudur didirikan sekitar abad ke-8 dan ke-9 Masehi oleh penganut agama Buddha Mahayana."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Sumpah Palapa yang bertekad menyatukan wilayah Nusantara diucapkan oleh Mahapatih...",
            options = listOf("Gajah Mada", "Kertanegara", "Raden Wijaya", "Hayat Wuruk"),
            answerIndex = 0,
            explanation = "Mahapatih Gajah Mada mengikrarkan Sumpah Palapa saat pengangkatannya di Kerajaan Majapahit."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Peristiwa diculiknya Soekarno dan Hatta oleh para pemuda ke Karawang sebelum proklamasi dikenal sebagai...",
            options = listOf("Peristiwa Rengasdengklok", "Peristiwa Bandung Lautan Api", "Pertempuran Ambarawa", "Insiden Hotel Yamato"),
            answerIndex = 0,
            explanation = "Peristiwa Rengasdengklok terjadi 16 Agustus 1945 agar Soekarno-Hatta segera memproklamasikan kemerdekaan."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Kongres Pemuda II yang melahirkan ikrar Sumpah Pemuda dilaksanakan pada tanggal...",
            options = listOf("20 Mei 1908", "28 Oktober 1928", "10 November 1945", "1 Juni 1945"),
            answerIndex = 1,
            explanation = "Sumpah Pemuda diikrarkan pada 28 Oktober 1928 di Jakarta oleh pemuda-pemudi dari seluruh Nusantara."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Pahlawan wanita asal Aceh yang gigih memimpin perlawanan gerilya melawan penjajah Belanda adalah...",
            options = listOf("Cut Nyak Dien", "Martha Christina Tiahahu", "Nyi Ageng Serang", "R.A. Kartini"),
            answerIndex = 0,
            explanation = "Cut Nyak Dien berjuang memimpin pasukan di hutan Aceh setelah suaminya Teuku Umar gugur."
        ),

        // SULIT
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Perjanjian perundingan pertama antara pemerintah Indonesia dan Belanda setelah kemerdekaan adalah...",
            options = listOf("Perjanjian Renville", "Perjanjian Linggarjati", "Perjanjian Roem-Royen", "Konferensi Meja Bundar"),
            answerIndex = 1,
            explanation = "Perjanjian Linggarjati ditandatangani secara resmi pada 25 Maret 1947."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Konferensi Asia-Afrika (KAA) pertama kali diselenggarakan di Kota Bandung pada tahun...",
            options = listOf("1950", "1955", "1960", "1948"),
            answerIndex = 1,
            explanation = "KAA berlangsung 18-24 April 1955 di Gedung Merdeka Bandung dan melahirkan Dasasila Bandung."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Kerajaan Majapahit mencapai puncak masa kejayaan serta keemasannya di bawah pemerintahan Raja...",
            options = listOf("Raden Wijaya", "Jayanegara", "Hayam Wuruk", "Tribhuwana Tunggadewi"),
            answerIndex = 2,
            explanation = "Raja Hayam Wuruk memerintah tahun 1350-1389 didampingi oleh Mahapatih Gajah Mada."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Prasasti Ciaruteun dan Kebon Kopi yang terdapat jejak telapak kaki Raja Purnawarman merupakan peninggalan...",
            options = listOf("Kerajaan Tarumanagara", "Kerajaan Sunda", "Kerajaan Pajajaran", "Kerajaan Kalingga"),
            answerIndex = 0,
            explanation = "Prasasti tersebut membuktikan keberadaan Kerajaan Tarumanagara di wilayah Jawa Barat abad ke-5 Masehi."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Pertempuran sengit di Surabaya yang kemudian diperingati sebagai Hari Pahlawan terjadi pada tanggal...",
            options = listOf("10 November 1945", "17 Agustus 1945", "1 Maret 1949", "19 Desember 1948"),
            answerIndex = 0,
            explanation = "Pertempuran 10 November 1945 dipicu oleh tewasnya Brigadir Jenderal Mallaby dan heroiknya perlawanan rakyat Surabaya."
        ),

        // ==========================================
        // KATEGORI: TEKNOLOGI
        // ==========================================
        // MUDAH
        Question(
            category = Category.INFORMATIKA,
            level = Level.MUDAH,
            text = "Apakah kepanjangan dari singkatan WWW yang sering terlihat di alamat situs web?",
            options = listOf("World Wide Web", "World Web Wide", "Wide World Web", "Web World Wide"),
            answerIndex = 0,
            explanation = "WWW (World Wide Web) adalah sistem ruang informasi di internet yang terhubung melalui pranala hiperteks."
        ),
        Question(
            category = Category.INFORMATIKA,
            level = Level.MUDAH,
            text = "Komponen utama perangkat keras yang berfungsi sebagai \"otak\" pemroses data komputer adalah...",
            options = listOf("RAM", "Harddisk", "CPU (Processor)", "Power Supply"),
            answerIndex = 2,
            explanation = "CPU (Central Processing Unit) menjalankan perintah dan mengolah data dalam sistem komputer."
        ),
        Question(
            category = Category.INFORMATIKA,
            level = Level.MUDAH,
            text = "Sistem operasi perangkat bergerak (mobile OS) berbasis Linux yang dikembangkan Google adalah...",
            options = listOf("iOS", "Android", "Windows Phone", "Symbian"),
            answerIndex = 1,
            explanation = "Android adalah OS open-source paling populer untuk smartphone dan tablet di dunia."
        ),
        Question(
            category = Category.INFORMATIKA,
            level = Level.MUDAH,
            text = "Alat penunjuk (pointing device) yang digunakan untuk menggerakkan kursor di layar komputer disebut...",
            options = listOf("Keyboard", "Mouse", "Monitor", "Printer"),
            answerIndex = 1,
            explanation = "Mouse mempermudah navigasi antarmuka grafis (GUI) komputer."
        ),
        Question(
            category = Category.INFORMATIKA,
            level = Level.MUDAH,
            text = "Singkatan RAM pada spesifikasi perangkat komputer atau smartphone berarti...",
            options = listOf("Read Access Memory", "Random Access Memory", "Rapid Action Memory", "Run Application Memory"),
            answerIndex = 1,
            explanation = "RAM (Random Access Memory) menyimpan data sementara yang sedang aktif diproses oleh sistem."
        ),

        // SEDANG
        Question(
            category = Category.INFORMATIKA,
            level = Level.SEDANG,
            text = "Bahasa pemrograman modern yang direkomendasikan Google untuk pengembangan aplikasi Android adalah...",
            options = listOf("Java", "Kotlin", "Python", "Swift"),
            answerIndex = 1,
            explanation = "Kotlin diumumkan sebagai bahasa utama (first-class language) untuk Android sejak Google I/O 2017."
        ),
        Question(
            category = Category.INFORMATIKA,
            level = Level.SEDANG,
            text = "Ilmuwan komputer yang dikenal sebagai penemu World Wide Web (WWW) pada tahun 1989 adalah...",
            options = listOf("Bill Gates", "Steve Jobs", "Tim Berners-Lee", "Mark Zuckerberg"),
            answerIndex = 2,
            explanation = "Sir Tim Berners-Lee menciptakan WWW saat bekerja di laboratorium CERN, Swiss."
        ),
        Question(
            category = Category.INFORMATIKA,
            level = Level.SEDANG,
            text = "Istilah AI dalam dunia teknologi merupakan singkatan dari...",
            options = listOf("Automated Intelligence", "Artificial Intelligence", "Advanced Integration", "Algorithm Information"),
            answerIndex = 1,
            explanation = "Artificial Intelligence (Kecerdasan Buatan) merujuk pada pemodelan kecerdasan manusia pada mesin."
        ),
        Question(
            category = Category.INFORMATIKA,
            level = Level.SEDANG,
            text = "Perangkat penyimpanan data berbasis memori kilat yang jauh lebih cepat daripada HDD tradisional adalah...",
            options = listOf("SSD", "DVD", "Disket", "CD-ROM"),
            answerIndex = 0,
            explanation = "SSD (Solid State Drive) tidak memiliki komponen mekanis berputar sehingga kecepatan baca-tulisnya sangat tinggi."
        ),
        Question(
            category = Category.INFORMATIKA,
            level = Level.SEDANG,
            text = "Protokol aman enkripsi data pada situs web yang ditandai ikon gembok pada browser adalah...",
            options = listOf("HTTP", "HTTPS / SSL", "FTP", "SMTP"),
            answerIndex = 1,
            explanation = "HTTPS menggunakan SSL/TLS untuk mengamankan data transaksi informasi pengguna."
        ),

        // SULIT
        Question(
            category = Category.INFORMATIKA,
            level = Level.SULIT,
            text = "Arsitektur deep learning yang menjadi fondasi utama lahirnya Large Language Model (LLM) modern adalah...",
            options = listOf("Convolutional Neural Network (CNN)", "Transformer", "Recurrent Neural Network (RNN)", "Autoencoder"),
            answerIndex = 1,
            explanation = "Arsitektur Transformer diperkenalkan oleh tim Google dalam paper \"Attention Is All You Need\" (2017)."
        ),
        Question(
            category = Category.INFORMATIKA,
            level = Level.SULIT,
            text = "Struktur data linear yang bekerja dengan prinsip LIFO (Last In First Out) dinamakan...",
            options = listOf("Queue", "Stack", "Array", "Linked List"),
            answerIndex = 1,
            explanation = "Stack (Tumpukan) memasukkan dan mengambil data dari ujung yang sama (LIFO)."
        ),
        Question(
            category = Category.INFORMATIKA,
            level = Level.SULIT,
            text = "Berapa kompleksitas waktu (time complexity) terbaik algoritma Binary Search pada array terurut?",
            options = listOf("O(n)", "O(1)", "O(log n)", "O(n log n)"),
            answerIndex = 2,
            explanation = "Binary Search membagi ruang pencarian menjadi dua pada setiap langkah sehingga kompleksitasnya O(log n)."
        ),
        Question(
            category = Category.INFORMATIKA,
            level = Level.SULIT,
            text = "Perusahaan semi-konduktor yang memproduksi rangkaian chipset prosesor seri Snapdragon adalah...",
            options = listOf("Intel", "Qualcomm", "MediaTek", "NVIDIA"),
            answerIndex = 1,
            explanation = "Qualcomm meluncurkan Snapdragon yang banyak digunakan pada perangkat mobile tingkat global."
        ),
        Question(
            category = Category.INFORMATIKA,
            level = Level.SULIT,
            text = "Lisensi open source yang sangat fleksibel dan mengizinkan modifikasi bebas tanpa kewajiban komersial tertentu adalah...",
            options = listOf("GPL v3", "MIT License", "AGPL", "CC-BY-NC"),
            answerIndex = 1,
            explanation = "MIT License memberi kebebasan penuh bagi pengguna untuk menggunakan, mengubah, dan mendistribusikan ulang kode."
        ),

        // ==========================================
        // KATEGORI: SENI & HIBURAN
        // ==========================================
        // MUDAH
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Alat musik tradisional dari bambu asal Jawa Barat yang dimainkan dengan cara digoyangkan adalah...",
            options = listOf("Kolintang", "Angklung", "Gamelan", "Kecapi"),
            answerIndex = 1,
            explanation = "Angklung telah terdaftar sebagai Karya Agung Warisan Budaya Lisan dan Nonbendawi Manusia oleh UNESCO."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Karakter tikus ikonik yang diciptakan oleh Walt Disney pada tahun 1928 adalah...",
            options = listOf("Donald Duck", "Mickey Mouse", "Goofy", "Pluto"),
            answerIndex = 1,
            explanation = "Mickey Mouse pertama kali muncul secara resmi dalam film animasi bersuara Steamboat Willie."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Lagu kebangsaan Indonesia Raya diciptakan oleh komponis nasional bernama...",
            options = listOf("Ismail Marzuki", "W.R. Supratman", "C. Simanjuntak", "Kusbini"),
            answerIndex = 1,
            explanation = "Wage Rudolf Supratman pertama kali memperdengarkan lagu Indonesia Raya dengan biola pada Kongres Pemuda II."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Alat musik gesek berbahan kayu yang memiliki 4 dawai dan menghasilkan nada paling tinggi adalah...",
            options = listOf("Biola (Violin)", "Cello", "Kontrabas", "Viola"),
            answerIndex = 0,
            explanation = "Biola adalah instrumen dawai gesek terkecil dengan nada tertinggi dalam keluarga biola."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.MUDAH,
            text = "Dongeng fabel asal Indonesia yang menceritakan tentang hewan licik pemakan mentimun adalah...",
            options = listOf("Kancil", "Bawang Merah Bawang Putih", "Malin Kundang", "Keong Mas"),
            answerIndex = 0,
            explanation = "Cerita Si Kancil merupakan cerita rakyat populer tentang kecerdikan hewan kancil."
        ),

        // SEDANG
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Alat musik tradisional petik yang terbuat dari daun lontar dan bambu asal NTT adalah...",
            options = listOf("Sasando", "Sampe", "Tifa", "Gendang"),
            answerIndex = 0,
            explanation = "Sasando berasal dari Pulau Rote, Nusa Tenggara Timur."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Sutradara film berbakat Indonesia yang menggarap film fenomenal \"Laskar Pelangi\" (2008) adalah...",
            options = listOf("Joko Anwar", "Riri Riza", "Hanung Bramantyo", "Garin Nugroho"),
            answerIndex = 1,
            explanation = "Riri Riza menyutradarai film Laskar Pelangi yang diadaptasi dari novel karya Andrea Hirata."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Superhero fiksi Marvel yang mendapat kekuatan super setelah digigit laba-laba radioaktif adalah...",
            options = listOf("Iron Man", "Spider-Man", "Captain America", "Thor"),
            answerIndex = 1,
            explanation = "Spider-Man (Peter Parker) diciptakan oleh Stan Lee dan Steve Ditko."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Film yang meraih penghargaan Film Terbaik (Best Picture) pada Academy Awards (Oscar) tahun 2024 adalah...",
            options = listOf("Barbie", "Oppenheimer", "Poor Things", "Killers of the Flower Moon"),
            answerIndex = 1,
            explanation = "Oppenheimer karya Christopher Nolan memborong 7 Piala Oscar termasuk Best Picture dan Best Director."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SEDANG,
            text = "Genre musik populer yang berasal dari Korea Selatan dan memiliki penggemar global disebut...",
            options = listOf("J-Pop", "K-Pop", "C-Pop", "Britpop"),
            answerIndex = 1,
            explanation = "K-Pop (Korean Pop) mencakup berbagai grup vokal, tarian energik, dan produksi musik modern."
        ),

        // SULIT
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Komposer musik klasik dunia yang menciptakan Simfoni No. 9 meskipun mengalami ketulian total adalah...",
            options = listOf("Mozart", "Ludwig van Beethoven", "Johann Sebastian Bach", "Chopin"),
            answerIndex = 1,
            explanation = "Beethoven gubahan Simfoni No. 9 (Ode to Joy) dibuat ketika pendengarannya sudah tuli sepenuhnya."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Film animasi pertama yang berhasil memenangkan Piala Oscar kategori Best Animated Feature (2002) adalah...",
            options = listOf("Toy Story", "Shrek", "Monsters, Inc.", "Finding Nemo"),
            answerIndex = 1,
            explanation = "Shrek produksi DreamWorks memenangkan kategori animasi terbaik pertama saat kategori tersebut dibuka."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Seni pertunjukan bayangan kayu/kulit tradisional Indonesia yang ditetapkan UNESCO sebagai warisan mahakarya dunia adalah...",
            options = listOf("Wayang Kulit", "Ketoprak", "Ludruk", "Lenong"),
            answerIndex = 0,
            explanation = "Wayang Kulit diakui UNESCO pada 7 November 2003 sebagai warisan mahakarya budaya nonbendawi."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Penulis novel ternama Indonesia yang menciptakan novel tetralogi \"Laskar Pelangi\" adalah...",
            options = listOf("Pramoedya Ananta Toer", "Andrea Hirata", "Habiburrahman El Shirazy", "Tere Liye"),
            answerIndex = 1,
            explanation = "Andrea Hirata menulis Laskar Pelangi berdasarkan pengalaman masa kecilnya di Belitung."
        ),
        Question(
            category = Category.LITERASI,
            level = Level.SULIT,
            text = "Manakah film horor Indonesia yang berhasil menembus rekor penonton terbanyak di bioskop (10 juta+ penonton)?",
            options = listOf("KKN di Desa Penari", "Pengabdi Setan", "Siksa Kubur", "Agak Laen"),
            answerIndex = 0,
            explanation = "KKN di Desa Penari (2022) menjadi film Indonesia terlaris sepanjang masa dengan lebih dari 10 juta penonton."
        ),

        // ==========================================
        // KATEGORI: OLAHRAGA
        // ==========================================
        // MUDAH
        Question(
            category = Category.BIOLOGI,
            level = Level.MUDAH,
            text = "Berapa jumlah pemain dalam satu tim sepak bola yang bertanding di lapangan?",
            options = listOf("9 pemain", "10 pemain", "11 pemain", "12 pemain"),
            answerIndex = 2,
            explanation = "Setiap tim sepak bola menurunkan 11 pemain termasuk satu orang penjaga gawang (kiper)."
        ),
        Question(
            category = Category.BIOLOGI,
            level = Level.MUDAH,
            text = "Olahraga raket yang sangat populer di Indonesia dan rutin menyumbang medali emas Olimpiade adalah...",
            options = listOf("Tenis Lapangan", "Bulu Tangkis (Badminton)", "Tenis Meja", "Squash"),
            answerIndex = 1,
            explanation = "Bulu tangkis merupakan cabang olahraga andalan Indonesia di kancah internasional."
        ),
        Question(
            category = Category.BIOLOGI,
            level = Level.MUDAH,
            text = "Ajang olahraga multievent terbesar dan paling bergengsi di dunia yang diadakan setiap 4 tahun sekali adalah...",
            options = listOf("Olimpiade", "Piala Dunia", "Asian Games", "SEA Games"),
            answerIndex = 0,
            explanation = "Olimpiade mempertemukan atlet-atlet terbaik dari seluruh penjuru dunia."
        ),
        Question(
            category = Category.BIOLOGI,
            level = Level.MUDAH,
            text = "Nilai yang diperoleh tim dari satu kali lemparan bebas (free throw) yang masuk dalam bola basket adalah...",
            options = listOf("1 poin", "2 poin", "3 poin", "4 poin"),
            answerIndex = 0,
            explanation = "Lemparan bebas akibat pelanggaran bernilai 1 poin per lemparan masuk."
        ),
        Question(
            category = Category.BIOLOGI,
            level = Level.MUDAH,
            text = "Kejuaraan dunia sepak bola antarnegara terpopuler yang diselenggarakan oleh FIFA adalah...",
            options = listOf("Piala Dunia FIFA", "Liga Champions", "Copa America", "Piala Euro"),
            answerIndex = 0,
            explanation = "Piala Dunia FIFA diadakan setiap empat tahun sekali sejak 1930."
        ),

        // SEDANG
        Question(
            category = Category.BIOLOGI,
            level = Level.SEDANG,
            text = "Negara pemegang rekor juara Piala Dunia FIFA terbanyak sebanyak 5 kali gelar adalah...",
            options = listOf("Jerman", "Italia", "Argentina", "Brasil"),
            answerIndex = 3,
            explanation = "Brasil memenangkan Piala Dunia pada tahun 1958, 1962, 1970, 1994, dan 2002."
        ),
        Question(
            category = Category.BIOLOGI,
            level = Level.SEDANG,
            text = "Pukulan keras menukik ke area permainan lawan pada olahraga bulu tangkis disebut...",
            options = listOf("Drop shot", "Smash", "Lop", "Netting"),
            answerIndex = 1,
            explanation = "Smash dilakukan dengan memukul kok sekuat tenaga dari atas ke arah bawah lapangan lawan."
        ),
        Question(
            category = Category.BIOLOGI,
            level = Level.SEDANG,
            text = "Pebasket legendaris dunia yang meraih 6 gelar juara NBA bersama klub Chicago Bulls adalah...",
            options = listOf("LeBron James", "Kobe Bryant", "Michael Jordan", "Stephen Curry"),
            answerIndex = 2,
            explanation = "Michael Jordan diakui sebagai salah satu pebasket terbaik sepanjang masa."
        ),
        Question(
            category = Category.BIOLOGI,
            level = Level.SEDANG,
            text = "Panjang standar lapangan sepak bola internasional menurut aturan FIFA adalah berkisar...",
            options = listOf("80 - 90 meter", "100 - 110 meter", "120 - 130 meter", "90 - 95 meter"),
            answerIndex = 1,
            explanation = "Panjang lapangan sepak bola standar internasional adalah 100 hingga 110 meter."
        ),
        Question(
            category = Category.BIOLOGI,
            level = Level.SEDANG,
            text = "Nomor lari jarak pendek terpopuler (sprint) dalam cabang olahraga atletik adalah...",
            options = listOf("100 meter", "400 meter", "800 meter", "1.500 meter"),
            answerIndex = 0,
            explanation = "Lari 100 meter menentukan gelar manusia tercepat di dunia."
        ),

        // SULIT
        Question(
            category = Category.BIOLOGI,
            level = Level.SULIT,
            text = "Ganda putra bulu tangkis legendaris Indonesia yang dijuluki \"The Minions\" adalah pasangan...",
            options = listOf(
                "Ahsan / Hendra",
                "Marcus / Kevin",
                "Fajar / Rian",
                "Candra / Sigit"
            ),
            answerIndex = 1,
            explanation = "Marcus Fernaldi Gideon dan Kevin Sanjaya Sukamuljo dijuluki The Minions karena pergerakannya yang lincah dan cepat."
        ),
        Question(
            category = Category.BIOLOGI,
            level = Level.SULIT,
            text = "Berapa jumlah lingkaran/gelang saling bertautan pada logo resmi Olimpiade?",
            options = listOf("4 gelang", "5 gelang", "6 gelang", "7 gelang"),
            answerIndex = 1,
            explanation = "5 gelang Olimpiade mewakili lima benua di dunia (Biru, Kuning, Hitam, Hijau, Merah)."
        ),
        Question(
            category = Category.BIOLOGI,
            level = Level.SULIT,
            text = "Pembalap Formula 1 yang memegang rekor 7 gelar juara dunia bersama Michael Schumacher adalah...",
            options = listOf("Max Verstappen", "Lewis Hamilton", "Sebastian Vettel", "Fernando Alonso"),
            answerIndex = 1,
            explanation = "Sir Lewis Hamilton telah meraih 7 gelar juara dunia Formula 1."
        ),
        Question(
            category = Category.BIOLOGI,
            level = Level.SULIT,
            text = "Berapa jumlah poin minimun yang harus dicapai pemain tenis meja untuk memenangkan 1 set permainan standar?",
            options = listOf("11 poin", "15 poin", "21 poin", "25 poin"),
            answerIndex = 0,
            explanation = "Sejak aturan baru ITTF, 1 set tenis meja dimenangkan oleh pemain yang mencapai 11 poin lebih dulu (dengan selisih minimal 2 poin)."
        ),
        Question(
            category = Category.BIOLOGI,
            level = Level.SULIT,
            text = "Stadion megah di Qatar yang menjadi lokasi pertandingan babak Final Piala Dunia FIFA 2022 adalah...",
            options = listOf("Al Bayt Stadium", "Lusail Iconic Stadium", "Education City Stadium", "Ahmad bin Ali Stadium"),
            answerIndex = 1,
            explanation = "Lusail Iconic Stadium berkapasitas 88.000 penonton menjadi saksi kemenangan Argentina atas Prancis pada final 2022."
        )
    )
}
