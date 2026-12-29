package Multidimentional_Array;

public class findTheRowOfMaxSum {
    public static void main(String[] args) {
        int[][] arr={{0,6,0,5},{4,6,3,8,},{5,6,36,5}};
int row_sum=0;
int idx=-1;
        for (int i = 0; i < arr.length; i++) {
            int sum=0;

            for (int j = 0; j < arr[0].length; j++) {
                sum=sum+arr[i][j];
            }
            if(sum>row_sum){
                row_sum=sum;
                sum=0;
                idx=i;
            }

        }
        System.out.println(row_sum);
        System.out.println(idx);
    }
}
