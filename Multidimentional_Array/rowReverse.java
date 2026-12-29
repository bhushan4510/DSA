package Multidimentional_Array;

public class rowReverse {
    public static void main(String[] args) {
        int[][] arr={  {55,6,7,30},
                {4,6,3,0},
                {1,6,3,5}  };

       // System.out.println(arr[0].length);
        for (int i = 0; i < arr.length; i++) {
            System.out.println("hey");
            for (int j =arr[0].length-1; j >=0 ; j--) {
                System.out.println(arr[i][j]+" ");
            }
      }
    }
}
