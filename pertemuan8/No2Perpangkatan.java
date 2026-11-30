
package pertemuan8;

public class No2Perpangkatan {
    public int hitungPangkat(int basis, int eksponen) {
        int hasil = 1;
        for (int i = 0; i < eksponen; i++) {
            hasil *= basis;
        }
        return hasil;
    }
}
