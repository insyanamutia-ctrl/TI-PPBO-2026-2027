public class Simulasi_Akhir {
    public static void main (String[] args){
        paket p = new paket("12345",20000);
        p.setOngkirDasar(-2000);



        double TotalOngkir=0;

        paket [] pengiriman = new paket[3];
        pengiriman [0] = new paket("12345", 1000);
        pengiriman [1] = new PaketKilat("45678", 2000, 7500);
        pengiriman [2] = new PaketKargo("PKG-30", 50000, 10);

        System.out.println("--- Daftar Pengiriman ---");
        for (paket P : pengiriman ){
            System.out.println(P.getKodeResi()+ ":" + P.hitungBiayaKirim());
            TotalOngkir += P.hitungBiayaKirim();
        }
        System.out.println("Total Ongkir :" + TotalOngkir);
    }
}
class paket{
    private String kodeResi;
    private double ongkirDasar;

    public paket (String kodeResi, double ongkirDasar){
        this.kodeResi=kodeResi;
        this.ongkirDasar=ongkirDasar;
    }

    public String getKodeResi() {
        return kodeResi;
    }

    public double getOngkirDasar() {
        return ongkirDasar;
    }
    public double hitungBiayaKirim(){
        return ongkirDasar;
    }

    public void setOngkirDasar(double ongkirDasar) {
        if (ongkirDasar >=0){
            this.ongkirDasar = ongkirDasar;
        }else{
            System.out.println("Ongkir dasar tidak boleh negatif");
        }
    }
}

class PaketKilat extends paket{
    private double biayaAsuransi;
    public PaketKilat(String kodeResi, double ongkirDasar, double biayaAsuransi) {
        super(kodeResi, ongkirDasar);
        this.biayaAsuransi=biayaAsuransi;
    }

    @Override
    public double hitungBiayaKirim() {
        return super.hitungBiayaKirim() + biayaAsuransi;
    }
}

class PaketKargo extends paket{
    private int persenHandling;

    public PaketKargo(String kodeResi, double ongkirDasar, int persenHandling) {
        super(kodeResi, ongkirDasar);
        this.persenHandling=persenHandling;
    }

    @Override
    public double hitungBiayaKirim() {
        double dasar = super.hitungBiayaKirim();
        return dasar + (dasar*persenHandling/100.0);
    }
}