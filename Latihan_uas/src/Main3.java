public class Main3 {
    public static void main (String[] args){
      Pegawai [] daftarPegawai = new Pegawai[3];
      daftarPegawai [0] = new Pegawai("Farna", 1000000);
      daftarPegawai [1] = new PegawaiTetap("Harham", 1000000,500000);
      daftarPegawai [2] = new pegawaiKontrak("Junit", 1000000, 20);

      double totalSemuaGaji = 0;

      System.out.println("---Daftar Pegawai ---");
      for (Pegawai p : daftarPegawai){
          double gaji = p.hitungGaji();
          System.out.println(p.getNama()+":" + p.hitungGaji());
          totalSemuaGaji += p.hitungGaji();
      }
      System.out.println("Total Seluruh Gaji : " + totalSemuaGaji);
    }
}
class Pegawai {
    private String nama;
    private double gajiPokok;


    public Pegawai (String nama, double gajiPokok){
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

    public void setGajiPokok (double gajiPokok){
        if (gajiPokok >=0){
            this.gajiPokok=gajiPokok;
        }else {
            System.out.println("Gaji pokok tidak boleh negatif");
        }
    }
}

class PegawaiTetap extends Pegawai {
private double tunjanganMakan;

    public PegawaiTetap(String nama, double gajiPokok, double tunjanganMakan) {
        super(nama, gajiPokok);
        this.tunjanganMakan=tunjanganMakan;
    }

    @Override
    public double hitungGaji() {
        return super.hitungGaji() + tunjanganMakan;
    }
}

class pegawaiKontrak extends Pegawai {
    private int persenBonusKinerja;

    public pegawaiKontrak(String nama, double gajiPokok, int persenBonusKinerja) {
        super(nama, gajiPokok);
        this.persenBonusKinerja=persenBonusKinerja;
    }

    @Override
    public double hitungGaji() {
         double gajiPokok = super.hitungGaji();
         return gajiPokok + (gajiPokok * persenBonusKinerja /100.0);
    }
}