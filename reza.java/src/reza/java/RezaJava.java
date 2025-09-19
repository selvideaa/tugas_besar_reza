/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package reza.java;

import java.util.Scanner;


/**
 *
 * @author Lenovo
 */
public class RezaJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input= new Scanner(System.in);{
         // Daftar harga makanan
        String[] paketMakanan = {
            "Paket Ayam - Rp.15.000",
            "Paket Ikan - Rp.20.000",
            "Paket Daging - Rp.30.000",
            "Paket Sayur - Rp.10.000"
        };

        // Menampilkan menu
        System.out.println("=== Paket Makanan ===");
        for (int i = 0; i < paketMakanan.length; i++) {
            System.out.println((i + 1) + ". " + paketMakanan[i]);
        }

        int totalHarga = 0;
        StringBuilder pesanan = new StringBuilder();
        boolean memilihLagi = true;
        
        while (memilihLagi) {
            System.out.print("\nPilih paket (1-4) atau 0 untuk selesai: ");
            int pilihan = input.nextInt(); // ✅ gunakan input, bukan Scanner

            if (pilihan == 0) {
                memilihLagi = false; // berhenti memilih
            } else if (pilihan >= 1 && pilihan <= 4) {
                // Menambahkan paket yang dipilih ke pesanan
                pesanan.append(paketMakanan[pilihan - 1]).append("\n");

                // Tambahkan harga sesuai pilihan (pakai switch)
                switch (pilihan) {
                    case 1:
                        totalHarga += 15000;
                        System.out.println("Anda memilih Paket Ayam.");
                        break;
                    case 2:
                        totalHarga += 20000;
                        System.out.println("Anda memilih Paket Ikan.");
                        break;
                    case 3:
                        totalHarga += 30000;
                        System.out.println("Anda memilih Paket Daging.");
                        break;
                    case 4:
                        totalHarga += 10000;
                        System.out.println("Anda memilih Paket Sayur.");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid.");
                }
            } else {
                System.out.println("Pilihan tidak valid, coba lagi.");
            }
        }

        // Menampilkan pesanan dan total harga
        if (pesanan.length() > 0) {
            System.out.println("\nPesanan Anda:");
            System.out.println(pesanan);
            System.out.println("Total harga: Rp." + totalHarga);
        } else {
            System.out.println("\nTidak ada paket yang dipilih.");
        }

        input.close();
       }
    }
}

        
    

    
    

