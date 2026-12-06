/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package banksiswa;

/**
 *
 * @author putri
 */
import java.util.Scanner; // Java API

public class BankSiswa {

// Passing by reference (objek RekeningSiswa) & by value (double nominal)
    public static void tambahSetoran(RekeningSiswa rek, double nominal) {
        if (nominal >= 50000) {
            rek.setor(nominal, 2000); // Panggil overloaded method (dengan bonus Rp2.000)
        } else {
            rek.setor(nominal);        // Panggil overloaded method (tanpa bonus)
        }
    }    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Membuat objek
        try (Scanner sc = new Scanner(System.in)) {
            RekeningSiswa rek1 = new RekeningSiswa("Budi", 100000, "SMK AL WAHYU JAKARTA");
            
            int menu = -1;
            // Perulangan while & switch-case
            while (menu != 0) {
                System.out.println("\n1. Informasi");
                System.out.println("2. Setor");
                System.out.println("3. Tarik");
                System.out.println("0. Keluar");
                System.out.print("Pilih : ");
                menu = sc.nextInt();
                
                switch (menu) {
                    case 1 -> rek1.infoSaldo();
                    case 2 -> {
                        System.out.print("Nominal setor: ");
                        double setor = sc.nextDouble();
                        tambahSetoran(rek1, setor);
                    }
                    case 3 -> {
                        System.out.print("Nominal tarik: ");
                        double tarik = sc.nextDouble();
                        rek1.tarik(tarik);
                    }
                                                       
                    case 0 -> {
                        System.out.println("Total rekening terdaftar: " + Rekening.jumlahRekening);
                        System.out.println("Terima kasih telah menggunakan BANK SEJUTA SISWA.");
                    }
                    default -> System.out.println("Menu salah.");
                }
            }
        }
    }
}
    
    

