package Multidimentional_Array;

public class printElementColumWise {
    public static void main(String[] args) {
        int[][] arr={  {5,6,7,5},
                       {4,6,3,8},
                       {5,6,3,5}  };


        for (int i = 0; i < arr[0].length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[j][i]);
            }
            System.out.println();
        }
    }
}
