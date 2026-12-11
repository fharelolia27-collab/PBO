// FILE 3: Orang.java
// SUPERCLASS (kelas induk paling atas)
// Menjadi induk dari Anggota dan Pelatih

public abstract class Orang {
    private String nama;
    private int umur;

    public Orang() {
        this.nama = "-";
        this.umur = 0;
    }

    public Orang(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public String getNama() { return nama; }
    public int getUmur() { return umur; }
    public void setNama(String nama) { this.nama = nama; }
    public void setUmur(int umur) { this.umur = umur; }

    // method abstract, wajib di-override oleh subclass
    public abstract String getPeran();
}
