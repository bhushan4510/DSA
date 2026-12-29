package Multidimentional_Array;

public class MaximumElementIn2DArrays {
    public static void main(String[] args) {

    int[][] arr = {{55, 6, 7, 5}, {4, 6, 3, 8,}, {5, 6, 3, 5}};
    int max=Integer.MIN_VALUE;
    int sum=0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if(arr[i][j]>max) max=arr[i][j];
                sum=sum+arr[i][j];
            }
        }
        System.out.println(max);
        System.out.println(sum);
}
}
