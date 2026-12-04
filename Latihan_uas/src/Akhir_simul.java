public class Akhir_simul {
    public static void main (String[] args){

        PelangganListrik p1= new PelangganListrik("PLN-01",150000,100000);
        System.out.println(p1.getIdPelanggan() + ":" + p1.hitungTagihan());
        p1.setKwhTerpakai(-200000);
        p1.setKwhTerpakai(2250000);
        System.out.println(p1.getIdPelanggan() + ":" + p1.hitungTagihan());
        System.out.println();

        double totalTagihan=0;

        PelangganListrik [] tagihan = new PelangganListrik[4];
        tagihan [0] = new PelangganListrik("PLN-11",1200000, 20000);
        tagihan [1] =new PelangganBisnis("PLN-12",450000,40000,90000);
        tagihan [2] = new PelangganSubsidi("PLN-13",80000,45000,20);
        tagihan [3] = new PelangganBisnis("PLN-14", 325000,60000,40000);

        System.out.println("--- Rincian Tagihan Listrik ---");
        for (PelangganListrik p : tagihan){
            System.out.println(p.getIdPelanggan() + ":" + p.hitungTagihan());
            totalTagihan += p.hitungTagihan();
        }
        System.out.println("Total Tagihan Keseluruhan: " + totalTagihan);
    }
}
class PelangganListrik{
    private String idPelanggan;
    private double kwhTerpakai;
    private  double tarifPerKwh;

    public PelangganListrik (String idPelanggan, double kwhTerpakai, double tarifPerKwh){
        this.idPelanggan=idPelanggan;
        this.kwhTerpakai=kwhTerpakai;
        this.tarifPerKwh=tarifPerKwh;
    }

    public String getIdPelanggan() {
        return idPelanggan;
    }

    public double getKwhTerpakai() {
        return kwhTerpakai;
    }

    public double getTarifPerKwh() {
        return tarifPerKwh;
    }

    public void setKwhTerpakai(double kwhTerpakai) {
       if (kwhTerpakai >=0){
           this.kwhTerpakai = kwhTerpakai;
       }else{
           System.out.println("Pemakaian kWh tidak boleh negatif");
       }

    }
    public double hitungTagihan(){
        return kwhTerpakai * tarifPerKwh;
    }
}
class PelangganBisnis extends PelangganListrik{
    private double biayaBeban;

    public PelangganBisnis(String idPelanggan, double kwhTerpakai, double tarifPerKwh, double biayaBeban) {
        super(idPelanggan, kwhTerpakai, tarifPerKwh);
        this.biayaBeban=biayaBeban;
    }

    @Override
    public double hitungTagihan() {
        return super.hitungTagihan() + biayaBeban;
    }

}

class PelangganSubsidi extends PelangganListrik{
    private int persenSubsidi;

    public PelangganSubsidi(String idPelanggan, double kwhTerpakai, double tarifPerKwh, int persenSubsidi) {
        super(idPelanggan, kwhTerpakai, tarifPerKwh);
        this.persenSubsidi=persenSubsidi;
    }

    @Override
    public double hitungTagihan() {
        return super.hitungTagihan() - (super.hitungTagihan()* persenSubsidi/100.0);
    }
}
