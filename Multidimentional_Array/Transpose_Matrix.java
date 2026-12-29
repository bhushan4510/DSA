package Multidimentional_Array;



public class Transpose_Matrix {

      public static void main(String[] args) {
        int[][] arr={  {0, 6, 7, 30},
                       {4, 2, 3,  0},
                       {1, 6,  3, 5},
                       {3, 44 ,9 ,7}};
print(arr);
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j <i; j++) {
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }
        print(arr);
    }

    private static void print(int[][] arr) {
          for (int[]a:arr){
              for(int ele:a){
                  System.out.print(ele+"  ");
              }
              System.out.println();
          }
        System.out.println();
    }
}
