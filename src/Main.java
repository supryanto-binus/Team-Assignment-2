import java.util.Scanner;

public class Main {
    private static CustomerQueue queue = new CustomerQueue();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== SISTEM MANAJEMEN ANTRIAN RESTORAN ===");
        System.out.println("Menggunakan Single Linked List");
        System.out.println();

        boolean running = true;
        while (running) {
            showMenu();
            int choice = getChoice();

            switch (choice) {
                case 1:
                    addCustomer();
                    break;
                case 2:
                    serveCustomer();
                    break;
                case 3:
                    showQueue();
                    break;
                case 4:
                    showNextCustomer();
                    break;
                case 5:
                    showQueueInfo();
                    break;
                case 6:
                    running = false;
                    System.out.println("Terima kasih telah menggunakan sistem antrian restoran!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Silakan pilih 1-6.");
            }

            if (running) {
                System.out.println("\nTekan Enter untuk melanjutkan...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("            MENU SISTEM ANTRIAN");
        System.out.println("=".repeat(50));
        System.out.println("1. Tambah Pelanggan ke Antrian");
        System.out.println("2. Layani Pelanggan (Pop)");
        System.out.println("3. Tampilkan Antrian");
        System.out.println("4. Lihat Pelanggan Berikutnya");
        System.out.println("5. Info Antrian");
        System.out.println("6. Keluar");
        System.out.println("=".repeat(50));
        System.out.print("Pilih menu (1-6): ");
    }

    private static int getChoice() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine();
            return choice;
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }

    private static void addCustomer() {
        System.out.println("\n--- TAMBAH PELANGGAN ---");
        System.out.print("Nama pelanggan: ");
        String name = scanner.nextLine();

        System.out.print("Nomor meja: ");
        try {
            int tableNumber = scanner.nextInt();
            scanner.nextLine();

            Customer newCustomer = new Customer(name, tableNumber);
            queue.push(newCustomer);
        } catch (Exception e) {
            scanner.nextLine();
            System.out.println("Nomor meja tidak valid!");
        }
    }

    private static void serveCustomer() {
        System.out.println("\n--- LAYANI PELANGGAN ---");
        Customer served = queue.pop();
        if (served != null) {
            System.out.println("✓ Pelanggan " + served.getName() + " telah dilayani!");
        }
    }

    private static void showQueue() {
        System.out.println("\n--- TAMPILKAN ANTRIAN ---");
        queue.displayQueue();
    }

    private static void showNextCustomer() {
        System.out.println("\n--- PELANGGAN BERIKUTNYA ---");
        Customer next = queue.peek();
        if (next != null) {
            System.out.println("Pelanggan berikutnya: " + next);
        } else {
            System.out.println("Tidak ada pelanggan dalam antrian.");
        }
    }

    private static void showQueueInfo() {
        System.out.println("\n--- INFO ANTRIAN ---");
        System.out.println("Total pelanggan dalam antrian: " + queue.getSize());
        System.out.println("Status antrian: " + (queue.isEmpty() ? "KOSONG" : "ADA " + queue.getSize() + " PELANGGAN"));

        if (!queue.isEmpty()) {
            Customer next = queue.peek();
            System.out.println("Pelanggan berikutnya: " + next.getName() + " (Meja " + next.getTableNumber() + ")");
        }

        System.out.println("\nKeterangan Sistem:");
        System.out.println("• Menggunakan Single Linked List");
        System.out.println("• FIFO (First In First Out)");
        System.out.println("• Efisiensi O(1) untuk push dan pop");
    }
}