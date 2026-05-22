// Class DLLPesanan10 digunakan untuk menyimpan data pesanan menggunakan Double Linked List
public class DLLPesanan10 {
    // head node pertama
    // tail node terakhir
    NodePesanan10 head;
    NodePesanan10 tail;

    // Method tambahPesanan()  untuk menambahkan data pesanan ke linked list
    public void tambahPesanan(Pesanan10 pesanan, String namaPemesan) {

        // Membuat node baru
        NodePesanan10 newNode = new NodePesanan10(tail, pesanan, namaPemesan, null);

        // Jika linked list kosong
        if (head == null) {
            // Maka node baru menjadi head dan tail
            head = tail = newNode;
        } else {
            // Node baru ditambahkan di bagian belakang
            tail.next = newNode;
            // Tail dipindahkan ke node paling belakang
            tail = newNode;
        }
    }

    // Method sortingPesanan() digunakan untuk mengurutkan data pesanan berdasarkan nama pesanan menggunakan Bubble Sort manual
    public void sortingPesanan() {
        // Jika list kosong maka method berhenti
        if (head == null) {
            return;
        }

        // Variable untuk mengecek apakah terjadi pertukaran data
        boolean tukar;

        // Do while bubble sort
        do {
            // Awalnya dianggap tidak ada pertukaran
            tukar = false;
            // Traversal dimulai dari head
            NodePesanan10 current = head;
            // Membandingkan node sekarang dengan node berikutnya
            while (current.next != null) {
                // Membandingkan nama pesanan. Jika hasil > 0 berarti urutannya salah
                if (current.data.namaPesanan.compareToIgnoreCase(current.next.data.namaPesanan) > 0) {
                    // Menyimpan data sementara
                    Pesanan10 tempPesanan = current.data;
                    String tempNama = current.namaPemesan;

                    // Menukar data node
                    // Node sekarang diisi data node berikutnya
                    current.data = current.next.data;
                    current.namaPemesan = current.next.namaPemesan;
                    // Node berikutnya diisi data sementara
                    current.next.data = tempPesanan;
                    current.next.namaPemesan = tempNama;
                    // Menandakan terjadi pertukaran data
                    tukar = true;
                }
                // Pindah ke node berikutnya
                current = current.next;
            }
        // Sorting terus berjalan sampai tidak ada pertukaran lagi
        } while (tukar);
    }

    // Method tampilPesanan() digunakan untuk menampilkan laporan seluruh pesanan
    public void tampilPesanan() {

        // Mengecek apakah kosong
        if (head == null) {
            System.out.println("Belum ada pesanan");
            return;
        }

        // Pesanan diurutkan sebelum ditampilkan
        sortingPesanan();

        // Traversal dimulai dari head
        NodePesanan10 current = head;

        System.out.println("==========================================");
        System.out.println("LAPORAN PESANAN (URUT NAMA PESANAN)");
        System.out.println("==========================================");
        System.out.printf("%-18s %-20s %-10s\n", "Kode Pesanan", "Nama Pesanan", "Harga");

        // Traversal linked list dimulai dari head
        while (current != null) {
            System.out.printf("%-18d %-20s %-10d\n", current.data.kodePesanan, current.data.namaPesanan, current.data.harga);

            // Pindah ke node berikutnya
            current = current.next;
        }
    }
}