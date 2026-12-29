package Multidimentional_Array;

public class snakeColumWise {
    public static void main(String[] args) {
        int[][] arr={  {55,6,7,30},
                       {4,6,3,0},
                       {1,6,3,5}  };


        for (int i = 0; i < arr[0].length; i++) {
         if(i%2==0){
             System.out.println("EVEN");
             for (int j = 0; j < arr.length; j++) {
                 System.out.println(arr[j][i]);
             }
         }else {
             System.out.println("ODD");
             for (int j =arr.length-1; j >=0 ; j--) {
                 System.out.println(arr[j][i]);
             }
         }
        }
    }
}
