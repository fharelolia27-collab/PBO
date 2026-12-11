// FILE 4: Anggota.java
// Anggota extends Orang implements Tampilkan, Diskonable
// TIPE INHERITANCE:
//  -> SINGLE INHERITANCE     : Anggota extends Orang
//  -> MULTIPLE INHERITANCE   : 1 class (Orang) + 2 interface (Tampilkan, Diskonable)
//  -> HIERARCHICAL           : Orang punya anak Anggota & Pelatih

public abstract class Anggota extends Orang implements Tampilkan, Diskonable {
    private String paket;
    private int durasi;
    private int diskon;
    private long bayar;

    public Anggota() {
        super();
        this.paket = "-";
        this.durasi = 0;
        this.diskon = 0;
        this.bayar = 0;
    }

    public Anggota(String nama, int umur, String paket, int durasi) {
        super(nama, umur);
        this.paket = paket;
        this.durasi = durasi;
        this.diskon = 0;
        this.bayar = 0;
    }

    public String getPaket() { return paket; }
    public int getDurasi() { return durasi; }
    public int getDiskon() { return diskon; }
    public long getBayar() { return bayar; }

    public void setPaket(String paket) { this.paket = paket; }
    public void setDurasi(int durasi) { this.durasi = durasi; }
    public void setDiskon(int diskon) { this.diskon = diskon; }
    public void setBayar(long bayar) { this.bayar = bayar; }

    // implementasi interface Diskonable (diskon dasar berdasarkan lama langganan)
    @Override
    public int hitungDiskon(int bulan) {
        if (bulan >= 12) {
            return 20;
        } else if (bulan >= 6) {
            return 10;
        } else if (bulan >= 3) {
            return 5;
        }
        return 0;
    }

    // hitung total bayar memakai method hitungDiskon (polymorphism)
    public void hitungBayar(long hargaPerBulan) {
        this.diskon = hitungDiskon(durasi);
        long total = hargaPerBulan * durasi;
        this.bayar = total - (total * diskon / 100);
    }

    // implementasi interface Tampilkan
    @Override
    public void tampilkanData() {
        System.out.println("Peran  : " + getPeran());
        System.out.println("Nama   : " + getNama());
        System.out.println("Umur   : " + getUmur() + " tahun");
        System.out.println("Paket  : " + getPaket() + " (" + getDurasi() + " bulan)");
        System.out.println("Diskon : " + getDiskon() + "%");
        System.out.println("Bayar  : Rp" + getBayar());
    }
}
