
package p8Aryaaa;

public class No6HitungRataRata {
    private double rataRata;

    public No6HitungRataRata(double... nilai) {
        double total = 0;
        for (double n : nilai) {
            total += n;
        }
        this.rataRata = total / nilai.length;
    }

    public double getRataRata() {
        return rataRata;
    }

    public static No6HitungRataRata hitung(double... nilai) {
        return new No6HitungRataRata(nilai);
    }
}
