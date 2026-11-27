import java.util.Scanner;

// class Anggota ditaruh di file yang sama (tanpa public)
class Anggota {
    // atribut (private supaya hanya bisa diakses lewat getter & setter)
    private String nama;
    private int umur;
    private String paket;
    private int durasi;
    private int diskon;
    private long bayar;

    // constructor kosong (default)
    public Anggota() {
        this.nama = "-";
        this.umur = 0;
        this.paket = "-";
        this.durasi = 0;
        this.diskon = 0;
        this.bayar = 0;
    }

    // constructor berparameter
    public Anggota(String nama, int umur, String paket, int durasi, int diskon, long bayar) {
        this.nama = nama;
        this.umur = umur;
        this.paket = paket;
        this.durasi = durasi;
        this.diskon = diskon;
        this.bayar = bayar;
    }

    // ===== GETTER =====
    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public String getPaket() {
        return paket;
    }

    public int getDurasi() {
        return durasi;
    }

    public int getDiskon() {
        return diskon;
    }

    public long getBayar() {
        return bayar;
    }

    // ===== SETTER =====
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public void setPaket(String paket) {
        this.paket = paket;
    }

    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }

    public void setDiskon(int diskon) {
        this.diskon = diskon;
    }

    public void setBayar(long bayar) {
        this.bayar = bayar;
    }

    // method untuk menampilkan data anggota
    public void tampilkanData() {
        System.out.println("Nama   : " + getNama());
        System.out.println("Umur   : " + getUmur() + " tahun");
        System.out.println("Paket  : " + getPaket() + " (" + getDurasi() + " bulan)");
        System.out.println("Diskon : " + getDiskon() + "%");
        System.out.println("Bayar  : Rp" + getBayar());
    }
}

public class GYM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // objek anggota, awalnya null (belum ada yang daftar)
        Anggota anggota = null;
        int pilihan;

        do {
            System.out.println();
            System.out.println("===== FHAREL FITNESS CLUB =====");
            System.out.println("1. Daftar anggota baru");
            System.out.println("2. Cek kategori BMI");
            System.out.println("3. Lihat data keanggotaan");
            System.out.println("4. Ubah nama anggota");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1: {
                    System.out.print("Nama (satu kata)      : ");
                    String calon = sc.next();
                    System.out.print("Umur                  : ");
                    int umur = sc.nextInt();
                    if (umur < 15) {
                        System.out.println("Pendaftaran ditolak, minimal umur 15 tahun");
                        break;
                    }

                    System.out.print("Paket (1=Basic 2=Premium 3=VIP): ");
                    int kode = sc.nextInt();
                    String jenis;
                    long harga;
                    switch (kode) {
                        case 1: jenis = "Basic";   harga = 150000; break;
                        case 2: jenis = "Premium"; harga = 250000; break;
                        case 3: jenis = "VIP";     harga = 400000; break;
                        default: jenis = "-";      harga = 0;
                    }
                    if (harga == 0) {
                        System.out.println("Kode paket tidak valid");
                        break;
                    }

                    System.out.print("Lama langganan (bulan): ");
                    int bulan = sc.nextInt();
                    System.out.print("Apakah mahasiswa (y/n): ");
                    char mhs = sc.next().charAt(0);

                    // hitung diskon
                    int persen = 0;
                    if (bulan >= 12) {
                        persen = 20;
                    } else if (bulan >= 6) {
                        persen = 10;
                    } else if (bulan >= 3) {
                        persen = 5;
                    }
                    if (mhs == 'y' || mhs == 'Y') {
                        persen = persen + 10;
                    }

                    long total = harga * bulan;
                    long totalBayar = total - (total * persen / 100);

                    // membuat objek baru pakai constructor berparameter
                    anggota = new Anggota(calon, umur, jenis, bulan, persen, totalBayar);

                    // pakai getter untuk ambil nama
                    System.out.println("Anggota " + anggota.getNama() + " berhasil didaftarkan");
                    break;
                }
                case 2: {
                    System.out.print("Berat badan (kg)  : ");
                    double berat = sc.nextDouble();
                    System.out.print("Tinggi badan (cm) : ");
                    double tinggi = sc.nextDouble() / 100;
                    double bmi = berat / (tinggi * tinggi);
                    String kategori;
                    if (bmi < 18.5) {
                        kategori = "Kurus";
                    } else if (bmi < 25) {
                        kategori = "Normal";
                    } else if (bmi < 30) {
                        kategori = "Gemuk";
                    } else {
                        kategori = "Obesitas";
                    }
                    System.out.printf("BMI = %.1f (%s)%n", bmi, kategori);
                    break;
                }
                case 3:
                    if (anggota == null) {
                        System.out.println("Belum ada anggota terdaftar");
                    } else {
                        anggota.tampilkanData();
                    }
                    break;
                case 4:
                    if (anggota == null) {
                        System.out.println("Belum ada anggota terdaftar");
                    } else {
                        System.out.print("Nama baru (satu kata): ");
                        String namaBaru = sc.next();
                        // pakai setter untuk mengubah nama
                        anggota.setNama(namaBaru);
                        System.out.println("Nama berhasil diubah menjadi " + anggota.getNama());
                    }
                    break;
                case 0:
                    System.out.println("Terima kasih, sampai jumpa!");
                    break;
                default:
                    System.out.println("Menu tidak tersedia");
            }
        } while (pilihan != 0);
    }
}