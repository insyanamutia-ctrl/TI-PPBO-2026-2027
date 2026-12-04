public class Akhir_semua {
    public static void main (String[] args){

        Pesanan p1 = new Pesanan("Kopi Pahit", 20000);
        System.out.println(p1.getNamaMenu() + ":" + p1.hitungTotal(5));
        p1.setHargaSatuan(-2000);
        p1.setHargaSatuan(5000);
        System.out.println(p1.getNamaMenu() + ":" + p1.hitungTotal(3));
        System.out.println();
        double totalSeluruh=0;

        Pesanan [] item = new Pesanan[4];
        item [0] = new Pesanan("Teh Hijau", 12000);
        item[1] = new PesananPanas("Steak Bakar",50000,2000);
        item [2] = new PesananMember("Family Pizza", 50000,20);
        item [3] = new PesananPanas("Bakso Ayam", 20000,1000);

        System.out.println("---Harga Keseluruhan Menu ---");
        for (Pesanan p : item){
            System.out.println(p.getNamaMenu() + ":" + p.hitungTotal(5));
            totalSeluruh+= p.hitungTotal(5);
        }
        System.out.println("Total transaksi: " + totalSeluruh);
    }
}


class Pesanan{
    private  String namaMenu;
   private double hargaSatuan;

    public Pesanan (String namaMenu, double hargaSatuan){
        this.namaMenu=namaMenu;
        this.hargaSatuan=hargaSatuan;
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public void setHargaSatuan(double hargaSatuan) {
        if (hargaSatuan >=0){
            this.hargaSatuan = hargaSatuan;
        }else{
            System.out.println("Harga satuan tidak boleh negatif");
        }
    }
    public double hitungTotal (int jumlah){
        return hargaSatuan * jumlah;
    }
}

class PesananPanas extends Pesanan{
    private double biayaCupTahanPanas;

    public PesananPanas(String namaMenu, double hargaSatuan, double biayaCupTahanPanas) {
        super(namaMenu, hargaSatuan);
        this.biayaCupTahanPanas=biayaCupTahanPanas;
    }

    @Override
    public double hitungTotal(int jumlah) {
        return super.hitungTotal(jumlah) + biayaCupTahanPanas;
    }
}

class PesananMember extends  Pesanan {
    private int persenDiskon;

    public PesananMember(String namaMenu, double hargaSatuan, int persenDiskon) {
        super(namaMenu, hargaSatuan);
        this.persenDiskon=persenDiskon;
    }

    @Override
    public double hitungTotal(int jumlah) {
        return super.hitungTotal(jumlah) - (super.hitungTotal(jumlah) * persenDiskon/100.0);
    }
}