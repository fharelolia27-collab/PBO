
package P8.Soal_2_Fruits;

public class Fruits {

    String nama;
    String warna;

    public Fruits(String nama, String warna) {
        this.nama = nama;
        this.warna = warna;
    }

    public void tampilkanBuah() {
        System.out.println("Nama Buah: " + nama);
        System.out.println("Warna: " + warna);
    }
}
