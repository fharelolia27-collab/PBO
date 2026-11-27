// FILE 7: Pelatih.java
// Pelatih extends Orang implements Tampilkan
// TIPE INHERITANCE:
//  -> SINGLE INHERITANCE     : Pelatih extends Orang
//  -> MULTIPLE INHERITANCE   : 1 class (Orang) + 1 interface (Tampilkan)
//  -> HIERARCHICAL           : Orang punya anak Anggota & Pelatih

public class Pelatih extends Orang implements Tampilkan {
    private String spesialisasi;

    public Pelatih(String nama, int umur, String spesialisasi) {
        super(nama, umur);
        this.spesialisasi = spesialisasi;
    }

    public String getSpesialisasi() { return spesialisasi; }
    public void setSpesialisasi(String spesialisasi) { this.spesialisasi = spesialisasi; }

    @Override
    public String getPeran() {
        return "Pelatih";
    }

    @Override
    public void tampilkanData() {
        System.out.println("Peran        : " + getPeran());
        System.out.println("Nama         : " + getNama());
        System.out.println("Umur         : " + getUmur() + " tahun");
        System.out.println("Spesialisasi : " + getSpesialisasi());
    }
}
