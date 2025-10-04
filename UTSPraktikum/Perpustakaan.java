/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTSPraktikum;
import java.util.ArrayList;

/**
 *
 * @author INDYRA
 */
public class Perpustakaan implements Transaksi {
    private ArrayList<Buku> daftarBuku = new ArrayList<>();
    private ArrayList<Anggota> daftarAnggota = new ArrayList<>();

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
        System.out.println(" Buku berhasil ditambahkan!");
    }

    public void tambahAnggota(Anggota anggota) {
        daftarAnggota.add(anggota);
        System.out.println(" Anggota berhasil ditambahkan!");
    }

    @Override
    public void pinjamBuku(int idAnggota, String judulBuku) {
        Anggota anggota = null;
        for (Anggota a : daftarAnggota) {
            if (a.getId() == idAnggota) {
                anggota = a;
                break;
            }
        }

        Buku buku = null;
        for (Buku b : daftarBuku) {
            if (b.getJudul().equalsIgnoreCase(judulBuku)) {
                buku = b;
                break;
            }
        }

        if (anggota == null || buku == null) {
            System.out.println(" Anggota atau Buku tidak ditemukan!");
            return;
        }

        if (buku.pinjam()) {
            System.out.println(" " + anggota.getNama() + " berhasil meminjam \"" + buku.getJudul() + "\"");
        } else {
            System.out.println(" Stok buku habis!");
        }
    }

    @Override
    public void kembalikanBuku(int idAnggota, String judulBuku) {
        Anggota anggota = null;
        for (Anggota a : daftarAnggota) {
            if (a.getId() == idAnggota) {
                anggota = a;
                break;
            }
        }

        Buku buku = null;
        for (Buku b : daftarBuku) {
            if (b.getJudul().equalsIgnoreCase(judulBuku)) {
                buku = b;
                break;
            }
        }

        if (anggota == null || buku == null) {
            System.out.println(" Anggota atau Buku tidak ditemukan!");
            return;
        }

        buku.kembali();
        System.out.println(" " + anggota.getNama() + " mengembalikan \"" + buku.getJudul() + "\"");
    }

    public void tampilkanBuku() {
        System.out.println("\n Daftar Buku:");
        for (Buku b : daftarBuku) {
            System.out.println(b.getInfo());
        }
    }

    public void tampilkanAnggota() {
        System.out.println("\nDaftar Anggota:");
        for (Anggota a : daftarAnggota) {
            System.out.println(a.getInfo());
        }
    }
}
