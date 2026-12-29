package Recursion;

public class RecursionOnArray {
    public static void main(String[] args) {
        int[] arr={2,3,44,45,6,2,12,89,94};
        //reprint(arr,0);
        reverseprint(arr,0);
    }

    private static void reverseprint(int[] arr, int i) {
        if(i==arr.length) return;

        reverseprint(arr,i+1);
        System.out.print(arr[i]+" ") ;

    }

//    private static void reprint(int[] arr, int i) {
//        if(arr.length<=i) return;
//        System.out.println(arr[i]);
//        reprint(arr,i+1);
//    }
}
