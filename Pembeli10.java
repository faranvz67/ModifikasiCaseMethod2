// Class Pembeli10 digunakan untuk menyimpan data pembeli
public class Pembeli10 {
    // Deklarasi variable
    String namaPembeli;
    String noHp;

    // Konstruktor untuk mengisi data pembeli
    Pembeli10(String namaPembeli, String noHp) {
        // Keyword this digunakan untuk membedakan atribut milik class dengan parameter yang dikirim
        this.namaPembeli = namaPembeli;
        this.noHp = noHp;
    }
}