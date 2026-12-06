/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banksiswa;

/**
 *
 * @author putri
 */
public class Rekening {
//  protected agar bisa diakses subclass
    protected String namaPemilik;
    protected double saldo;

    // static variable & static block
    public static String kodeSekolah = "NPSN 20103246";
    public static int jumlahRekening = 0;
    
    static {
        System.out.println("=========================");
        System.out.println(" -- BANK SEJUTA SISWA --");
        System.out.println("    - " + kodeSekolah + " -");
        System.out.println("=========================");
    }

    // Constructor + keyword 'this'
    public Rekening(String namaPemilik, double saldoAwal) {
        this.namaPemilik = namaPemilik;
        this.saldo = saldoAwal;
        jumlahRekening++;
    }

    // Method Overloading (setor tunai biasa & setor tunai + bonus)
    public void setor(double jumlah) {
        saldo += jumlah;
        System.out.println("Setor Rp" + (int) jumlah + " berhasil.");
    }

    public void setor(double jumlah, double bonus) {
        saldo += (jumlah + bonus);
        System.out.println("Setor Rp" + (int) jumlah + " + bonus Rp" + (int) bonus + " berhasil.");
    }

    public void tarik(double jumlah) {
       
        // Percabangan if-else
        if (jumlah <= saldo) {
            saldo -= jumlah;
            System.out.println("Tarik Rp" + (int) jumlah + " berhasil.");
        } else {
            System.out.println("Saldo tidak cukup!");
        }
    }

    // Akan di-override oleh subclass
    public void infoSaldo() {
        System.out.println("Pemilik: " + namaPemilik);
        System.out.println("Saldo  : Rp" + (int) saldo);
    }
}    

