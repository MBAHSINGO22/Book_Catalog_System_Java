# 📚 Book Catalog System Java

Sistem Katalog Buku Sederhana di Java  
Proyek Java yang mengimplementasikan aplikasi untuk mengelola daftar buku dengan penambahan, tampilan, dan filter berdasarkan tahun terbit atau pengarang.

## 📖 Deskripsi Proyek
Proyek pembelajaran Java yang mengimplementasikan sistem katalog buku dengan input konsol.  
Proyek ini berfokus pada:

- 📊 **Buku.java**: Kelas untuk merepresentasikan buku dengan atribut kode buku, judul, tahun terbit, dan nama pengarang, serta metode getter untuk akses data.  
- 🔍 **KelolaBuku.java**: Kelas utama untuk mengelola daftar buku menggunakan ArrayList, dengan metode untuk menambah buku, menampilkan daftar buku, filter buku berdasarkan tahun terbit, dan filter buku berdasarkan nama pengarang.  
- 🛠️ **BukuMain.java**: Kelas utama untuk menguji sistem dengan memanggil metode penambahan buku, tampilan daftar, dan filter tahun/pengarang.  

Proyek ini terdiri dari tiga file Java (`Buku.java`, `BukuMain.java`, `KelolaBuku.java`) dalam paket `Modul_4`.🟢

## 🧠 Teknologi
- Java

## 📂 Struktur File
```
Book_Catalog_System_Java/
├── src/Modul_4/
├── BukuMain.java           # 🛠️ Kelas utama untuk pengujian
├── Buku.java               # 📊 Kelas untuk data buku
├── KelolaBuku.java         # 🔍 Kelas untuk pengelolaan katalog buku
```


## 🟢 Catatan
- Program menerima input jumlah buku, kemudian detail setiap buku (kode, judul, tahun terbit, nama pengarang) melalui konsol.  
- Filter tahun terbit dan nama pengarang juga diminta melalui input konsol.  
- Daftar buku disimpan dalam **ArrayList** dan ditampilkan dengan format sederhana.  

## 📈 Contoh Output
```
Masukkan jumlah buku baru yang akan disimpan:
2
Masukkan kode buku:
001
Masukkan judul buku:
JAVA
Masukkan tahun terbit:
2020
Masukkan nama pengarang:
EUGENIUS
Masukkan kode buku:
002
Masukkan judul buku:
C
Masukkan tahun terbit:
2022
Masukkan nama pengarang:
ADI

Daftar Buku:
Kode Buku: 001, Judul: JAVA, Tahun Terbit: 2020, Nama Pengarang: EUGENIUS
Kode Buku: 002, Judul: C, Tahun Terbit: 2022, Nama Pengarang: ADI

Masukkan tahun terbit:
2022
Buku yang terbit pada tahun 2022:
Kode Buku: 002, Judul: C, Tahun Terbit: 2022, Nama Pengarang: ADI

Masukkan nama pengarang:
ADI
Buku yang ditulis oleh ADI:
Kode Buku: 002, Judul: C, Tahun Terbit: 2022, Nama Pengarang: ADI
```

## 👨‍💻 Pengembang
**MBAHSINGO22**  
🔗 [GitHub](https://github.com/MBAHSINGO22)
