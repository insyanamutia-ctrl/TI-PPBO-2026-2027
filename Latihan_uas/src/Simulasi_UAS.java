public class Simulasi_UAS {
    public static void main (String[] args){
        LayananCloud L1=new LayananCloud("PLN",50000);
        System.out.println(L1.getNamaLayanan()+ ":" + L1.getBiayaBulanan());
        L1.setBiayaBulanan(-50000);
        L1.setBiayaBulanan(100000);
        System.out.println(L1.getNamaLayanan()+ ":" + L1.getBiayaBulanan());

        double totaltagihan=0;

        LayananCloud [] paket = new LayananCloud[4];
        paket [0] = new LayananCloud("PLN", 150000);
        paket [1] = new ComputeVM("Servis",100000,20000);
        paket [2] = new DatabaseManaged("Backup Data",200000,20);
        paket [3] = new DatabaseManaged("Backup Data", 300000,10);

        System.out.println("---Daftar Tagihan Cloud ---");
        for (LayananCloud item : paket){
            System.out.println(item.getNamaLayanan() + ":" + item.hitungTagihan());
            totaltagihan += item.hitungTagihan();
        }
        System.out.println("Total Tagihan : " + totaltagihan);
    }
}
class LayananCloud{
    private String namaLayanan;
    private double biayaBulanan;

    public LayananCloud (String namaLayanan, double biayaBulanan){
        this.namaLayanan=namaLayanan;
        this.biayaBulanan=biayaBulanan;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public double getBiayaBulanan() {
        return biayaBulanan;
    }
    public double hitungTagihan(){
        return  biayaBulanan;
    }

    public void setBiayaBulanan(double biayaBulanan) {
        if (biayaBulanan >=0){
            this.biayaBulanan = biayaBulanan;
        }else{
            System.out.println("Biaya bulanana tidak boleh negatif");
        }
    }
}
class ComputeVM extends LayananCloud {
    private double biayaStorageTambahan;
    public ComputeVM(String namaLayanan, double biayaBulanan, double biayaStorageTambahan) {
        super(namaLayanan, biayaBulanan);
        this.biayaStorageTambahan=biayaStorageTambahan;
    }

    @Override
    public double hitungTagihan() {
        return super.hitungTagihan() + biayaStorageTambahan;
    }
}

class DatabaseManaged extends LayananCloud {
    private int persenBackup;
    public DatabaseManaged(String namaLayanan, double biayaBulanan, int persenBackup) {
        super(namaLayanan, biayaBulanan);
        this.persenBackup=persenBackup;
    }

    @Override
    public double hitungTagihan() {
        double dasar = super.hitungTagihan();
        return dasar + (dasar * persenBackup/100.0);
    }
}