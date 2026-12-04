public class Main2 {
    public static void main (String[] args){
       Kendaraan [] antrean = new Kendaraan[4];
       antrean [0] = new Kendaraan("B 1234 BC", 12000);
       antrean [1] = new Mobil("D 5555 XY",25000,10000);
       antrean [2] = new Truk("L 9999 ZZ", 30000,35000);
       antrean [3] = new Mobil("H 7777 MN", 25000, 10000);

       System.out.println("--- Daftar Tarif Parkir---");
       for (Kendaraan k : antrean){
           System.out.println(k.getPlatNomor() + ":" + k.hitungTarif());
       }
    }
}
class Kendaraan{
    private String platNomor;
    private double tarifDasar;

    public Kendaraan (String platNomor, double tarifDasar){
        this.platNomor=platNomor;
        this.tarifDasar=tarifDasar;
    }
    public String getPlatNomor(){
        return platNomor;
    }
    public double getTarifDasar(){
        return tarifDasar;
    }

    public double hitungTarif(){
        return tarifDasar;
    }
    public void setTarifDasar(double tarifDasar) {
        if (tarifDasar >= 0){
            this.tarifDasar = tarifDasar;
        }else{
            System.out.println("Tarif tidak boleh negatif");
        }

    }
}
class Mobil extends Kendaraan {
    private double biayaCuci;
    public Mobil(String platNomor, double tarifDasar, double biayaCuci) {
        super(platNomor, tarifDasar);
        this.biayaCuci=biayaCuci;
    }

    @Override
    public double hitungTarif() {
        return super.hitungTarif() + biayaCuci;
    }
}

class Truk extends  Kendaraan {
    private int persenMuatan;
    public Truk(String platNomor, double tarifDasar, int persenMuatan) {
        super(platNomor, tarifDasar);
        this.persenMuatan=persenMuatan;
    }

    @Override
    public double hitungTarif() {
        double dasar = super.hitungTarif();
        return dasar + dasar * persenMuatan /100.0;
    }
}