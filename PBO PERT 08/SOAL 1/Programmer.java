
package P8.Soal_1_Employee;

public class Programmer extends Employee {

    String bahasa;

    public Programmer(String nama, double gaji, String bahasa) {
        super(nama, gaji);
        this.bahasa = bahasa;
    }

    public void tampilkanProgrammer() {
        tampilkanData();
        System.out.println("Bahasa Pemrograman: " + bahasa);
    }
}
