public class BangunDatarDemo {
    public static void main(String[] args){

        BangunDatar[] daftarBangun= {
                new Lingkaran(7),
                new persegi (7),
                new Lingkaran(8)
        };
        double totalLuas =0;

        for (BangunDatar bangun : daftarBangun){
            double luas = bangun.hitungluas();

            System.out.println("Luas:" + luas);

            totalLuas += luas;
        }
        System.out.println("Total luas:" + totalLuas);
    }
}
