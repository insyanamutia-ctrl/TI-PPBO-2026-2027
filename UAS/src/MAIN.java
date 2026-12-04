public class MAIN {
    public static void main(String[] args){
        Karyawan [] anggota = new Karyawan[3];
        anggota [0] = new Karyawan("Andi",2000000);
        anggota [1] = new Manajer("Budi", 3000000, 500000);
        anggota [2] = new Programmer("Citra",2500000,20);

        System.out.println("--- Daftar Gaji ---");
        for (Karyawan k : anggota){
            System.out.println(k.getNama()+ ":" + k.hitungGaji());
        }
    }
}
class Karyawan {
    private String nama;
    private double gajiPokok;

    public Karyawan (String nama,double gajiPokok){
        this.nama=nama;
        this.gajiPokok=gajiPokok;
    }

    public String getNama() {
        return nama;
    }

    public double getGajiPokok() {
        return gajiPokok;
    }
   public double hitungGaji(){
        return gajiPokok;
   }
}
class Manajer extends Karyawan{
    private double tunjangan;

    public Manajer(String nama, double gajiPokok, double tambahanTunjangan) {
        super(nama, gajiPokok);
        this.tunjangan=tambahanTunjangan;
    }

    @Override
    public double hitungGaji() {
        return super.hitungGaji() + tunjangan;
    }
}

class Programmer extends Karyawan{
    private int persenBonus;

    public Programmer(String nama, double gajiPokok,int persenBonus) {
        super(nama, gajiPokok);
        this.persenBonus=persenBonus;
    }

    @Override
    public double hitungGaji() {
        return super.hitungGaji() + (super.hitungGaji() * persenBonus/100.0);
    }
}