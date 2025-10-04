/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTSPraktikum;

/**
 *
 * @author INDYRA
 */
public class Anggota {
    private String nama;
    private int id;

    public Anggota(String nama, int id) {
        this.nama = nama;
        this.id = id;
    }

    public String getInfo() {
        return "ID: " + id + ", Nama: " + nama;
    }

    // Getter & Setter
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}