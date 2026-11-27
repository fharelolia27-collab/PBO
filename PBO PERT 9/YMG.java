// FILE 8: YMG.java
// MAIN CLASS (program utama, jalankan file ini)

import java.util.Scanner;

public class YMG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // referensi pakai tipe induk (polymorphism)
        Anggota anggota = null;
        Pelatih pelatih = null;
        int pilihan;

        do {
            System.out.println();
            System.out.println("===== FHAREL FITNESS CLUB =====");
            System.out.println("1. Daftar anggota baru");
            System.out.println("2. Cek kategori BMI");
            System.out.println("3. Lihat data keanggotaan");
            System.out.println("4. Ubah nama anggota");
            System.out.println("5. Daftar pelatih");
            System.out.println("6. Lihat data pelatih");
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

                    // pilih subclass sesuai status mahasiswa
                    if (mhs == 'y' || mhs == 'Y') {
                        anggota = new AnggotaMahasiswa(calon, umur, jenis, bulan);
                    } else {
                        anggota = new AnggotaUmum(calon, umur, jenis, bulan);
                    }

                    // diskon dihitung lewat method hasil implements (polymorphism)
                    anggota.hitungBayar(harga);

                    System.out.println(anggota.getPeran() + " " + anggota.getNama() + " berhasil didaftarkan");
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
                        anggota.setNama(namaBaru);
                        System.out.println("Nama berhasil diubah menjadi " + anggota.getNama());
                    }
                    break;
                case 5: {
                    System.out.print("Nama pelatih (satu kata)      : ");
                    String namaP = sc.next();
                    System.out.print("Umur                          : ");
                    int umurP = sc.nextInt();
                    System.out.print("Spesialisasi (satu kata)      : ");
                    String spes = sc.next();
                    pelatih = new Pelatih(namaP, umurP, spes);
                    System.out.println("Pelatih " + pelatih.getNama() + " berhasil didaftarkan");
                    break;
                }
                case 6:
                    if (pelatih == null) {
                        System.out.println("Belum ada pelatih terdaftar");
                    } else {
                        // referensi bertipe interface Tampilkan (Pelatih & Anggota sama-sama implement)
                        Tampilkan t = pelatih;
                        t.tampilkanData();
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
