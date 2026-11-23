public class latihan1 {
    public static void main(String[] args) {
        Hewan[] daftarHewan = {
                new Kucing("Milo"),
                new Anjing("Rex"),
                new Bebek("Bekkew"),
        };
        for (Hewan h : daftarHewan) {
            h.bersuara();
        }
    }
}