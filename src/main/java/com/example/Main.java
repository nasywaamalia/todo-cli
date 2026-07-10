package com.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Inisialisasi Repository dan Service
        TaskRepository repository = new TaskRepositoryImpl();
        TaskService taskService = new TaskService(repository);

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
            input.nextLine(); // Membersihkan Enter

            switch (pilihan) {

                case 1:
                    taskService.viewTasks();
                    break;

                case 2:
                    System.out.print("Masukkan Judul Task: ");
                    String title = input.nextLine();
                    taskService.addTask(title);
                    break;

                case 3:
                    System.out.print("Masukkan ID Task: ");
                    int editId = input.nextInt();
                    input.nextLine();

                    System.out.print("Masukkan Judul Baru: ");
                    String newTitle = input.nextLine();

                    taskService.editTask(editId, newTitle);
                    break;

                case 4:
                    System.out.print("Masukkan ID Task: ");
                    int deleteId = input.nextInt();
                    input.nextLine();

                    taskService.deleteTask(deleteId);
                    break;

                case 5:
                    System.out.print("Masukkan ID Task: ");
                    int completeId = input.nextInt();
                    input.nextLine();

                    taskService.completeTask(completeId);
                    break;

                case 6:
                    System.out.println("Terima kasih telah menggunakan Microsoft To Do CLI.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 6);

        input.close();
    }
}