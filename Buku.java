package Modul_4;

public class Buku {
    // Atribut untuk menyimpan kode buku
    private String kodeBuku;
    // Atribut untuk menyimpan judul buku
    private String judul;
    // Atribut untuk menyimpan tahun terbit buku
    private int tahunTerbit;
    // Atribut untuk menyimpan nama pengarang buku
    private String namaPengarang;

    // Konstruktor untuk membuat objek Buku dengan detail yang diberikan
    public Buku(String kodeBuku, String judul, int tahunTerbit, String namaPengarang) {
        // Menginisialisasi atribut kodeBuku dengan nilai yang diberikan
        this.kodeBuku = kodeBuku;
        // Menginisialisasi atribut judul dengan nilai yang diberikan
        this.judul = judul;
        // Menginisialisasi atribut tahunTerbit dengan nilai yang diberikan
        this.tahunTerbit = tahunTerbit;
        // Menginisialisasi atribut namaPengarang dengan nilai yang diberikan
        this.namaPengarang = namaPengarang;
    }

    // Metode untuk mendapatkan kode buku
    public String getKodeBuku() {
        return kodeBuku;
    }

    // Metode untuk mendapatkan judul buku
    public String getJudul() {
        return judul;
    }

    // Metode untuk mendapatkan tahun terbit buku
    public int getTahunTerbit() {
        return tahunTerbit;
    }

    // Metode untuk mendapatkan nama pengarang buku
    public String getNamaPengarang() {
        return namaPengarang;
    }
}

