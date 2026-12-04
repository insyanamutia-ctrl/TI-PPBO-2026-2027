public class CetakDemo {
    public static void main(String[] args) {
        Cetak[] dokumen = {
                new Laporan("Laporan Keuangan Bulanan"),
                new Struk("YRU-202123425-01")
        };

        for (Cetak c : dokumen) {
            c.cetak();
        }
    }
}