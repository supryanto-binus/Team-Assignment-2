public class RestaurantQueueSystem {

    public static void main(String[] args) {
        System.out.println("=== SISTEM MANAJEMEN ANTRIAN RESTORAN ===");
        System.out.println("Menggunakan Single Linked List");
        System.out.println();

        CustomerQueue queue = new CustomerQueue();

        System.out.println("1. Menambahkan pelanggan ke antrian:");
        queue.push(new Customer("Ahmad", 1));
        queue.push(new Customer("Sari", 2));
        queue.push(new Customer("Budi", 3));
        queue.push(new Customer("Nina", 4));

        System.out.println("\n2. Melayani pelanggan (pop operation):");
        queue.pop();
        queue.pop();

        System.out.println("\n3. Menambahkan pelanggan baru:");
        queue.push(new Customer("Dani", 5));
        queue.push(new Customer("Eka", 6));

        System.out.println("\n4. Melayani sisa pelanggan:");
        while (!queue.isEmpty()) {
            queue.pop();
        }

        System.out.println("\n5. Mencoba melayani dari antrian kosong:");
        queue.pop();

        System.out.println("\n=== DEMONSTRASI SELESAI ===");
        System.out.println();
        System.out.println("PENJELASAN STRUKTUR DATA:");
        System.out.println(
            "- Single Linked List dipilih untuk implementasi antrian (queue)"
        );
        System.out.println(
            "- Push: Menambah pelanggan di akhir antrian (rear)"
        );
        System.out.println(
            "- Pop: Melayani pelanggan dari depan antrian (front)"
        );
        System.out.println(
            "- FIFO (First In First Out): Pelanggan yang datang pertama dilayani pertama"
        );
        System.out.println("- Efisiensi: O(1) untuk operasi push dan pop");
    }
}
