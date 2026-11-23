public class Tugas {
    public static void main(String[] args) {
        // Minimal 5 objek campuran dari Lingkaran, Persegi, dan PersegiPanjang
        BangunDatar[] daftarBangun = {
                new Lingkaran(7),
                new persegi(6),
                new persegiPanjang(10, 5),
                new Lingkaran(10),
                new persegiPanjang(8, 4)
        };

        double totalLuas = 0;
        BangunDatar bangunTerbesar = daftarBangun[0];

        for (BangunDatar bd : daftarBangun) {
            bd.tampilkanInfo();

            double luasSaatIni = bd.hitungluas();
            totalLuas += luasSaatIni;

            if (luasSaatIni > bangunTerbesar.hitungluas()) {
                bangunTerbesar = bd;
            }
        }

        System.out.println("Total Luas Seluruh Bangun : " + totalLuas);
        System.out.println("Bangun Luas Terbesar      : " + bangunTerbesar.namaBangun + " (" + bangunTerbesar.hitungluas() + ")");
    }
}