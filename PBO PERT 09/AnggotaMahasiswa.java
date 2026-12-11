// FILE 6: AnggotaMahasiswa.java
// AnggotaMahasiswa extends Anggota
// TIPE INHERITANCE:
//  -> MULTILEVEL    : Orang -> Anggota -> AnggotaMahasiswa
//  -> HIERARCHICAL  : Anggota punya anak AnggotaUmum & AnggotaMahasiswa

public class AnggotaMahasiswa extends Anggota {
    public AnggotaMahasiswa(String nama, int umur, String paket, int durasi) {
        super(nama, umur, paket, durasi);
    }

    // override: diskon dasar + bonus 10% untuk mahasiswa
    @Override
    public int hitungDiskon(int bulan) {
        return super.hitungDiskon(bulan) + 10;
    }

    @Override
    public String getPeran() {
        return "Anggota Mahasiswa";
    }
}
