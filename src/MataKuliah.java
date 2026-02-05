public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;

    // Constructor
    public MataKuliah(String kode, String nama, int sks) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
    }

    // Getters
    public String getKode() {return kode;}
    public String getNama() {return nama;}
    public int getSks() {return sks;}

    // Method untuk menampilkan info mata kuliah
    @Override
    public String toString() {
        return kode + " - " + nama + " (" + sks + " SKS)";
    }
}
