import java.util.*;

/**
 * Implementasi Graph untuk merepresentasikan prerequisite mata kuliah
 * Menggunakan Adjacency List untuk efisiensi memori
 */
public class PrerequisiteGraph {
    // Map untuk menyimpan data mata kuliah (key = kode MK)
    private Map<String, MataKuliah> mataKuliah;

    // Adjacency list untuk menyimpan relasi prerequisite
    // Key = kode MK, Value = list kode MK yang jadi prerequisite
    private Map<String, List<String>> adjacencyList; // kode -> list prerequisite

    // Constructor - inisialisasi struktur data kosong
    public PrerequisiteGraph() {
        mataKuliah = new HashMap<>();
        adjacencyList = new HashMap<>();
    }

    /**
     * Fungsi: Menambah mata kuliah baru ke graph
     * Kompleksitas: O(1)
     */
    public void tambahMataKuliah(MataKuliah mk) {
        // Simpan data mata kuliah
        mataKuliah.put(mk.getKode(), mk);

        // Inisialisasi adjacency list kosong untuk MK ini
        adjacencyList.putIfAbsent(mk.getKode(), new ArrayList<>());
    }

    /**
     * Fungsi: Menambah relasi prerequisite
     * Kompleksitas: O(1)
     * Parameter: kodeMkAsal = prerequisite, kodeMkTujuan = MK yang butuh prerequisite
     * Contoh: tambahPrerequisite("IF101", "IF102")
     *         artinya IF101 harus diambil sebelum IF102
     */
    public void tambahPrerequisite(String kodeMkAsal, String kodeMkTujuan) {
        // Tambahkan kodeMkAsal ke list prerequisite kodeMkTujuan
        adjacencyList.get(kodeMkTujuan).add(kodeMkAsal);
    }

    /**
     * Fungsi: Mengecek apakah mata kuliah bisa diambil (BFS approach)
     * Kompleksitas: O(E) dimana E = jumlah prerequisite
     * Parameter: kodeMk = MK yang ingin dicek, mkDiambil = set MK yang sudah diambil
     * Return: true jika semua prerequisite sudah dipenuhi
     */
    public boolean bisaDiambil(String kodeMk, Set<String> mkDiambil) {
        // Ambil list prerequisite untuk MK ini
        List<String> prerequisites = adjacencyList.get(kodeMk);

        // Jika tidak ada prerequisite, langsung bisa diambil
        if (prerequisites == null || prerequisites.isEmpty()) {
            return true;
        }

        // Cek apakah semua prerequisite sudah ada di mkDiambil
        return mkDiambil.containsAll(prerequisites);
    }

    /**
     * Fungsi: Menampilkan urutan pengambilan MK menggunakan DFS
     * Kompleksitas: O(V + E) dimana V = vertex, E = edge
     * Parameter: kodeMkTarget = MK yang ingin diambil
     */
    public void tampilkanUrutanPengambilan(String kodeMkTarget) {
        // Set untuk tracking node yang sudah dikunjungi (hindari cycle)
        Set<String> visited = new HashSet<>();

        // List untuk menyimpan urutan hasil DFS
        List<String> urutan = new ArrayList<>();

        // Jalankan DFS dari target MK
        dfsUrutan(kodeMkTarget, visited, urutan);

        // Tampilkan hasil
        System.out.println("Urutan pengambilan mata kuliah");
        System.out.println("Untuk mengambil: " + mataKuliah.get(kodeMkTarget));
        System.out.println("Urutan yang harus diambil: ");

        // Tampilkan dari belakang karena DFS menyimpan terbalik
        for (int i = urutan.size() - 1; i >=0; i--) {
            String kode = urutan.get(i);
            System.out.println((urutan.size() - i) + ". " + mataKuliah.get(kode));
        }
    }

    /**
     * Fungsi rekursif DFS untuk mencari urutan prerequisite
     */
    private void dfsUrutan(String kode, Set<String> visited, List<String> urutan) {
        // Jika sudah dikunjungi, skip
        if (visited.contains(kode)) return;

        // Tandai sebagai sudah dikunjungi
        visited.add(kode);

        // Ambil list prerequisite untuk MK ini
        List<String> prerequisites = adjacencyList.get(kode);

        // Rekursif: kunjungi semua prerequisite terlebih dahulu
        if (prerequisites != null) {
            for (String prereq: prerequisites) {
                dfsUrutan(prereq, visited, urutan);
            }
        }

        // Tambahkan MK ini ke urutan setelah semua prerequisite diproses
        urutan.add(kode);
    }

    /**
     * Fungsi: Membuat rencana semester menggunakan Topological Sort
     * Kompleksitas: O(V + E)
     * Return: List semester, setiap semester berisi list kode MK
     * Algoritma: Kahn's Algorithm untuk topological sort
     */
    public List<List<String>> rencanaSemester() {
        // Map untuk menyimpan in-degree setiap vertex
        // In-degree = jumlah prerequisite yang harus dipenuhi
        Map<String, Integer> inDegree = new HashMap<>();

        // List hasil per semester
        List<List<String>> hasilPersemester = new ArrayList<>();

        // Hitung in-degree untuk setiap mata kuliah
        for (String mk: adjacencyList.keySet()) {
            inDegree.putIfAbsent(mk, 0); // inisialisasi

            // Untuk setiap prerequisite, tambahkan in-degree MK tersebut
            for (String prereq: adjacencyList.get(mk)) {
                inDegree.put(mk, inDegree.getOrDefault(mk,0) + 1);
            }
        }

        // Queue untuk BFS - mulai dari MK dengan in-degree 0
        // In-degree 0 = tidak ada prerequisite
        Queue<String> queue = new LinkedList<>();
        for (String mk: adjacencyList.keySet()) {
            if (inDegree.getOrDefault(mk, 0) == 0) {
                queue.offer(mk);
            }
        }

        // Proses queue sampai kosong
        while (!queue.isEmpty()) {
            int size = queue.size(); // MK yang bisa diambil semester ini
            List<String> semester = new ArrayList<>();

            // Proses semua MK di semester ini
            for (int i = 0; i < size; i++) {
                String current = queue.poll();
                semester.add(current);

                // Update in-degree untuk MK yang bergantung pada current
                for (String mk: adjacencyList.keySet()) {
                    // Jika mk memiliki current sebagai prerequisite
                    if (adjacencyList.get(mk).contains(current)) {
                        // Kurangi in-degree (satu prerequisite terpenuhi)
                        inDegree.put(mk, inDegree.get(mk) - 1);

                        // Jika in-degree = 0, bisa diambil semester depan
                        if (inDegree.get(mk) == 0) {
                            queue.offer(mk);
                        }
                    }
                }
            }

            // Simpan semester ini ke hasil
            hasilPersemester.add(semester);
        }

        return hasilPersemester;
    }
}
