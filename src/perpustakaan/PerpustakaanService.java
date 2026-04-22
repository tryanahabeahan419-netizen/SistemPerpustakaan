/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perpustakaan;

/**
 *
 * @author User
 */
import java.util.ArrayList;

public class PerpustakaanService {
    private final ArrayList<Buku> daftarBuku = new ArrayList<>();

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }

    public void tampilBuku() {
        for (Buku b : daftarBuku) {
            b.tampil();
        }
    }

    public Buku cariBuku(String judul) {
        for (Buku b : daftarBuku) {
            if (b.getJudul().equalsIgnoreCase(judul)) {
                return b;
            }
        }
        return null;
    }

    void tanbahBuku(Buku buku) {
        daftarBuku.add(buku);
    }
}