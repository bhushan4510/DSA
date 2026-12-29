package Multidimentional_Array;

public class minOfMaxEachRow {
    public static void main(String[] args) {
        int[][] arr={{5,4,5,5},{4,6,3,8,},{5,6,3,5}};
int idx=-1;
int min=Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            int tmax=Integer.MIN_VALUE;
            for (int j = 0; j < arr[0].length; j++) {
                if(arr[i][j]>tmax){
                   tmax=arr[i][j];

                }
            }
            if(tmax<min){
                min=tmax;
                idx=i;
            }

        }
        System.out.println(min);
        System.out.println(idx);
    }
}
