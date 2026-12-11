package P8.Soal_3_Person;

public class UniversityStudent extends Student {
    private int semester;

    public UniversityStudent(String nama, int umur, String nim, String jurusan, int semester) {
        super(nama, umur, nim, jurusan);
        this.semester = semester;
    }

    public void tampilkanUniversityStudent() {
        tampilkanStudent();
        System.out.println("Semester: " + semester);
    }
}