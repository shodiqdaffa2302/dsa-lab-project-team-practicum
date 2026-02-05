/**
 * Implementasi Binary Search Tree untuk mengurutkan mahasiswa berdasarkan IPK
 * BST memungkinkan data terurut otomatis
 */
public class MahasiswaBST {

    /**
     * Class Node untuk Binary Search Tree
     * Setiap node menyimpan data mahasiswa dan pointer ke left & right child
     */
    public static class BSTNode {
        Mahasiswa data; // Data mahasiswa
        BSTNode left, right; // Pointer ke child kiri dan kanan

        // Constructor node baru
        public BSTNode(Mahasiswa data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    private BSTNode root;

    // Constructor - buat tree kosong
    public MahasiswaBST() {
        root = null;
    }

    /**
     * Fungsi: Insert mahasiswa ke dalam BST (public method)
     * Kompleksitas: O(log n) average, O(n) worst case
     * Parameter: objek Mahasiswa yang akan dimasukkan
     */
    public void insert(Mahasiswa mhs) {
        // Panggil fungsi rekursif untuk insert
        root = insertRec(root, mhs);
    }

    /**
     * Fungsi rekursif untuk insert node baru
     * BST diurutkan berdasarkan IPK (descending - tertinggi di kiri)
     */
    private BSTNode insertRec(BSTNode root, Mahasiswa mhs) {
        // Jika node kosong, buat node baru di sini
        if (root == null) {
            return new BSTNode(mhs);
        }

        // Rekursif: tentukan apakah insert ke kiri atau kanan
        // IPK lebih tinggi -> ke kiri (descending order)
        if (mhs.getIpk() > root.data.getIpk()) {
            root.left = insertRec(root.left, mhs);
        } else {
            root.right = insertRec(root.right, mhs);
        }

        return root;
    }

    /**
     * Fungsi: Traversal inorder untuk menampilkan mahasiswa terurut
     * Kompleksitas: O(n) - mengunjungi semua node
     * Urutan: Left -> Root -> Right (menghasilkan data terurut)
     */
    public void inorderTraversal() {
        System.out.println("Mahasiswa terurut berdasarkan IPK");
        inorderRec(root);
    }

    // Fungsi rekursif untuk inorder traversal
    private void inorderRec(BSTNode root) {
        if (root != null) {
            inorderRec(root.left); // Akses subtree kiri
            System.out.println(root.data); // Proses node saat ini
            inorderRec(root.right); // Akses subtree kanan
        }
    }

    /**
     * Fungsi: Mencari mahasiswa dengan IPK tertentu
     * Kompleksitas: O(log n) average, O(n) worst case
     * Parameter: IPK yang dicari
     * Return: objek Mahasiswa jika ditemukan, null jika tidak
     */
    public Mahasiswa search(double ipk) {
        return searchRec(root, ipk);
    }

    // Fungsi rekursif untuk pencarian
    private Mahasiswa searchRec(BSTNode root, double ipk) {
        // Node kosong atau IPK ketemu
        if (root == null || root.data.getIpk() == ipk) {
            return (root == null) ? null : root.data;
        }

        // Cari di subtree kiri atau kanan
        if (ipk > root.data.getIpk()) {
            return searchRec(root.left, ipk); // Cari di kiri (IPK lebih tinggi)
        }

        return searchRec(root.right, ipk); // Cari di kanan (IPK lebih rendah)
    }

    /**
     * Fungsi: Menampilkan top N mahasiswa dengan IPK tertinggi
     * Parameter: n = jumlah mahasiswa yang ingin ditampilkan
     */
    public void tampilkanTopN(int n) {
        System.out.println("Top " +  n +" Mahasiswa");
        // Array untuk tracking berapa mahasiswa sudah ditampilkan
        topNRec(root, n, new int[]{0});
    }

    // Fungsi rekursif untuk menampilkan top N
    private void topNRec(BSTNode root, int n, int[] count) {
        // Hentikan jika sudah menampilkan N mahasiswa
        if (root != null && count[0] < n) {
            topNRec(root.left, n, count); // Akses kiri dulu (IPK tertinggi)

            // Tampilkan data jika belum mencapai N
            if (count[0] < n) {
                System.out.println((count[0] + 1) + ". " + root.data);
                count[0]++; // Increment counter
            }
            topNRec(root.right, n, count); // Akses node kanan
        }
    }
}
