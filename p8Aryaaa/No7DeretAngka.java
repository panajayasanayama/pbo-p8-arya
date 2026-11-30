
package p8Aryaaa;

public class No7DeretAngka {

    public void tampilkanBarisan(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i < arr.length - 1 ? ", " : ""));
        }
        System.out.println();
    }

    public void ubahNilaiArray(int[] arr) {
        arr[0] = 99; 
    }
}
