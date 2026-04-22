/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perpustakaan;

/**
 *
 * @author User
 */
public class DendaMingguan implements StrategiDenda {
    @Override
    public int hitungDenda(int hari) {
        return (hari / 7) * 5000;
    }
}