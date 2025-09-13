package Modul_4;

public class BukuMain {
    // Metode utama yang dijalankan saat program dijalankan
    public static void main(String[] args) {
        // Membuat objek KelolaBuku untuk mengelola daftar buku
        KelolaBuku kelolaBuku = new KelolaBuku();
        // Memanggil metode tambahBuku untuk menambahkan buku baru ke dalam daftar
        kelolaBuku.tambahBuku();
        // Memanggil metode tampilkanDaftarBuku untuk menampilkan daftar buku yang telah
        // disimpan
        kelolaBuku.tampilkanDaftarBuku();
        // Memanggil metode tampilkanBukuTahunTertentu untuk menampilkan buku yang
        // terbit pada tahun tertentu
        kelolaBuku.tampilkanBukuTahunTertentu();
        // Memanggil metode tampilkanBukuPengarangTertentu untuk menampilkan buku yang
        // ditulis oleh pengarang tertentu
        kelolaBuku.tampilkanBukuPengarangTertentu();
    }
}
