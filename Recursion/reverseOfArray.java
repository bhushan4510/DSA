package Recursion;
import java.util.Arrays;

import static Basic_Sorting.Reverse_Bubble_Sort.print;



public class reverseOfArray {
    public static void main(String[] args) {
        int [] arr ={35,54,4,45,3,9,12,98};
        rearray(arr, 0,arr.length-1);
        print(arr);

    }

    private static int[] rearray(int[] arr, int i, int j) {

        if(i>=j) return arr;
        int t=arr[i];
        arr[i]=arr[j];
        arr[j]=t;
        return rearray(arr, i+1,j-1);
    }
}
