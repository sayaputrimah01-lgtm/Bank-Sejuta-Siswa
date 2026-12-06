/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banksiswa;

/**
 *
 * @author putri
 */
// Inheritance ('extends')
public class RekeningSiswa extends Rekening {
    private final String sekolah;

    public RekeningSiswa(String namaPemilik, double saldoAwal, String sekolah) {
        super(namaPemilik, saldoAwal); // Panggil constructor superclass
        this.sekolah = sekolah;
    }

    // Overriding method superclass
    @Override
    public void infoSaldo() {
        super.infoSaldo(); // Panggil method superclass
        System.out.println("Sekolah: " + sekolah);
    }
}
    

