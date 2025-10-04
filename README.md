Program ini dibuat untuk mengelola data buku dan anggota perpustakaan.
Pengguna bisa menambah buku, menambah anggota (mahasiswa atau dosen), meminjam buku, mengembalikan buku, dan melihat daftar buku maupun anggota.
Class Buku itu menyimpan data buku seperti judul, penulis, dan stok. Menerapkan encapsulation karena atribut dibuat private dan diakses lewat getter/setter.
Class Anggota menyimpan data dasar anggota seperti nama dan ID. Juga memakai encapsulation dan memiliki method getInfo() untuk menampilkan data anggota.
Class AnggotaMahasiswa dan AnggotaDosen, keduanya turunan dari class Anggota (inheritance). Masing-masing menimpa method getInfo() agar menampilkan keterangan sesuai tipe anggota (polymorphism).
Transaksi merupakan interface yang mendefinisikan metode pinjamBuku() dan kembalikanBuku(). Interface ini dijalankan oleh class Perpustakaan.
Class Perpustakaan Menjadi pusat pengelolaan data buku dan anggota. Mengimplementasikan interface Transaksi, dan berisi proses peminjaman serta pengembalian buku. Class ini menggunakan branching (if/switch) untuk mengecek data buku dan anggota.
Main adalah class utama tempat program dijalankan. Class ini menampilkan menu pilihan, membaca input dari pengguna dengan Scanner, dan memanggil fungsi dari class lain sesuai pilihan.
