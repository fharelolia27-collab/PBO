import java.util.Scanner;

// ===================== ENUM PAKET =====================
enum Paket {
    BASIC(1, "Basic", 150000),
    PREMIUM(2, "Premium", 250000),
    VIP(3, "VIP", 400000);

    private final int kode;
    private final String label;
    private final long harga;

    private Paket(int kode, String label, long harga) {
        this.kode = kode;
        this.label = label;
        this.harga = harga;
    }

    // perilaku: paket sendiri yang menghitung total harga
    long hitungTotal(int bulan) {
        return harga * bulan;
    }

    @Override
    public String toString() {
        return label;
    }

    // mengembalikan null jika kode tidak valid
    static Paket dariKode(int kode) {
        for (Paket p : values()) {
            if (p.kode == kode) {
                return p;
            }
        }
        return null;
    }
}

// ===================== CLASS ANGGOTA =====================
// Tanpa getter/setter: semua atribut private dan hanya diisi lewat constructor.
// Dari luar, objek hanya bisa diminta MELAKUKAN sesuatu (tampilkanData, gantiNama).
class Anggota {
    private static final int UMUR_MINIMAL = 15;

    private String nama;
    private final int umur;
    private final Paket paket;
    private final int durasi;
    private final boolean mahasiswa;
    private final int diskon;
    private final long bayar;

    // constructor memvalidasi semua data, diskon & bayar dihitung di sini
    public Anggota(String nama, int umur, Paket paket, int durasi, boolean mahasiswa) {
        if (umur < UMUR_MINIMAL) {
            throw new IllegalArgumentException("Minimal umur " + UMUR_MINIMAL + " tahun");
        }
        if (paket == null) {
            throw new IllegalArgumentException("Kode paket tidak valid");
        }
        if (durasi <= 0) {
            throw new IllegalArgumentException("Durasi minimal 1 bulan");
        }
        validasiNama(nama);

        this.nama = nama.trim();
        this.umur = umur;
        this.paket = paket;
        this.durasi = durasi;
        this.mahasiswa = mahasiswa;
        this.diskon = hitungDiskon();

        long total = paket.hitungTotal(durasi);
        this.bayar = total - (total * diskon / 100);
    }

    private static void validasiNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }
    }

    private int hitungDiskon() {
        int persen = 0;
        if (durasi >= 12) {
            persen = 20;
        } else if (durasi >= 6) {
            persen = 10;
        } else if (durasi >= 3) {
            persen = 5;
        }
        if (mahasiswa) {
            persen += 10;
        }
        return persen;
    }

    // perilaku: mengganti nama (dengan validasi), bukan setter biasa
    public void gantiNama(String namaBaru) {
        validasiNama(namaBaru);
        this.nama = namaBaru.trim();
    }

    // perilaku: objek menampilkan dirinya sendiri
    public void tampilkanData() {
        System.out.println("Nama      : " + nama);
        System.out.println("Umur      : " + umur + " tahun");
        System.out.println("Paket     : " + paket + " (" + durasi + " bulan)");
        System.out.println("Mahasiswa : " + (mahasiswa ? "Ya" : "Tidak"));
        System.out.println("Diskon    : " + diskon + "%");
        System.out.println("Bayar     : Rp" + bayar);
    }

    @Override
    public String toString() {
        return nama;
    }
}

// ===================== CLASS BMI =====================
class BMI {
    private final double nilai;
    private final String kategori;

    public BMI(double beratKg, double tinggiCm) {
        if (beratKg <= 0 || tinggiCm <= 0) {
            throw new IllegalArgumentException("Berat dan tinggi harus lebih dari 0");
        }
        double tinggi = tinggiCm / 100;
        this.nilai = beratKg / (tinggi * tinggi);

        if (nilai < 18.5) {
            kategori = "Kurus";
        } else if (nilai < 25) {
            kategori = "Normal";
        } else if (nilai < 30) {
            kategori = "Gemuk";
        } else {
            kategori = "Obesitas";
        }
    }

    @Override
    public String toString() {
        return String.format("BMI = %.1f (%s)", nilai, kategori);
    }
}

// ===================== MAIN (hanya input/output) =====================
public class GYM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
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
                    String nama = sc.next();
                    System.out.print("Umur                  : ");
                    int umur = sc.nextInt();
                    System.out.print("Paket (1=Basic 2=Premium 3=VIP): ");
                    Paket paket = Paket.dariKode(sc.nextInt());
                    System.out.print("Lama langganan (bulan): ");
                    int bulan = sc.nextInt();
                    System.out.print("Apakah mahasiswa (y/n): ");
                    boolean mhs = Character.toLowerCase(sc.next().charAt(0)) == 'y';

                    try {
                        anggota = new Anggota(nama, umur, paket, bulan, mhs);
                        System.out.println("Anggota " + anggota + " berhasil didaftarkan");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Pendaftaran ditolak: " + e.getMessage());
                    }
                    break;
                }
                case 2: {
                    System.out.print("Berat badan (kg)  : ");
                    double berat = sc.nextDouble();
                    System.out.print("Tinggi badan (cm) : ");
                    double tinggi = sc.nextDouble();
                    try {
                        System.out.println(new BMI(berat, tinggi));
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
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
                        try {
                            anggota.gantiNama(sc.next());
                            System.out.println("Nama berhasil diubah menjadi " + anggota);
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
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
