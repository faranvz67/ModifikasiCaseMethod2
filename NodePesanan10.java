// Class NodePesanan10 digunakan sebagai node pada Double Linked List data pesanan
public class NodePesanan10 {
    // Menyimpan object pesanan
    Pesanan10 data;
    // Menyimpan nama pembeli yang memesan
    String namaPemesan;

    // prev menunjuk node sebelumnya
    // next menunjuk node berikutnya
    NodePesanan10 prev;
    NodePesanan10 next;

    // Konstruktor untuk membuat node pesanan
    NodePesanan10(NodePesanan10 prev, Pesanan10 data, String namaPemesan, NodePesanan10 next) {
        // Mengisi isi node dengan data parameter
        this.prev = prev;
        this.data = data;
        this.namaPemesan = namaPemesan;
        this.next = next;
    }
}