import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Main {

    /**
     * Init class yang akan dipakai
     */
    private static MahasiswaHashTable hashTable = new MahasiswaHashTable();
    private static MahasiswaBST bst = new MahasiswaBST();
    private static PrerequisiteGraph graph = new PrerequisiteGraph();
    private static Scanner scanner = new Scanner(System.in);
    private static Util util = new Util(scanner);


    // Mendaftarkan data mahasiswa dan data matakuliah
    private static void initializeData() {
        // Data mahasiswa
        Mahasiswa[] mahasiswaList = {
                new Mahasiswa("2802681386", "SHODIQ DAFFA ANDRIAN", 3.75, "Computer Science"),
                new Mahasiswa("2802668560", "ISMAYA ALYA A' IDAH NASUHA", 3.76, "Computer Science"),
                new Mahasiswa("2802686115", "MUHAMMAD GENTA ATH THARRIQ", 3.78, "Computer Science"),
                new Mahasiswa("2802657494", "ANANG MA'RUF", 3.74, "Computer Science"),
                new Mahasiswa("2802686790", "SINTAVANIA ANABELA", 3.77, "Computer Science")
        };

        // Looping data list mahasiswa untuk dimasukkan ke hash table dan bst
        for (Mahasiswa mhs: mahasiswaList) {
            hashTable.tambahMahasiswa(mhs);
            bst.insert(mhs);
        }

        // Data matakuliah
        MataKuliah[] mkList = {
                new MataKuliah("CBP", "Character Building: Pancasila", 2),
                new MataKuliah("CBK", "Character Building: Kewarganegaraan", 3),
                new MataKuliah("DSA", "Data Structures and Algorithm Analysis", 4),
                new MataKuliah("ALP", "Algorithm & Programing", 4)
        };


        // Looping data list matakuliah untuk dimasukkan ke graph
        for (MataKuliah mk: mkList) {
            graph.tambahMataKuliah(mk);
        }

        // Prerequisite
        graph.tambahPrerequisite("DSA", "ALP");
        graph.tambahPrerequisite("CBK", "DSA");
        graph.tambahPrerequisite("CBP", "CBK");
    }

    private static void tampilkanMenuUtama() {
        System.out.println("\n========================================");
        System.out.println("         MENU UTAMA");
        System.out.println("========================================");
        System.out.println("1. Manajemen Data Mahasiswa");
        System.out.println("2. Peringkat & Pencarian Mahasiswa");
        System.out.println("3. Manajemen Mata Kuliah");
        System.out.println("4. Analisis Performa Sistem");
        System.out.println("0. Keluar");
        System.out.println("========================================");
    }

    private static void menuManajemenMahasiswa() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("    MANAJEMEN DATA MAHASISWA");
            System.out.println("========================================");
            System.out.println("1. Tambah Mahasiswa Baru");
            System.out.println("2. Cari Mahasiswa (berdasarkan NIM)");
            System.out.println("3. Hapus Mahasiswa");
            System.out.println("4. Tampilkan Semua Mahasiswa");
            System.out.println("5. Lihat Jumlah Mahasiswa");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.println("========================================");

            int pilihan = util.getIntInput("\nPilihan: ");

            switch (pilihan) {
                case 1: tambahMahasiswaBaru(); break;
                case 2: cariMahasiswa(); break;
                case 3: hapusMahasiswa(); break;
                case 4: tampilkanSemuaMahasiswa(); break;
                case 5: lihatJumlahMahasiswa(); break;
                case 0: return;
                default: System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static void tambahMahasiswaBaru() {
        System.out.println("\n--- TAMBAH MAHASISWA BARU ---");

        // Input NIM
        System.out.print("NIM: ");
        String nim = scanner.nextLine();

        // Validasi: cek apakah NIM sudah ada
        if (hashTable.cariMahasiswa(nim) != null) {
            System.out.println("NIM sudah terdaftar!");
            return;
        }

        // Input data mahasiswa
        System.out.print("Nama: ");
        String nama = scanner.nextLine();

        System.out.print("IPK (0.00 - 4.00): ");
        double ipk = util.getDoubleInput();

        // Validasi IPK
        if (ipk < 0 || ipk > 4.0) {
            System.out.println("IPK tidak valid!");
            return;
        }

        System.out.print("Jurusan: ");
        String jurusan = scanner.nextLine();

        // Buat objek mahasiswa baru
        Mahasiswa mhs = new Mahasiswa(nim, nama, ipk, jurusan);

        // Simpan ke Hash Table dan BST
        hashTable.tambahMahasiswa(mhs);
        bst.insert(mhs);

        System.out.println("\nMahasiswa berhasil ditambahkan!");
        System.out.println(mhs);
    }

    private static void cariMahasiswa() {
        System.out.println("\n--- CARI MAHASISWA ---");
        System.out.print("Masukkan NIM: ");
        String nim = scanner.nextLine();

        // Catat waktu mulai pencarian (untuk benchmark)
        long startTime = System.nanoTime();
        Mahasiswa mhs = hashTable.cariMahasiswa(nim);
        long endTime = System.nanoTime();

        // Hitung waktu eksekusi
        double waktu = (endTime - startTime) / 1_000_000.0;

        // Tampilkan hasil
        if (mhs != null) {
            System.out.println("\nMahasiswa ditemukan:");
            System.out.println("----------------------------------------");
            System.out.println("NIM     : " + mhs.getNim());
            System.out.println("Nama    : " + mhs.getNama());
            System.out.println("IPK     : " + String.format("%.2f", mhs.getIpk()));
            System.out.println("Jurusan : " + mhs.getJurusan());
            System.out.println("----------------------------------------");
            System.out.printf("Waktu pencarian: %.6f ms\n", waktu);
        } else {
            System.out.println("\nMahasiswa dengan NIM " + nim + " tidak ditemukan!");
        }
    }

    private static void hapusMahasiswa() {
        System.out.println("\n--- HAPUS MAHASISWA ---");
        System.out.print("Masukkan NIM yang akan dihapus: ");
        String nim = scanner.nextLine();

        // Cek apakah mahasiswa ada
        Mahasiswa mhs = hashTable.cariMahasiswa(nim);
        if (mhs == null) {
            System.out.println("Mahasiswa tidak ditemukan!");
            return;
        }

        // Tampilkan data mahasiswa yang akan dihapus
        System.out.println("\nData mahasiswa yang akan dihapus:");
        System.out.println(mhs);

        // Konfirmasi penghapusan
        System.out.print("\nApakah Anda yakin? (y/n): ");
        String konfirmasi = scanner.nextLine();

        if (konfirmasi.equalsIgnoreCase("y")) {
            // Hapus dari Hash Table
            boolean berhasil = hashTable.hapusMahasiswa(nim);
            if (berhasil) {
                System.out.println("Mahasiswa berhasil dihapus!");
            }
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    private static void tampilkanSemuaMahasiswa() {
        System.out.println("\n--- DAFTAR SEMUA MAHASISWA ---");
        hashTable.tampilkanMahasiswa();
    }

    private static void lihatJumlahMahasiswa() {
        int jumlah = hashTable.jumlahMahasiswa();
        System.out.println("\n========================================");
        System.out.println("  Total Mahasiswa: " + jumlah);
        System.out.println("========================================");
    }

    private static void menuPeringkatMahasiswa() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("  PERINGKAT & PENCARIAN MAHASISWA");
            System.out.println("========================================");
            System.out.println("1. Tampilkan Semua Mahasiswa (Terurut IPK)");
            System.out.println("2. Tampilkan Top N Mahasiswa");
            System.out.println("3. Cari Mahasiswa berdasarkan IPK");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.println("========================================");

            int pilihan = util.getIntInput("\nPilihan: ");

            switch (pilihan) {
                case 1: tampilkanMahasiswaTerurut(); break;
                case 2: tampilkanTopNMahasiswa(); break;
                case 3: cariMahasiswaByIPK(); break;
                case 0: return;
                default: System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static void tampilkanMahasiswaTerurut() {
        System.out.println("\n--- MAHASISWA TERURUT BERDASARKAN IPK ---");
        bst.inorderTraversal();
    }

    private static void tampilkanTopNMahasiswa() {
        System.out.println("\n--- TOP N MAHASISWA ---");
        System.out.print("Berapa mahasiswa yang ingin ditampilkan? (1-" +
                hashTable.jumlahMahasiswa() + "): ");
        int n = util.getIntInput();

        // Validasi input
        if (n < 1 || n > hashTable.jumlahMahasiswa()) {
            System.out.println("Jumlah tidak valid!");
            return;
        }

        // Tampilkan top N dari BST
        bst.tampilkanTopN(n);
    }

    private static void cariMahasiswaByIPK() {
        System.out.println("\n--- CARI MAHASISWA BERDASARKAN IPK ---");
        System.out.print("Masukkan IPK yang dicari (0.00 - 4.00): ");
        double ipk = util.getDoubleInput();

        // Validasi IPK
        if (ipk < 0 || ipk > 4.0) {
            System.out.println("IPK tidak valid!");
            return;
        }

        // Catat waktu pencarian
        long startTime = System.nanoTime();
        Mahasiswa mhs = bst.search(ipk);
        long endTime = System.nanoTime();
        double waktu = (endTime - startTime) / 1_000_000.0;

        // Tampilkan hasil
        if (mhs != null) {
            System.out.println("\nMahasiswa dengan IPK " + ipk + " ditemukan:");
            System.out.println("----------------------------------------");
            System.out.println("NIM     : " + mhs.getNim());
            System.out.println("Nama    : " + mhs.getNama());
            System.out.println("IPK     : " + String.format("%.2f", mhs.getIpk()));
            System.out.println("Jurusan : " + mhs.getJurusan());
            System.out.println("----------------------------------------");
            System.out.printf("Waktu pencarian: %.6f ms\n", waktu);
        } else {
            System.out.println("\nTidak ada mahasiswa dengan IPK " + ipk);
        }
    }

    private static void menuMataKuliah() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("      MANAJEMEN MATA KULIAH");
            System.out.println("========================================");
            System.out.println("1. Cek Mata Kuliah yang Bisa Diambil");
            System.out.println("2. Lihat Urutan Pengambilan Mata Kuliah");
            System.out.println("3. Lihat Rencana Studi Per Semester");
            System.out.println("4. Tambah Mata Kuliah Baru");
            System.out.println("5. Tambah Prerequisite");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.println("========================================");

            int pilihan = util.getIntInput("\nPilihan: ");

            switch (pilihan) {
                case 1: cekMataKuliahBisaDiambil(); break;
                case 2: lihatUrutanPengambilan(); break;
                case 3: lihatRencanaStudi(); break;
                case 4: tambahMataKuliahBaru(); break;
                case 5: tambahPrerequisiteBaru(); break;
                case 0: return;
                default: System.out.println("Pilihan tidak valid!");
            }
        }
    }

    private static void cekMataKuliahBisaDiambil() {
        System.out.println("\n--- CEK MATA KULIAH YANG BISA DIAMBIL ---");

        // Input mata kuliah yang sudah diambil
        System.out.println("\nMasukkan mata kuliah yang SUDAH diambil");
        System.out.println("(Pisahkan dengan koma. Contoh: IF101,IF102,MAT101)");
        System.out.println("(Kosongkan jika belum mengambil mata kuliah apapun)");
        System.out.print("\nInput: ");
        String input = scanner.nextLine().trim();

        // Parse input ke dalam Set
        Set<String> mkSudahDiambil = new HashSet<>();
        if (!input.isEmpty()) {
            String[] mkArray = input.split(",");
            for (String mk : mkArray) {
                mkSudahDiambil.add(mk.trim().toUpperCase());
            }
        }

        System.out.println("\nMata kuliah yang sudah diambil: " +
                (mkSudahDiambil.isEmpty() ? "Belum ada" : mkSudahDiambil));

        // Input mata kuliah yang ingin dicek
        System.out.print("\nMasukkan kode mata kuliah yang ingin dicek (contoh: IF201): ");
        String kodeMk = scanner.nextLine().trim().toUpperCase();

        // Cek menggunakan fungsi graph
        boolean bisa = graph.bisaDiambil(kodeMk, mkSudahDiambil);

        // Tampilkan hasil
        System.out.println("\n========================================");
        if (bisa) {
            System.out.println("  Mata kuliah " + kodeMk + " BISA diambil!");
            System.out.println("  Semua prerequisite sudah terpenuhi.");
        } else {
            System.out.println("  Mata kuliah " + kodeMk + " BELUM BISA diambil!");
            System.out.println("  Masih ada prerequisite yang belum dipenuhi.");
            System.out.println("\n  Lihat urutan pengambilan di menu 2.");
        }
        System.out.println("========================================");
    }

    private static void lihatUrutanPengambilan() {
        System.out.println("\n--- URUTAN PENGAMBILAN MATA KULIAH ---");

        // Tampilkan daftar mata kuliah
        System.out.println("\nDaftar mata kuliah yang tersedia:");
        System.out.println("IF101, IF102, IF103, IF201, IF202, IF203,");
        System.out.println("IF204, IF205, IF206, IF301, IF302, IF303");

        // Input mata kuliah target
        System.out.print("\nMasukkan kode mata kuliah target (contoh: IF301): ");
        String kodeMk = scanner.nextLine().trim().toUpperCase();

        // Tampilkan urutan menggunakan DFS
        System.out.println();
        graph.tampilkanUrutanPengambilan(kodeMk);
    }

    private static void lihatRencanaStudi() {
        System.out.println("\n--- RENCANA STUDI PER SEMESTER ---");

        // Dapatkan rencana dari topological sort
        List<List<String>> rencana = graph.rencanaSemester();

        System.out.println("\nRENCANA PENGAMBILAN MATA KULIAH:\n");

        int totalSKS = 0;

        // Loop setiap semester
        for (int i = 0; i < rencana.size(); i++) {
            System.out.println("========================================");
            System.out.println("         SEMESTER " + (i + 1));
            System.out.println("========================================");

            List<String> semester = rencana.get(i);
            int sksSemester = 0;

            // Loop mata kuliah di semester ini
            for (String kode : semester) {
                sksSemester += 3; // Asumsi setiap MK 3 SKS
                System.out.println("  - " + kode);
            }

            System.out.println("----------------------------------------");
            System.out.println("  Total SKS: " + sksSemester);
            System.out.println("========================================\n");

            totalSKS += sksSemester;
        }

        // Tampilkan ringkasan
        System.out.println("========================================");
        System.out.println("  Total SKS Keseluruhan: " + totalSKS + " SKS");
        System.out.println("  Total Semester: " + rencana.size());
        System.out.println("========================================");
    }

    private static void tambahMataKuliahBaru() {
        System.out.println("\n--- TAMBAH MATA KULIAH BARU ---");

        // Input data mata kuliah
        System.out.print("Kode Mata Kuliah (contoh: IF401): ");
        String kode = scanner.nextLine().trim().toUpperCase();

        System.out.print("Nama Mata Kuliah: ");
        String nama = scanner.nextLine();

        System.out.print("Jumlah SKS: ");
        int sks = util.getIntInput();

        // Buat objek mata kuliah
        MataKuliah mk = new MataKuliah(kode, nama, sks);

        // Tambahkan ke graph
        graph.tambahMataKuliah(mk);

        System.out.println("\nMata kuliah berhasil ditambahkan!");
        System.out.println(mk);
    }

    private static void tambahPrerequisiteBaru() {
        System.out.println("\n--- TAMBAH PREREQUISITE ---");

        System.out.println("Format: Mata Kuliah A -> Mata Kuliah B");
        System.out.println("(Artinya: A harus diambil sebelum B)");

        // Input kode mata kuliah
        System.out.print("\nKode Mata Kuliah A (prerequisite): ");
        String mkA = scanner.nextLine().trim().toUpperCase();

        System.out.print("Kode Mata Kuliah B (target): ");
        String mkB = scanner.nextLine().trim().toUpperCase();

        // Tambahkan prerequisite ke graph
        graph.tambahPrerequisite(mkA, mkB);

        System.out.println("\nPrerequisite berhasil ditambahkan!");
        System.out.println(mkA + " -> " + mkB);
        System.out.println("(" + mkA + " harus diambil sebelum " + mkB + ")");
    }

    private static void menuAnalisisPerforma() {
        System.out.println("\n========================================");
        System.out.println("      ANALISIS PERFORMA SISTEM");
        System.out.println("========================================\n");

        int iterations = 10000; // Jumlah iterasi untuk benchmark

        // ========================================
        // BENCHMARK 1: HASH TABLE
        // ========================================
        System.out.println("BENCHMARK 1: HASH TABLE");
        System.out.println("----------------------------------------");

        // Test pencarian
        long totalTime = 0;
        for (int i = 0; i < iterations; i++) {
            long start = System.nanoTime();
            hashTable.cariMahasiswa("12345");
            long end = System.nanoTime();
            totalTime += (end - start);
        }
        double avgHashSearch = totalTime / (double) iterations / 1_000_000.0;

        // Test insert
        totalTime = 0;
        for (int i = 0; i < 100; i++) {
            Mahasiswa temp = new Mahasiswa("99" + i, "Test", 3.0, "TI");
            long start = System.nanoTime();
            hashTable.tambahMahasiswa(temp);
            long end = System.nanoTime();
            totalTime += (end - start);
            hashTable.hapusMahasiswa("99" + i); // Cleanup
        }
        double avgHashInsert = totalTime / 100.0 / 1_000_000.0;

        System.out.printf("Operasi Pencarian (avg %d iterasi): %.6f ms\n", iterations, avgHashSearch);
        System.out.printf("Operasi Insert (avg 100 iterasi): %.6f ms\n", avgHashInsert);
        System.out.println("Kompleksitas: O(1) average case");
        System.out.println("\nKelebihan:");
        System.out.println("  - Sangat cepat untuk CRUD berdasarkan key");
        System.out.println("  - Ideal untuk pencarian data mahasiswa by NIM");
        System.out.println("Kekurangan:");
        System.out.println("  - Data tidak terurut");
        System.out.println("  - Membutuhkan handling collision");

        // ========================================
        // BENCHMARK 2: BST
        // ========================================
        System.out.println("\nBENCHMARK 2: BINARY SEARCH TREE");
        System.out.println("----------------------------------------");

        totalTime = 0;
        for (int i = 0; i < iterations; i++) {
            long start = System.nanoTime();
            bst.search(3.75);
            long end = System.nanoTime();
            totalTime += (end - start);
        }
        double avgBSTSearch = totalTime / (double) iterations / 1_000_000.0;

        System.out.printf("Operasi Pencarian (avg %d iterasi): %.6f ms\n", iterations, avgBSTSearch);
        System.out.println("Kompleksitas: O(log n) average, O(n) worst");
        System.out.println("\nKelebihan:");
        System.out.println("  - Data otomatis terurut");
        System.out.println("  - Cocok untuk range queries dan peringkat");
        System.out.println("  - Efisien untuk traversal terurut");
        System.out.println("Kekurangan:");
        System.out.println("  - Bisa menjadi unbalanced (worst case O(n))");
        System.out.println("  - Perlu self-balancing untuk performa optimal");

        // ========================================
        // BENCHMARK 3: GRAPH
        // ========================================
        System.out.println("\nBENCHMARK 3: GRAPH");
        System.out.println("----------------------------------------");

        long start = System.nanoTime();
        List<List<String>> hasil = graph.rencanaSemester();
        long end = System.nanoTime();
        double graphTime = (end - start) / 1_000_000.0;

        System.out.printf("Topological Sort: %.6f ms\n", graphTime);
        System.out.println("Kompleksitas: O(V + E) untuk DFS/BFS/Topological Sort");
        System.out.println("\nKelebihan:");
        System.out.println("  - Merepresentasikan relasi kompleks");
        System.out.println("  - Ideal untuk dependency & prerequisite");
        System.out.println("  - Dapat mendeteksi cycle");
        System.out.println("Kekurangan:");
        System.out.println("  - Memory intensive untuk graph besar");
        System.out.println("  - Kompleksitas tinggi untuk beberapa operasi");

        // ========================================
        // PERBANDINGAN
        // ========================================
        System.out.println("\n========================================");
        System.out.println("      PERBANDINGAN KECEPATAN");
        System.out.println("========================================");
        System.out.printf("Hash Table Search : %.6f ms (TERCEPAT)\n", avgHashSearch);
        System.out.printf("BST Search        : %.6f ms\n", avgBSTSearch);
        System.out.printf("Speedup Factor    : %.2fx\n\n", avgBSTSearch / avgHashSearch);

        // Tabel komparasi
        System.out.println("========================================");
        System.out.println("      TABEL KOMPLEKSITAS");
        System.out.println("========================================");
        System.out.println("Struktur Data  | Insert    | Search    | Delete");
        System.out.println("----------------------------------------");
        System.out.println("Hash Table     | O(1)*     | O(1)*     | O(1)*");
        System.out.println("BST            | O(log n)  | O(log n)  | O(log n)");
        System.out.println("Graph (DFS)    | O(1)      | O(V+E)    | O(V+E)");
        System.out.println("========================================");
        System.out.println("* Average case, worst O(n) dengan collision\n");

        // Use cases
        System.out.println("REKOMENDASI PENGGUNAAN:");
        System.out.println("----------------------------------------");
        System.out.println("\nHash Table:");
        System.out.println("  - Pencarian mahasiswa berdasarkan NIM");
        System.out.println("  - CRUD operations dengan key unik");
        System.out.println("  - Caching data yang sering diakses");

        System.out.println("\nBinary Search Tree:");
        System.out.println("  - Peringkat mahasiswa berdasarkan IPK");
        System.out.println("  - Range queries (IPK 3.5-4.0)");
        System.out.println("  - Data yang perlu diakses secara terurut");

        System.out.println("\nGraph:");
        System.out.println("  - Prerequisite mata kuliah");
        System.out.println("  - Dependency management");
        System.out.println("  - Path finding & network analysis");

        System.out.println("\n========================================");
        System.out.println("Tekan Enter untuk kembali...");
        scanner.nextLine();
    }


    public static void main(String[] args) {
        initializeData();
        while (true) {
            tampilkanMenuUtama();
            int pilihan = util.getIntInput("Pilihan Anda: ");

            // Routing berdasarkan pilihan user
            switch (pilihan) {
                case 1: menuManajemenMahasiswa(); break;
                case 2: menuPeringkatMahasiswa(); break;
                case 3: menuMataKuliah(); break;
                case 4: menuAnalisisPerforma(); break;
                case 0:
                    System.out.println("\n========================================");
                    System.out.println("  Terima kasih! Sampai jumpa!");
                    System.out.println("========================================");
                    return;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
}