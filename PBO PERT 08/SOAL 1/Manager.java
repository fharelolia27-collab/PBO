
package P8.Soal_1_Employee;

public class Manager extends Employee {

    String departemen;

    public Manager(String nama, double gaji, String departemen) {
        super(nama, gaji);
        this.departemen = departemen;
    }

    public void tampilkanManager() {
        tampilkanData();
        System.out.println("Departemen: " + departemen);
    }
}
