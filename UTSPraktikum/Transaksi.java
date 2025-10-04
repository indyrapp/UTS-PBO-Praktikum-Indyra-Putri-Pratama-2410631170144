/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTSPraktikum;

/**
 *
 * @author INDYRA
 */
public interface Transaksi {
    void pinjamBuku(int idAnggota, String judulBuku);
    void kembalikanBuku(int idAnggota, String judulBuku);
}
