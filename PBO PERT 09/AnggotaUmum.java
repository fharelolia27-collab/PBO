// FILE 5: AnggotaUmum.java
// AnggotaUmum extends Anggota
// TIPE INHERITANCE:
//  -> MULTILEVEL    : Orang -> Anggota -> AnggotaUmum
//  -> HIERARCHICAL  : Anggota punya anak AnggotaUmum & AnggotaMahasiswa

public class AnggotaUmum extends Anggota {
    public AnggotaUmum(String nama, int umur, String paket, int durasi) {
        super(nama, umur, paket, durasi);
    }

    @Override
    public String getPeran() {
        return "Anggota Umum";
    }
}
