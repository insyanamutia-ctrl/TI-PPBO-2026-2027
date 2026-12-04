public class Terakhir {
    public static void main (String[] args){
        MemberGym m1 = new MemberGym("Rais",100000);
        System.out.println(m1.getNamaAnggota()+ ":" + m1.hitungBiaya(2));
        m1.setBiayaBulanan(-2);
        m1.setBiayaBulanan(1);
        System.out.println(m1.getNamaAnggota() + ":" + m1.hitungBiaya(1));
        System.out.println();

        double totalPemasukan =0;

        MemberGym [] orang = new MemberGym[4];
        orang [0] = new MemberGym("afgan", 20000);
        orang [1] =new MemberPersonalTrainer("Mumut",30000,5000);
        orang [2] = new MemberTahunan("Limt",1000000,20);
        orang [3] = new MemberTahunan("Rurut",500000,10);

        System.out.println("--- Daftar Harga Member ---");
        for (MemberGym m : orang){
            System.out.println(m.getNamaAnggota()+ ":" + m.hitungBiaya(12));

            totalPemasukan+= m.hitungBiaya(12);
        }
        System.out.println("Total Seluruh Pemasukan: " + totalPemasukan);
    }
}

class MemberGym{
    private String namaAnggota;
    private double biayaBulanan;

    public MemberGym (String namaAnggota, double biayaBulanan){
        this.namaAnggota=namaAnggota;
        this.biayaBulanan=biayaBulanan;
    }

    public String getNamaAnggota() {
        return namaAnggota;
    }

    public double getBiayaBulanan() {
        return biayaBulanan;
    }

    public void setBiayaBulanan(double biayaBulanan) {
        if (biayaBulanan >= 0){
            this.biayaBulanan = biayaBulanan;
        }else{
            System.out.println("Biaya bulanan tidak boleh negatif");
        }
    }

    public double hitungBiaya (int bulan){
        return biayaBulanan * bulan;
    }
}

class MemberPersonalTrainer extends MemberGym {
    private double biayaSesiTambahan;

    public MemberPersonalTrainer(String namaAnggota, double biayaBulanan, double biayaSesiTambahan) {
        super(namaAnggota, biayaBulanan);
        this.biayaSesiTambahan=biayaSesiTambahan;
    }

    @Override
    public double hitungBiaya(int bulan) {
        return super.hitungBiaya(bulan) + biayaSesiTambahan;
    }
}

class MemberTahunan extends MemberGym {
    private int persenPotongan;

    public MemberTahunan(String namaAnggota, double biayaBulanan, int persenPotongan) {
        super(namaAnggota, biayaBulanan);
        this.persenPotongan=persenPotongan;
    }

    @Override
    public double hitungBiaya(int bulan) {
        return super.hitungBiaya(bulan) - (super.hitungBiaya(bulan) * persenPotongan/100.0);

    }
}