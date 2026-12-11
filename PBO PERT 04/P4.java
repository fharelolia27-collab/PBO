import java.util.Scanner;

public class P4 {

    static void tampilMenu() {
        System.out.println();
        System.out.println("===== FHAREL FITNESS CLUB =====");
        System.out.println("1. Daftar anggota baru");
        System.out.println("2. Cek kategori BMI");
        System.out.println("3. Lihat data keanggotaan");
        System.out.println("0. Keluar");
    }

    static int bacaInt(Scanner sc, String pesan) {
        System.out.print(pesan);
        return sc.nextInt();
    }

    static double bacaDouble(Scanner sc, String pesan) {
        System.out.print(pesan);
        return sc.nextDouble();
    }

    static String bacaKata(Scanner sc, String pesan) {
        System.out.print(pesan);
        return sc.next();
    }

    static boolean umurValid(int umur) {
        return umur >= 15;
    }

    static String namaPaket(int kode) {
        switch (kode) {
            case 1: return "Basic";
            case 2: return "Premium";
            case 3: return "VIP";
            default: return "-";
        }
    }

    static long hargaPaket(int kode) {
        switch (kode) {
            case 1: return 150000;
            case 2: return 250000;
            case 3: return 400000;
            default: return 0;
        }
    }

    static int hitungDiskon(int bulan, char mhs) {
        int persen = 0;
        if (bulan >= 12) {
            persen = 20;
        } else if (bulan >= 6) {
            persen = 10;
        } else if (bulan >= 3) {
            persen = 5;
        }
        if (mhs == 'y' || mhs == 'Y') {
            persen = persen + 5;
        }
        return persen;
    }

    static long hitungBayar(long harga, int bulan, int persen) {
        long total = harga * bulan;
        return total - (total * persen / 100);
    }

    static double hitungBMI(double berat, double tinggiCm) {
        double tinggi = tinggiCm / 100;
        return berat / (tinggi * tinggi);
    }

    static String kategoriBMI(double bmi) {
        if (bmi < 18.5) {
            return "Kurus";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Gemuk";
        } else {
            return "Obesitas";
        }
    }

    static void tampilData(String nama, String paket, int durasi, int diskon, long bayar) {
        if (nama.equals("-")) {
            System.out.println("Belum ada anggota terdaftar");
        } else {
            System.out.println("Nama   : " + nama);
            System.out.println("Paket  : " + paket + " (" + durasi + " bulan)");
            System.out.println("Diskon : " + diskon + "%");
            System.out.println("Bayar  : Rp" + bayar);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama = "-";
        String paket = "-";
        int durasi = 0;
        int diskon = 0;
        long bayar = 0;
        int pilihan;

        do {
            tampilMenu();
            pilihan = bacaInt(sc, "Pilih menu: ");

            switch (pilihan) {
                case 1: {
                    String calon = bacaKata(sc, "Nama (satu kata)      : ");
                    int umur = bacaInt(sc, "Umur                  : ");
                    if (!umurValid(umur)) {
                        System.out.println("Pendaftaran ditolak, minimal umur 15 tahun");
                        break;
                    }

                    int kode = bacaInt(sc, "Paket (1=Basic 2=Premium 3=VIP): ");
                    long harga = hargaPaket(kode);
                    if (harga == 0) {
                        System.out.println("Kode paket tidak valid");
                        break;
                    }

                    int bulan = bacaInt(sc, "Lama langganan (bulan): ");
                    char mhs = bacaKata(sc, "Apakah mahasiswa (y/n): ").charAt(0);

                    int persen = hitungDiskon(bulan, mhs);
                    nama = calon;
                    paket = namaPaket(kode);
                    durasi = bulan;
                    diskon = persen;
                    bayar = hitungBayar(harga, bulan, persen);
                    System.out.println("Anggota " + nama + " berhasil didaftarkan");
                    break;
                }
                case 2: {
                    double berat = bacaDouble(sc, "Berat badan (kg)  : ");
                    double tinggi = bacaDouble(sc, "Tinggi badan (cm) : ");
                    double bmi = hitungBMI(berat, tinggi);
                    System.out.printf("BMI = %.1f (%s)%n", bmi, kategoriBMI(bmi));
                    break;
                }
                case 3:
                    tampilData(nama, paket, durasi, diskon, bayar);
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