package Recursion;

public class LinerarSerch_Array {
    public static void main(String[] args) {
        int[] arr = {2, 3, 44, 45, 6, 2, 12, 89, 94};
        int ele=44;
        System.out.println(exists(ele,arr,0));
    }

    private static boolean exists(int ele,int[]arr,int i) {
        if(i==arr.length) return false;
        if(arr[i]==ele) return true;

       return exists(ele,arr,i+1);


    }
}