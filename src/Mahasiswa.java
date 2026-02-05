public class Mahasiswa {
    private String nim;
    private String nama;
    private double ipk;
    private String jurusan;

    // Constructor untuk membuat objek mahasiswa baru
    Mahasiswa(String nim, String nama, double ipk, String jurusan) {
        this.nim = nim;
        this.nama = nama;
        this.ipk = ipk;
        this.jurusan = jurusan;
    }

    // Getters
    String getNim() {return nim;}
    String getNama() {return nama;}
    double getIpk() {return ipk;}
    String getJurusan() {return jurusan;}

    // Setters
    void setIpk(double ipk) {this.ipk = ipk;}

    // Method untuk menampilkan data mahasiswa dalam format string
    @Override
    public String toString() {
        return String.format("NIM: %s, Nama: %s, IPK: %.2f, Jurusan: %s", nim, nama, ipk, jurusan);
    }
}
