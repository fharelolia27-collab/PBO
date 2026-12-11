package P8.Soal_3_Person;

public class Main {
    public static void main(String[] args) {

        Student s = new Student("Andi", 20, "2026001", "Informatika");
        Teacher t = new Teacher("Bu Rina", 35, "Pemrograman Java");
        UniversityStudent u = new UniversityStudent("Budi", 21, "2026002", "Sistem Informasi", 3);

        System.out.println("=== DATA STUDENT ===");
        s.tampilkanStudent();

        System.out.println("\n=== DATA TEACHER ===");
        t.tampilkanTeacher();

        System.out.println("\n=== DATA UNIVERSITY STUDENT ===");
        u.tampilkanUniversityStudent();
    }
}