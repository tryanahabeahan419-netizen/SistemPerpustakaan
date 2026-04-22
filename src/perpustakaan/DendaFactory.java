/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perpustakaan;

/**
 *
 * @author User
 */
public class DendaFactory {

    public static StrategiDenda create(String jenis) {
        if (jenis.equalsIgnoreCase("harian")) {
            return new DendaHarian();
        } else if (jenis.equalsIgnoreCase("mingguan")) {
            return new DendaMingguan();
        } else {
            return new DendaTidakAda();
        }
    }
}