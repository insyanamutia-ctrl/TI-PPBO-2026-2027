import java.util.Scanner;

public class PembayaranDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nominal belanja : ");
        double jumlah = input.nextDouble();

        MetodePembayaran[] daftar = {
                new Tunai("Tunai"),
                new KartuKredit("Kartu Kredit BCA"),
                new EWallet("GoPay"),
                new EWallet("OVO")
        };
        int lebar = 18;
        MetodePembayaran metodeTerkecil = null;
        double totalBersihTerkecil = 0;

        for (MetodePembayaran m : daftar) {
            System.out.println();
            m.prosesPembayaran(jumlah);

            double admin = m.hitungBiayaAdmin(jumlah);
            double cashback = 0;

            if (m instanceof BisaCashback) {
                cashback = ((BisaCashback) m).hitungCashback(jumlah);
                System.out.printf("%-" + lebar + "s : %.0f%n", "Cashback", cashback);
            }

            double totalBersih = jumlah + admin - cashback;
            System.out.printf("%-" + lebar + "s : %.0f%n", "Total Bersih", totalBersih);

            if (metodeTerkecil == null || totalBersih < totalBersihTerkecil) {
                totalBersihTerkecil = totalBersih;
                metodeTerkecil = m;
            }
        }

        System.out.println("\n----------------------------------------");
        System.out.printf("Metode paling hemat : %s (Total Bersih: %.0f)%n",
                metodeTerkecil.namaMetode, totalBersihTerkecil);

        input.close();
    }
}