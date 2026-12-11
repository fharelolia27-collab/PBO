
package P8.Soal_1_Employee;

public class Designer extends Employee {

    String keahlian;

    public Designer(String nama, double gaji, String keahlian) {
        super(nama, gaji);
        this.keahlian = keahlian;
    }

    public void tampilkanDesigner() {
        tampilkanData();
        System.out.println("Keahlian: " + keahlian);
    }
}
