package P8.Soal_3_Person;

public class Person {
    protected String nama;
    protected int umur;

    public Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public void tampilkanPerson() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }
}