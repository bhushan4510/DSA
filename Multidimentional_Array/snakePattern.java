package Multidimentional_Array;

public class snakePattern {

    public static void main(String[] args) {
        int[][] arr={  {5,6,7,5},
                {4,6,3,8},
                {5,6,3,5}  };

        for (int i = 0; i < arr.length; i++) {
            if(i%2==0){
            for (int j = 0; j < arr[0].length; j++) {
                System.out.println(arr[i][j]);
            }
            }else{System.out.println(arr[0].length+" hey");
                for (int j = arr[0].length-1; j>=0 ; j--) {
                    System.out.println(arr[i][j]);
                }
            }

        }
    }
}
