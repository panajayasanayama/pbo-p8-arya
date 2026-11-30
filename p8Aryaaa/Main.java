
package p8Aryaaa;


public class Main{
    public static void main(String[] args) {

        System.out.println("===== SOAL 1: FAKTORIAL =====");
        No1Faktorial f = new No1Faktorial();
        System.out.println("Faktorial dari 5 adalah: " + f.hitungFaktorial(5));

        System.out.println("\n===== SOAL 2: PERPANGKATAN =====");
        No2Perpangkatan p = new No2Perpangkatan();
        System.out.println("2 pangkat 5 adalah: " + p.hitungPangkat(2, 5));

        System.out.println("\n===== SOAL 3: KONVERSI BINER =====");
        No3KonversiBiner kb = new No3KonversiBiner();
        System.out.println("Biner dari 25 adalah: " + kb.ubahKeBiner(25));

        System.out.println("\n===== SOAL 4: KASIR (OVERLOADING) =====");
        No4Kasir k1 = new No4Kasir(50000);
        System.out.println("Total 1 (Harga saja): Rp " + k1.hitungTotal());

        No4Kasir k2 = new No4Kasir(50000, 3);
        System.out.println("Total 2 (Harga + Jumlah): Rp " + k2.hitungTotal());

        No4Kasir k3 = new No4Kasir(50000, 3, 10);
        System.out.println("Total 3 (Lengkap + Diskon 10%): Rp " + k3.hitungTotal());

        System.out.println("\n===== SOAL 5: LUAS BIDANG (Objek sbg Parameter) =====");
        No5BidangPersegi persegi = new No5BidangPersegi(10, 5);
        No5Bidang bidang = new No5Bidang();
        System.out.println("Luas Bidang (10 x 5): " + bidang.hitungLuas(persegi));

        System.out.println("\n===== SOAL 6: RATA-RATA (Objek sbg Nilai Kembali) =====");
        No6HitungRataRata hasil = No6HitungRataRata.hitung(80, 90, 85, 70);
        System.out.println("Rata-rata nilai: " + hasil.getRataRata());

        System.out.println("\n===== SOAL 7: PASS BY REFERENCE =====");
        int[] dataAngka = {6, 12, 24, 48, 96};
        No7DeretAngka da = new No7DeretAngka();

        System.out.print("Barisan awal: ");
        da.tampilkanBarisan(dataAngka);

        da.ubahNilaiArray(dataAngka);
        System.out.print("Setelah diubah (index 0 jadi 99): ");
        da.tampilkanBarisan(dataAngka);
    }
}
