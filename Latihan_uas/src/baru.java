public class baru {
    public static void main (String[] args){

        Mahasiswa m1 = new Mahasiswa("Mutia" ,80,90);
        System.out.println(m1.getNama()+ ":" + m1.hitungNilaiAkhir());
        m1.setNilaiUAS(-80);
        m1.setNilaiUAS(89);
        System.out.println(m1.getNama() + ":" + m1.hitungNilaiAkhir());
        System.out.println();

        double totalNilai=0;

        Mahasiswa [] siswa = new Mahasiswa[4];
        siswa [0] = new Mahasiswa("mutia", 80,90);
        siswa [1] = new MahasiswaPraktikum("Jihan", 89,90,89);
        siswa [2] = new MahasiswaBeasiswa("Mutia", 70,90,15);
        siswa [3] = new MahasiswaPraktikum("Akia", 89,70,67);

        System.out.println("--- IPK ---");
        for (Mahasiswa m : siswa){
            System.out.println(m.getNama() + ":" + m.hitungNilaiAkhir());
            totalNilai += m.hitungNilaiAkhir();
        }
        double rataRata = totalNilai /siswa.length;
        System.out.println("Rata-rata kelas: " +rataRata);
    }
}
class Mahasiswa {
    private String nama;
    private double nilaiUTS;
    private double nilaiUAS;


    public Mahasiswa (String nama, double nilaiUTS, double nilaiUAS){
        this.nama=nama;
        this.nilaiUTS=nilaiUTS;
        this.nilaiUAS=nilaiUAS;
    }

    public String getNama() {
        return nama;
    }

    public double getNilaiUTS() {
        return nilaiUTS;
    }

    public double getNilaiUAS() {
        return nilaiUAS;
    }

    public void setNilaiUAS(double nilaiUAS) {
        if (nilaiUAS >=0 && nilaiUAS <= 100){
            this.nilaiUAS = nilaiUAS;
        }else{
            System.out.println("Nilai UAS Harus antara 0 - 100");
        }
    }
    public double hitungNilaiAkhir(){
        return 0.4 * nilaiUTS + 0.6 * nilaiUAS;
    }
}

class MahasiswaPraktikum extends Mahasiswa {
    private double nilaiPraktikum;

    public MahasiswaPraktikum(String nama, double nilaiUTS, double nilaiUAS, double nilaiPraktikum) {
        super(nama, nilaiUTS, nilaiUAS);
        this.nilaiPraktikum=nilaiPraktikum;
    }

    @Override
    public double hitungNilaiAkhir() {
        return (0.3 * getNilaiUTS()) + (0.4 * getNilaiUAS()) + (0.3 * nilaiPraktikum);
    }
}

class MahasiswaBeasiswa extends Mahasiswa{
    private int jumlahHadir;

    public MahasiswaBeasiswa(String nama, double nilaiUTS, double nilaiUAS, int jumlahHadir) {
        super(nama, nilaiUTS, nilaiUAS);
        this.jumlahHadir=jumlahHadir;
    }

    @Override
    public double hitungNilaiAkhir() {
        double nilai = super.hitungNilaiAkhir() ;
        if (jumlahHadir >=14){
            nilai+=5;
            if (nilai > 100.0){
                nilai = 100.0;
            }
        }
        return nilai;
    }
}