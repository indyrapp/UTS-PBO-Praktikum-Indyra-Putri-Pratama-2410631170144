/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTSPraktikum;

/**
 *
 * @author INDYRA
 */
public class Buku {
    private String judul;
    private String penulis;
    private int stok;   // encapsulation

    public Buku(String judul, String penulis, int stok) {
        this.judul = judul;
        this.penulis = penulis;
        this.stok = stok;
    }

    public boolean pinjam() {
        if (stok > 0) {
            stok--;
            return true;
        }
        return false;
    }

    public void kembali() {
        stok++;
    }

    public String getInfo() {
        return judul + " oleh " + penulis + " | Stok: " + stok;
    }

    // Getter & Setter
    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }
}