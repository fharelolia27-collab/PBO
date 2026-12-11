import java.util.Scanner;

public class SistemmanajemenGYM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama = "-";
        String paket = "-";
        int durasi = 0;
        int diskon = 0;
        long bayar = 0;
        int pilihan;

        do {
            System.out.println();
            System.out.println("===== FHAREL FITNESS CLUB =====");
            System.out.println("1. Daftar anggota baru");
            System.out.println("2. Cek kategori BMI");
            System.out.println("3. Lihat data keanggotaan");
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
                    nama = calon;
                    paket = jenis;
                    durasi = bulan;
                    diskon = persen;
                    bayar = total - (total * persen / 100);
                    System.out.println("Anggota " + nama + " berhasil didaftarkan");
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
                    System.out.printf("BMI = %.1f (%s)%n", bmi, kategori); // Menampilkan hasil BMI dengan format 1 desimal
                    break;
                }
                case 3:
                    if (nama.equals("-")) {
                        System.out.println("Belum ada anggota terdaftar");
                    } else {
                        System.out.println("Nama   : " + nama);
                        System.out.println("Paket  : " + paket + " (" + durasi + " bulan)");
                        System.out.println("Diskon : " + diskon + "%");
                        System.out.println("Bayar  : Rp" + bayar);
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