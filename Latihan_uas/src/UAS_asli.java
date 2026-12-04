public class UAS_asli {
    public static void main (String[] args){
        Anggota A1 = new Anggota("mutia" ,50000);
        System.out.println(A1.getNama() + ":" + A1.getBiayaBulanan());
        A1.setBiayaBulanan(-60000);
        A1.setBiayaBulanan(30000);
        System.out.println(A1.getNama() + ":" + A1.getBiayaBulanan());

        double Total_keseluruhan = 0;

        Anggota [] Anggota = new Anggota[4];
        Anggota [0] = new Anggota("Farhana", 30000);
        Anggota [1] = new AnggotaPersonalTrainer("junit", 40000, 3000);
        Anggota [2] = new AnggotaVIP("Iyana",100000,20);
        Anggota [3] = new AnggotaPersonalTrainer("Molid", 50000, 10000);

        System.out.println("--- Daftar Biaya Perbulan Menurut Anggota ---");
        for (Anggota A : Anggota) {
            System.out.println(A.getNama() + ":" + A.hitungBiaya());

            Total_keseluruhan += A.hitungBiaya();
        }
        System.out.println("Total Keseluruhan Biaya perbulan adalah: " + Total_keseluruhan);
    }
}

class Anggota{
    private String nama;
    private double biayaBulanan;

    public Anggota (String nama, double biayaBulanan){
        this.nama=nama;
        this.biayaBulanan=biayaBulanan;
    }

    public String getNama() {
        return nama;
    }

    public double getBiayaBulanan() {
        return biayaBulanan;
    }
    public double hitungBiaya(){
        return biayaBulanan;
    }

    public void setBiayaBulanan(double biayaBulanan) {
        if (biayaBulanan >=0){
            this.biayaBulanan = biayaBulanan;
        }else {
            System.out.println("Biaya bulanan tidak boleh negatif");
        }
    }
}
class AnggotaPersonalTrainer extends Anggota{
    private double biayaSesiPT;

    public AnggotaPersonalTrainer(String nama, double biayaBulanan, double biayaSesiPT) {
        super(nama, biayaBulanan);
        this.biayaSesiPT=biayaSesiPT;
    }

    @Override
    public double hitungBiaya() {
        return super.hitungBiaya() + biayaSesiPT;
    }
}

class AnggotaVIP extends Anggota {
    private int diskonPersen;
    public AnggotaVIP(String nama, double biayaBulanan, int diskonPersen) {
        super(nama, biayaBulanan);
        this.diskonPersen=diskonPersen;
    }

    @Override
    public double hitungBiaya() {
        double biayaBulanan= super.hitungBiaya();
        return biayaBulanan - (biayaBulanan * diskonPersen/100.0);
    }
}