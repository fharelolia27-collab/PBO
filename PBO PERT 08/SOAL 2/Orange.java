
package P8.Soal_2_Fruits;

public class Orange extends Citrus {

    String jenis;

    public Orange(String nama, String warna, String rasa, String jenis) {
        super(nama, warna, rasa);
        this.jenis = jenis;
    }

    public void tampilkanOrange() {
        tampilkanRasa();
        System.out.println("Jenis: " + jenis);
    }
}
