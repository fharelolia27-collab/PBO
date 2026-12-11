package P8.Soal_3_Person;

public class Teacher extends Person {
    protected String mataPelajaran;

    public Teacher(String nama, int umur, String mataPelajaran) {
        super(nama, umur);
        this.mataPelajaran = mataPelajaran;
    }

    public void tampilkanTeacher() {
        tampilkanPerson();
        System.out.println("Mata Pelajaran: " + mataPelajaran);
    }
}