
package pertemuan8;

public class No3KonversiBiner {
    public String ubahKeBiner(int angka) {
        if (angka == 0) return "0";
        StringBuilder biner = new StringBuilder();
        while (angka > 0) {
            biner.insert(0, angka % 2);
            angka /= 2;
        }
        return biner.toString();
    }
}
