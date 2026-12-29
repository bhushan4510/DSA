package Multidimentional_Array;

public class Output2DArrays {
    public static void main(String[] args) {
     // int [][] arr= new int [3][4];
        int[][] arr={{5,6,7,5},{4,6,3,8,},{5,6,3,5}};

        System.out.println(arr.length+" "+arr[0].length);


        for (int i = 0; i < arr.length; i++) {//3
            for (int j = 0; j < arr[0].length; j++) {//4
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
      
      
      
    }



}
