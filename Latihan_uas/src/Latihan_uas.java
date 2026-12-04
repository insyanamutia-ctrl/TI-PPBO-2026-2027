public class Latihan_uas {
    public static void main (String[] args){
         Tiket t1 = new Tiket("doraemon", 100000);
         System.out.println(t1.getJudulFilm() + ":" + t1.hitungHarga());
         t1.setHargaDasar(-20000);
         t1.setHargaDasar(2000);
         System.out.println(t1.getJudulFilm() + ":" + t1.hitungHarga());
         System.out.println();
         double totalHarga = 0;

         Tiket [] Pesanan = new Tiket[4];
         Pesanan [0] = new Tiket("Berbie", 20000);
         Pesanan [1] = new TiketVIP("Super Hero", 30000, 20000);
         Pesanan [2] = new TiketPelajar("Basis Data", 40000,20);
         Pesanan [3] = new TiketVIP("Labubu", 40000, 10000);
         System.out.println("--- Harga Pertiket ---");
         for (Tiket T : Pesanan ){
             System.out.println(T.getJudulFilm() + ":" + T.hitungHarga());
              totalHarga += T.hitungHarga();
         }
         System.out.println("Total Harga keseluruhan: " + totalHarga);
    }
}
class Tiket{
    private String judulFilm;
    private  double hargaDasar;

    public Tiket (String judulFilm, double hargaDasar){
        this.judulFilm=judulFilm;
        this.hargaDasar=hargaDasar;
    }

    public String getJudulFilm() {
        return judulFilm;
    }

    public double getHargaDasar() {
        return hargaDasar;
    }

    public void setHargaDasar(double hargaDasar) {
        if (hargaDasar >= 0){
            this.hargaDasar = hargaDasar;
        }else{
            System.out.println("Harga tiket tidak boleh negatif");
        }
    }
        public double hitungHarga(){
        return hargaDasar;
    }
    }
    class TiketVIP extends Tiket{
    private double biayaLayanan;

        public TiketVIP(String judulFilm, double hargaDasar, double biayaLayanan) {
            super(judulFilm, hargaDasar);
            this.biayaLayanan=biayaLayanan;
        }

        @Override
        public double hitungHarga() {
            return super.hitungHarga() + biayaLayanan;
        }
    }
    class  TiketPelajar extends Tiket{
    private int persenDiskon;

        public TiketPelajar(String judulFilm, double hargaDasar, int persenDiskon) {
            super(judulFilm, hargaDasar);
            this.persenDiskon=persenDiskon;
        }

        @Override
        public double hitungHarga() {
            return super.hitungHarga() - (super.hitungHarga() * persenDiskon /100.0);
        }
    }