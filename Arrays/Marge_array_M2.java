package Arrays;

import static Arrays.MargeTowSortedArray.marge;

public class Marge_array_M2 {
    public static void main(String[] args) {


        int[] a = {2, 4, 5, 6, 7, 78, 89};
        int[] b = {1, 3, 8, 9, 99};

        int[] c = new int[a.length + b.length];

        for (int x : c) {
            System.out.print(x + " ");
        }
        System.out.println();
        marge2(a, b, c);
        for (int x : c) {
            System.out.print(x + " ");
        }


    }

    public static void marge2(int[] a, int[] b, int[] c) {

        int n = a.length;
        int m = b.length;

        int i = n - 1;
        int j = m - 1;
        int k = (m + n) - 1;

        while (0 <= i && 0 <= j) {                    //comperision are ulta hog
            if (a[i] > b[j]) c[k--] = a[i--];  // 👉 Forward merge → smaller first
            else c[k--] = b[j--];                 // 👉 Reverse merge → larger first
        }
            while (i >= 0) c[k--] = a[i--];
            while (j >= 0) c[k--] = b[j--];

    }
}