
package Modul_4;

import java.util.ArrayList; // Import ArrayList untuk menyimpan daftar buku
import java.util.Scanner; // Import Scanner untuk mengambil input dari pengguna

public class KelolaBuku {
    private ArrayList<Buku> daftarBuku; // Atribut untuk menyimpan daftar buku dalam bentuk ArrayList

    public KelolaBuku() { // Konstruktor untuk membuat objek KelolaBuku dan menginisialisasi daftarBuku
        daftarBuku = new ArrayList<>(); // Inisialisasi daftarBuku sebagai ArrayList baru
    }

    public void tambahBuku() { // Metode untuk menambahkan buku baru ke dalam daftarBuku
        Scanner scanner = new Scanner(System.in); // Buat objek Scanner untuk mengambil input dari pengguna
        System.out.println("Masukkan jumlah buku baru yang akan disimpan:"); // Tampilkan pesan untuk meminta jumlah
                                                                             // buku
        int jumlahBuku = scanner.nextInt(); // Ambil jumlah buku dari pengguna
        scanner.nextLine();

        for (int i = 0; i < jumlahBuku; i++) { // Untuk setiap buku yang akan ditambahkan
            System.out.println("Masukkan kode buku:"); // Tampilkan pesan untuk meminta kode buku
            String kodeBuku = scanner.nextLine(); // Ambil kode buku dari pengguna
            System.out.println("Masukkan judul buku:"); // Tampilkan pesan untuk meminta judul buku
            String judul = scanner.nextLine(); // Ambil judul buku dari pengguna
            System.out.println("Masukkan tahun terbit:"); // Tampilkan pesan untuk meminta tahun terbit
            int tahunTerbit = scanner.nextInt(); // Ambil tahun terbit dari pengguna
            scanner.nextLine();
            System.out.println("Masukkan nama pengarang:"); // Tampilkan pesan untuk meminta nama pengarang
            String namaPengarang = scanner.nextLine(); // Ambil nama pengarang dari pengguna

            // Membuat objek Buku baru dan menambahkannya ke daftarBuku
            Buku buku = new Buku(kodeBuku, judul, tahunTerbit, namaPengarang);
            daftarBuku.add(buku); // Tambahkan buku ke daftarBuku
        }
    }

    public void tampilkanDaftarBuku() { // Metode untuk menampilkan daftar buku yang telah disimpan
        System.out.println("Daftar Buku:"); // Tampilkan judul daftar buku
        for (Buku buku : daftarBuku) { // Untuk setiap buku dalam daftarBuku
            System.out.println("Kode Buku: " + buku.getKodeBuku() + ", Judul: " + buku.getJudul() + ", Tahun Terbit: "
                    + buku.getTahunTerbit() + ", Nama Pengarang: " + buku.getNamaPengarang()); // Tampilkan detail buku
        }
    }

    public void tampilkanBukuTahunTertentu() { // Metode untuk menampilkan buku yang terbit pada tahun tertentu
        Scanner scanner = new Scanner(System.in); // Buat objek Scanner untuk mengambil input dari pengguna
        System.out.println("Masukkan tahun terbit:"); // Tampilkan pesan untuk meminta tahun terbit
        int tahun = scanner.nextInt(); // Ambil tahun terbit dari pengguna

        System.out.println("Buku yang terbit pada tahun " + tahun + ":"); // Tampilkan judul buku berdasarkan tahun
                                                                          // terbit
        for (Buku buku : daftarBuku) { // Untuk setiap buku dalam daftarBuku
            if (buku.getTahunTerbit() == tahun) { // Jika tahun terbit buku sama dengan tahun yang diminta
                System.out.println("Kode Buku: " + buku.getKodeBuku() + ", Judul: " + buku.getJudul()
                        + ", Tahun Terbit: " + buku.getTahunTerbit() + ", Nama Pengarang: " + buku.getNamaPengarang()); // Tampilkan
                                                                                                                        // detail
                                                                                                                        // buku
            }
        }
    }

    public void tampilkanBukuPengarangTertentu() { // Metode untuk menampilkan buku yang ditulis oleh pengarang tertentu
        Scanner scanner = new Scanner(System.in); // Buat objek Scanner untuk mengambil input dari pengguna
        System.out.println("Masukkan nama pengarang:"); // Tampilkan pesan untuk meminta nama pengarang
        String namaPengarang = scanner.nextLine(); // Ambil nama pengarang dari pengguna

        System.out.println("Buku yang ditulis oleh " + namaPengarang + ":"); // Tampilkan judul buku berdasarkan nama
                                                                             // pengarang
        for (Buku buku : daftarBuku) { // Untuk setiap buku dalam daftarBuku
            if (buku.getNamaPengarang().equalsIgnoreCase(namaPengarang)) { // Jika nama pengarang buku sama dengan nama
                                                                           // yang diminta (case-insensitive)
                System.out.println("Kode Buku: " + buku.getKodeBuku() + ", Judul: " + buku.getJudul()
                        + ", Tahun Terbit: " + buku.getTahunTerbit() + ", Nama Pengarang: " + buku.getNamaPengarang()); // Tampilkan
                                                                                                                        // detail
                                                                                                                        // buku
            }
        }
    }
}
