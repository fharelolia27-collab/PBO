
public class informasibuku {
    String judul;
    String penulis;
    int tahunTerbit;


    informasibuku (String judul, String penulis, int tahunTerbit ) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    void tampilkaninfo() {
        System.out.println("\n=======Informasi Buku=======");
        System.out.println("Judul           :" + judul);
        System.out.println("Penulis          :" + penulis);
        System.out.println("Tahun Terbit    :" + tahunTerbit);

    }
    public static void main(String[] args) {
        informasibuku buku1 = new informasibuku("Dilan 1990", "Pidi Baiq", 2014);
        buku1.tampilkaninfo();

        informasibuku buku2 = new informasibuku("Ancika 1995", "Pidi Baiq", 2021);
        buku2.tampilkaninfo();

    }
        
}