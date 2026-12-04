public class Bangun {
    public static void main(String[] args){
        BangunDatar b1 = new BangunDatar("Persegi",4);
        System.out.println(b1.getNama()+":" + b1.hitungLuas());
        b1.setSisiUtama(-7);
        b1.setSisiUtama(6);
        System.out.println(b1.getNama()+":" + b1.hitungLuas());
        System.out.println();

        double totalLuas=0;
        BangunDatar [] daftar = new BangunDatar[4];
        daftar [0] =new BangunDatar("Persegi", 5);
        daftar [1] = new PersegiPanjang("Persegi panjang",5,7);
        daftar [2] =new Segitiga("Siku-siku",6,3);
        daftar [3] = new LingkaranKhusus("Roda",7);

        System.out.println("--- Daftar Bangun Datar ---");
        for (BangunDatar b : daftar){
            System.out.println(b.getNama() + ":" + b.hitungLuas());
            totalLuas += b.hitungLuas();
        }
        System.out.println("Total luas keseluruhan bangun datar adalah: " + totalLuas);
         double rataRata = totalLuas / daftar.length;
         System.out.println("Rata-rata bangun datar adalah: " + rataRata);
    }
}
class BangunDatar{
    private String nama;
    private double sisiUtama;

    public BangunDatar (String nama, double sisiUtama){
        this.nama=nama;
        this.sisiUtama=sisiUtama;
    }

    public String getNama() {
        return nama;
    }

    public double getSisiUtama() {
        return sisiUtama;
    }

    public void setSisiUtama(double sisiUtama) {
        if (sisiUtama >0){
            this.sisiUtama = sisiUtama;
        }else{
            System.out.println("Sisi utama harus lebih dari 0");
        }
    }
    public double hitungLuas (){
        return (sisiUtama) * (sisiUtama);
    }
}

class PersegiPanjang extends BangunDatar {
    private double lebar;

    public PersegiPanjang(String nama, double sisiUtama, double lebar) {
        super(nama, sisiUtama);
        this.lebar=lebar;
    }

    @Override
    public double hitungLuas() {
        return (getSisiUtama() * lebar);
    }
}

class Segitiga extends BangunDatar {
    private double tinggi;

    public Segitiga(String nama, double sisiUtama, double tinggi) {
        super(nama, sisiUtama);
        this.tinggi=tinggi;
    }

    @Override
    public double hitungLuas() {
        return (0.5 * getSisiUtama() * tinggi);
    }
}
class LingkaranKhusus extends  BangunDatar {

    public LingkaranKhusus(String nama, double sisiUtama) {
        super(nama, sisiUtama);
    }

    @Override
    public double hitungLuas() {
        return (3.14 * getSisiUtama() * getSisiUtama());
    }
}