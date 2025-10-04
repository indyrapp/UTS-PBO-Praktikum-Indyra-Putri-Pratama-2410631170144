/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTSPraktikum;
import java.util.Scanner;

/**
 *
 * @author INDYRA
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Perpustakaan perpustakaan = new Perpustakaan();

        while (true) {
            System.out.println("\n---- SISTEM PERPUSTAKAAN ----");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tambah Anggota");
            System.out.println("3. Pinjam Buku");
            System.out.println("4. Kembalikan Buku");
            System.out.println("5. Tampilkan Daftar Buku");
            System.out.println("6. Tampilkan Daftar Anggota");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            int pilih = input.nextInt();
            input.nextLine(); // buang enter

            switch (pilih) {
                case 1:
                    System.out.print("Judul Buku: ");
                    String judul = input.nextLine();
                    System.out.print("Penulis: ");
                    String penulis = input.nextLine();
                    System.out.print("Stok: ");
                    int stok = input.nextInt();
                    perpustakaan.tambahBuku(new Buku(judul, penulis, stok));
                    break;

                case 2:
                    System.out.print("Nama Anggota: ");
                    String nama = input.nextLine();
                    System.out.print("ID Anggota: ");
                    int id = input.nextInt();
                    System.out.print("Tipe (1 = Mahasiswa, 2 = Dosen): ");
                    int tipe = input.nextInt();

                    if (tipe == 1) {
                        perpustakaan.tambahAnggota(new AnggotaMahasiswa(nama, id));
                    } else {
                        perpustakaan.tambahAnggota(new AnggotaDosen(nama, id));
                    }
                    break;

                case 3:
                    System.out.print("ID Anggota: ");
                    int idPinjam = input.nextInt();
                    input.nextLine();
                    System.out.print("Judul Buku: ");
                    String judulPinjam = input.nextLine();
                    perpustakaan.pinjamBuku(idPinjam, judulPinjam);
                    break;

                case 4:
                    System.out.print("ID Anggota: ");
                    int idKembali = input.nextInt();
                    input.nextLine();
                    System.out.print("Judul Buku: ");
                    String judulKembali = input.nextLine();
                    perpustakaan.kembalikanBuku(idKembali, judulKembali);
                    break;

                case 5:
                    perpustakaan.tampilkanBuku();
                    break;

                case 6:
                    perpustakaan.tampilkanAnggota();
                    break;

                case 0:
                    System.out.println("Terima kasih, keluar dari sistem.");
                    System.exit(0);

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
}