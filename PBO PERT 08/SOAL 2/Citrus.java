
package P8.Soal_2_Fruits;

public class Citrus extends Fruits {

    String rasa;

    public Citrus(String nama, String warna, String rasa) {
        super(nama, warna);
        this.rasa = rasa;
    }

    public void tampilkanRasa() {
        tampilkanBuah();
        System.out.println("Rasa: " + rasa);
    }
}
