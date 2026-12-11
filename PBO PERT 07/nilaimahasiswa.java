class nilaimahasiswa {
    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    nilaimahasiswa(String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.nim = nim;
        this.nama = nama;

        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }

    String getNim() {
        return nim;
    }

    String getNama() {
        return nama;
    }

    double getNilaiTugas() {
        return nilaiTugas;
    }

    double getNilaiUTS() {
        return nilaiUTS;
    }

    double getNilaiUAS() {
        return nilaiUAS;
    }

    void setNilaiTugas(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            nilaiTugas = nilai;
        } else {
            System.out.println("Nilai tugas tidak valid");
        }
    }

    void setNilaiUTS(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            nilaiUTS = nilai;
        } else {
            System.out.println("Nilai UTS tidak valid");
        }
    }

    void setNilaiUAS(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            nilaiUAS = nilai;
        } else {
            System.out.println("Nilai UAS tidak valid");
        }
    }

    double hitungNilaiAkhir() {
        double hasil = (nilaiTugas * 30 / 100) + (nilaiUTS * 30 / 100) + (nilaiUAS * 40 / 100);
        return hasil;
    }

    String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    void tampilkanData() {
        System.out.println("=======Data Mahasiswa=======");
        System.out.println("NIM         : " + nim);
        System.out.println("Nama        : " + nama);
        System.out.println("Nilai Tugas : " + nilaiTugas);
        System.out.println("Nilai UTS   : " + nilaiUTS);
        System.out.println("Nilai UAS   : " + nilaiUAS);
        System.out.println("\nNilai Akhir : " + hitungNilaiAkhir());
        System.out.println("Status      : " + tentukanStatus());
    }

    public static void main(String[] args) {
        
    }
}