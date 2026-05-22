import java.util.Scanner;
// Class MainRoyalDelish10 digunakan sebagai program utama sistem antrian
public class MainRoyalDelish10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Membuat object linked list antrian dan pesanan yang menggunakan struktur data DLL
        DLLAntrian10 antrian = new DLLAntrian10();
        DLLPesanan10 pesanan = new DLLPesanan10();
        
        // Modifikasi CM 2
        // Menambahkan 4 data dummy pembeli ke antrean awal
        antrian.tambahAntrian(new Pembeli10("Hijume", "087856439090"));
        antrian.tambahAntrian(new Pembeli10("Alek", "086745376545"));
        antrian.tambahAntrian(new Pembeli10("Yazuke", "084528743907"));
        antrian.tambahAntrian(new Pembeli10("Nino", "085432764397"));

        // Variabel pilih digunakan untuk menyimpan pilihan menu user
        int pilih;

        do {
            System.out.println("=================================");
            System.out.println("SISTEM ANTRIAN ROYAL DELISH");
            System.out.println("=================================");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Cetak Antrian");
            System.out.println("3. Hapus Antrian dan Pesan");
            System.out.println("4. Laporan Pesanan");
            // Modifikasi CM 2
            // Menambahkan case 5: menampilkan pembeli paling depan tanpa menghapus antrean
            System.out.println("5. Lihat Pembeli Berikutnya");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            // Digunakan membaca angka pilihan menu
            pilih = sc.nextInt();
            sc.nextLine();

            // Switch case untuk menjalankan menu
            switch (pilih) {
                // Menambah antrian
                case 1:
                    System.out.print("Nama Pembeli : ");
                    // Menyimpan input ke variabel
                    String nama = sc.nextLine();
                    System.out.print("No HP        : ");
                    String hp = sc.nextLine();
                    // Membuat object pembeli
                    Pembeli10 pembeli = new Pembeli10(nama, hp);

                    // Object pembeli dimasukkan ke linked list antrian
                    antrian.tambahAntrian(pembeli);
                    break;

                case 2:
                    // Memanggil method untuk menampilkan seluruh data antrian
                    antrian.tampilAntrian();
                    break;

                case 3:
                    // Menghapus antrian depan
                    // Data pembeli disimpan ke variabel dilayani
                    NodePembeli10 dilayani = antrian.hapusAntrian();
                    // Mengecek apakah ada pembeli yang berhasil dihapus
                    // Kalau antrean kosong method mengembalikan null dan input pesanan tidak dijalankan
                    if (dilayani != null) {
                        System.out.print("Kode Pesanan : ");
                        int kode = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Nama Pesanan : ");
                        String namaPesanan = sc.nextLine();
                        System.out.print("Harga        : ");
                        int harga = sc.nextInt();

                        // Membuat object pesanan baru
                        Pesanan10 dataPesanan = new Pesanan10(kode, namaPesanan, harga);

                        // Menambahkan pesanan ke linked list pesanan
                        pesanan.tambahPesanan(dataPesanan, dilayani.data.namaPembeli);

                        // Menampilkan informasi
                        System.out.println(dilayani.data.namaPembeli + " telah memesan " + namaPesanan);
                    }
                    break;

                case 4:
                    // Menampilkan semua data pesanan 
                    pesanan.tampilPesanan();
                    break;

                case 5:
                    // Manmbahkan case 5 untuk menampilkan pembeli paling depan tanpa menghapus antrean
                    antrian.peekAntrian();
                    break;    

                case 0:
                    System.out.println("Program selesai");
                    break;

                default:
                    System.out.println("Menu tidak tersedia");
            }
        // Program akan terus mengulang menu selama user belum memilih 0 
        } while (pilih != 0);
    }
}