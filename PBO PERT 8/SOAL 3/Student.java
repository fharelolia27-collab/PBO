package P8.Soal_3_Person;

public class Student extends Person {
    protected String nim;
    protected String jurusan;

    public Student(String nama, int umur, String nim, String jurusan) {
        super(nama, umur);
        this.nim = nim;
        this.jurusan = jurusan;
    }

    public void tampilkanStudent() {
        tampilkanPerson();
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
    }
}