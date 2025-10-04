/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTSPraktikum;

/**
 *
 * @author INDYRA
 */
public class AnggotaMahasiswa extends Anggota {
    public AnggotaMahasiswa(String nama, int id) {
        super(nama, id);
    }

    @Override
    public String getInfo() {
        return "[Mahasiswa] " + getNama() + " (ID: " + getId() + ")";
    }
}