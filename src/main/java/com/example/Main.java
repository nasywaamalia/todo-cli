package com.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n==============================");
            System.out.println("      MICROSOFT TO DO");
            System.out.println("==============================");
            System.out.println("1. Lihat Task");
            System.out.println("2. Tambah Task");
            System.out.println("3. Edit Task");
            System.out.println("4. Hapus Task");
            System.out.println("5. Tandai Selesai");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("Fitur Lihat Task belum dibuat.");
                    break;

                case 2:
                    System.out.println("Fitur Tambah Task belum dibuat.");
                    break;

                case 3:
                    System.out.println("Fitur Edit Task belum dibuat.");
                    break;

                case 4:
                    System.out.println("Fitur Hapus Task belum dibuat.");
                    break;

                case 5:
                    System.out.println("Fitur Tandai Selesai belum dibuat.");
                    break;

                case 6:
                    System.out.println("Terima kasih.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia.");
            }

        } while (pilihan != 6);

        input.close();
    }
}