
package P8.Soal_1_Employee;

public class Main {
    public static void main(String[] args) {

        Manager m = new Manager("Andi", 8000000, "IT");
        Programmer p = new Programmer("Budi", 6000000, "Java");
        Designer d = new Designer("Citra", 5000000, "UI/UX");

        System.out.println("=== DATA MANAGER ===");
        m.tampilkanManager();

        System.out.println("\n=== DATA PROGRAMMER ===");
        p.tampilkanProgrammer();

        System.out.println("\n=== DATA DESIGNER ===");
        d.tampilkanDesigner();
    }
}
