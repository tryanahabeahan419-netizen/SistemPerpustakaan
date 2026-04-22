/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perpustakaan;

/**
 *
 * @author User
 */
public class Peminjaman {
    private final Buku buku;
    private final Anggota anggota;
    private final int lamaHari;

    public Peminjaman(Buku buku, Anggota anggota, int lamaHari) {
        this.buku = buku;
        this.anggota = anggota;
        this.lamaHari = lamaHari;
    }

    public int getLamaHari() {
        return lamaHari;
    }

    public Buku getBuku() {
        return buku;
    }
}