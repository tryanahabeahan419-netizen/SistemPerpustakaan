/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perpustakaan;

/**
 *
 * @author User
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PerpustakaanService service = new PerpustakaanService();

        // Data awal
        service.tambahBuku(new Buku("Java OOP", "Tryana"));
        service.tambahBuku(new Buku("Struktur Data", "Budi"));
        service.tanbahBuku(new Buku("Pemograman Berorientasi Objek", "Ratna"));

        System.out.println("=== SISTEM PERPUSTAKAAN ===");
        service.tampilBuku();

        System.out.print("\nMasukkan nama anggota: ");
        String nama = input.nextLine();
        Anggota anggota = new Anggota(nama, "A01");

        System.out.print("Pilih buku: ");
        String judul = input.nextLine();

        Buku buku = service.cariBuku(judul);

        if (buku == null || !buku.isTersedia()) {
            System.out.println("Buku tidak tersedia!");
            return;
        }

        System.out.print("Lama pinjam (hari): ");
        int hari = input.nextInt();
        input.nextLine();

        System.out.print("Jenis denda (harian/mingguan/tidak): ");
        String jenis = input.nextLine();

        StrategiDenda strategi = DendaFactory.create(jenis);

        int denda = strategi.hitungDenda(hari);

        buku.setTersedia(false);

        System.out.println("\n=== HASIL ===");
        System.out.println("Nama: " + anggota.getNama());
        System.out.println("Buku: " + buku.getJudul());
        System.out.println("Denda: Rp " + denda);
    }
}