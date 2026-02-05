import java.util.HashMap;

/**
 * Implementasi Hash Table untuk menyimpan data mahasiswa
 * Menggunakan NIM sebagai key untuk pencarian cepat O(1)
 */
public class MahasiswaHashTable {
    // HashMap untuk menyimpan data mahasiswa dengan key = NIM
    private HashMap<String, Mahasiswa> table;

    // contructor untuk menginisiasi table kosong
    public MahasiswaHashTable() {
        table = new HashMap<>();
    }

    /**
     * Fungsi: Menambah mahasiswa baru ke dalam hash table
     * Kompleksitas: O(1) average case
     * Parameter: objek Mahasiswa yang akan ditambahkan
     */
    public void tambahMahasiswa(Mahasiswa mhs) {
        // Masukkan mahasiswa dengan NIM sebagai key
        table.put(mhs.getNim(), mhs);
        System.out.println("Mahasiswa berhasil ditambahkan: " + mhs.getNama());
    }

    /**
     * Fungsi: Mencari mahasiswa berdasarkan NIM
     * Kompleksitas: O(1) average case
     * Parameter: NIM yang dicari
     * Return: objek Mahasiswa jika ditemukan, null jika tidak
     */
    public Mahasiswa cariMahasiswa(String nim) {
        // HashMap langsung mengambil value berdasarkan key (NIM)
        return table.get(nim);
    }

    /**
     * Fungsi: Menghapus mahasiswa dari hash table
     * Kompleksitas: O(1) average case
     * Parameter: NIM mahasiswa yang akan dihapus
     * Return: true jika berhasil, false jika NIM tidak ditemukan
     */
    public boolean hapusMahasiswa(String nim) {
        // Mencari berdasarkan index nim yang sama
        if (table.containsKey(nim)) {
            // Hapus dari table dan simpan data yang dihapus
            Mahasiswa removed = table.remove(nim);
            System.out.println("Mahasiswa berhasil dihapus: " + removed.getNama());
            return true;
        }

        return false;
    }

    /**
     * Fungsi: Menampilkan semua mahasiswa yang terdaftar
     * Kompleksitas: O(n) dimana n = jumlah mahasiswa
     */
    public void tampilkanMahasiswa() {
        // Cek apakah table kosong
        if (table.isEmpty()) {
            System.out.println("Tidak ada data mahasiswa");
            return;
        }
        System.out.println("Daftar Mahasiswa");
        // Loop semua mahasiswa dan tampilkan data table
        table.values().forEach(System.out::println);
    }

    /**
     * Fungsi: Menghitung jumlah mahasiswa terdaftar
     * Kompleksitas: O(1)
     * Return: jumlah mahasiswa
     */
    public int jumlahMahasiswa() {
        return table.size();
    }
}
