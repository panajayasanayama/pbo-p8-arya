
package pertemuan8;

public class No4Kasir {
    private double hargaBarang;
    private int jumlahBarang;
    private double diskon;


    public No4Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
    }


    public No4Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
    }

    public No4Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }

    public double hitungTotal() {
        double totalKotor = hargaBarang * jumlahBarang;
        double potongan = totalKotor * (diskon / 100.0);
        return totalKotor - potongan;
    }
}