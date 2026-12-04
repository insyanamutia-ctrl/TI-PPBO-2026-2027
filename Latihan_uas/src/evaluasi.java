public class evaluasi {
    public static void main (String[] args){

        Pelamar p1 = new Pelamar( "Mutia",90,90);
        System.out.println(p1.getNama() + ":" + p1.hitungSkorAkhir());
        p1.setSkorWawancara(-90);
        p1.setSkorWawancara(80);
        System.out.println(p1.getNama() + ":" + p1.hitungSkorAkhir());
        System.out.println();
        double totalSkor=0;

        Pelamar [] karyawanBaru = new  Pelamar[3];
        karyawanBaru [0] = new Pelamar("Fadhil", 80,90);
        karyawanBaru [1] = new PelamarTeknis("Iyan",90,89,67);
        karyawanBaru [2] = new PelamarBerpengalaman("Mutia",90, 90,5);

        System.out.println("--- Karyawan Baru ---");
        for (Pelamar p : karyawanBaru){
            System.out.println(p.getNama() + ":" + p.hitungSkorAkhir());
            totalSkor += p.hitungSkorAkhir();
        }
        double rataRata = totalSkor / karyawanBaru.length;
        System.out.println("Rata Skor karyawan baru adalah: " + rataRata);
}

static class Pelamar {
    private String nama;
    private double skorPsikotes;
    private double skorWawancara;

    public Pelamar (String nama, double skorPsikotes, double skorWawancara){
        this.nama=nama;
        this.skorPsikotes=skorPsikotes;
        this.skorWawancara=skorWawancara;
    }

    public String getNama() {
        return nama;
    }

    public double getSkorPsikotes() {
        return skorPsikotes;
    }

    public double getSkorWawancara() {
        return skorWawancara;
    }

    public void setSkorWawancara(double skorWawancara) {
        if (skorWawancara >=0 && skorWawancara <= 100){
            this.skorWawancara = skorWawancara;
        }else{
            System.out.println("Skor wawancara harus antara 0 - 100");
        }
    }
    public double hitungSkorAkhir(){
        return 0.35 * skorPsikotes + 0.65 * skorWawancara;
    }
}

static class PelamarTeknis extends Pelamar {
    private double skorCoding;

    public PelamarTeknis(String nama, double skorPsikotes, double skorWawancara, double skorCoding) {
        super(nama, skorPsikotes, skorWawancara);
        this.skorCoding =skorCoding;
    }

    @Override
    public double hitungSkorAkhir() {
        return (0.2 * getSkorPsikotes()) + (0.3 * getSkorWawancara()) + (0.5 * skorCoding);
    }
}
static class PelamarBerpengalaman extends  Pelamar{
    private int tahunPengalaman;

    public PelamarBerpengalaman(String nama, double skorPsikotes, double skorWawancara, int tahunPengalaman) {
        super(nama, skorPsikotes, skorWawancara);
        this.tahunPengalaman=tahunPengalaman;
    }

    @Override
    public double hitungSkorAkhir() {
        double skorDasar= super.hitungSkorAkhir();
        if (tahunPengalaman >=3){
            skorDasar += 7.5;
            if (skorDasar>100.0){
                skorDasar = 100.0;
            }
        }
        return skorDasar;
    }
}
}