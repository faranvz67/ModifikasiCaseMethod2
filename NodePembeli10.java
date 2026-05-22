// Class NodePembeli10 digunakan sebagai node pada Double Linked List data antrian pembeli
public class NodePembeli10 {
    // Digunakan untuk menyimpan nomor antrian pembeli
    int nomorAntrian;
    // Variabel data menyimpan object pembeli
    Pembeli10 data;

    // prev menunjuk node sebelumnya
    // next menunjuk node berikutnya
    NodePembeli10 prev;
    NodePembeli10 next;

    // Konstruktor berparameter
    NodePembeli10(NodePembeli10 prev, int nomorAntrian, Pembeli10 data, NodePembeli10 next) {
        // Mengisi atribut node dengan parameter yang diterima
        this.prev = prev;
        this.nomorAntrian = nomorAntrian;
        this.data = data;
        this.next = next;
    }
}