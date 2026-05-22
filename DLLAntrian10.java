// Class DLLAntrian10 digunakan untuk mengelola data antrian pembeli menggunakan Double Linked List
public class DLLAntrian10 {
    // head menunjuk node paling depan
    // tail menunjuk node paling belakang
    NodePembeli10 head;
    NodePembeli10 tail;

    // Variabel untuk memberikan nomor antrean otomatis dimulai dari 1
    int nomorAntrian = 1;

    // Method tambahAntrian() digunakan untuk menambahkan pembeli ke antrian paling belakang
    public void tambahAntrian(Pembeli10 pembeli) {

        // prev = tail, node sebelumnya adalah node terakhir
        // nomorAntrian, nomor antrean sekarang
        // pembeli, data pembeli
        // next = null, karena node berada di belakang
        NodePembeli10 newNode = new NodePembeli10(tail, nomorAntrian, pembeli, null);

        // Mengecek apakah linked list kosong
        if (head == null) {
            // Jika kosong maka node baru menjadi head, tail
            head = tail = newNode;
        } else {
            // Node terakhir dihubungkan ke node baru
            tail.next = newNode;
            // Tail dipindahkan ke node baru
            tail = newNode;
        }

        System.out.println("Antrian berhasil ditambahkan dengan nomor : " + nomorAntrian);
        // Nomor antrean ditambah 1 untuk pembeli berikutnya
        nomorAntrian++;
    }

    // Method tampilAntrian() digunakan untuk menampilkan seluruh data antrian pembeli
    public void tampilAntrian() {
        // Mengecek apakah antrian kosong
        if (head == null) {
            System.out.println("Antrian kosong");
            return;
        }

        NodePembeli10 current = head;
        // Variabel current digunakan untuk traversal mulai dari head
        System.out.println("=================================");
        System.out.println("Daftar Antrian Pembeli");
        System.out.println("=================================");
        System.out.printf("%-15s %-15s %-15s\n", "No Antrian", "Nama", "No HP");

        // Traversal berjalan selama node masih ada
        while (current != null) {
            System.out.printf("%-15d %-15s %-15s\n", current.nomorAntrian, current.data.namaPembeli, current.data.noHp);
            // Pindah ke node berikutnya
            current = current.next;
        }
    }

    // Method hapusAntrian() digunakan untuk menghapus antrian paling depan
    public NodePembeli10 hapusAntrian() {
        // Mengecek apakah antrian kosong
        if (head == null) {
            System.out.println("Antrian kosong");
            return null;
        }

        // Menyimpan node pertama yang akan dihapus
        NodePembeli10 keluar = head;
        // Jika hanya satu node maka linked list dikosongkan
        if (head == tail) {
            head = tail = null;
        } else {
            // Head berpindah ke node berikutnya
            head = head.next;
            // Prev dari head baru dibuat null
            head.prev = null;
        }
        return keluar;
        // Mengembalikan data node yang dihapus
    }
    
    // Modififkasi CM 2
    // Menambahkan method peekAntrian() untuk melihat pembeli paling depan tanpa menghapus linked list
    public void peekAntrian() {
        // Mengecek apakah antrian kosong
        if (head == null) {
            System.out.println("Antrian kosong");
            return;
            // Jika kosong maka program berhenti
        }
        // Menampilkan data pembeli yang posisinya paling depan
        System.out.println("=================================");
        System.out.println("Lihat Pembeli Berikutnya");
        System.out.println("=================================");
        System.out.println("No Antrian : " + head.nomorAntrian);
        System.out.println("Nama       : " + head.data.namaPembeli);
        System.out.println("No HP      : " + head.data.noHp);
    }
}