package Basic_Sorting;


import java.util.ArrayList;

public class cyclic_Sort {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6,6,7,8,9};
        System.out.println(missing(arr));
        System.out.println( findDuplicates(arr));

    }

    private static int missing(int[] arr) {
        int n = arr.length + 1;
        int i = 0;
        while (i < arr.length) {

            if (arr[i] == i + 1 || arr[i] == n) i++;
            else {
                int idx = arr[i] - 1;
                swap(arr, i, idx);
            }
        }
        for( i=0; i<arr.length; i++){

            if(arr[i]!=i+1) return  i+1;
        }
        return n;
    }
    public static ArrayList<Integer> findDuplicates(int[] arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n=arr.length;
        int i=0;
        while(i<n){
            int rigthidx =arr[i]-1;
            if(arr[i]==i+1 || arr[rigthidx]==arr[i]) i++;
            else swap(arr,i,rigthidx);
        }
        for ( i = 0; i <arr.length ; i++) {
            if(arr[i]!=i+1) ans.add(arr[i]);
        }
        return ans;
    }
    public static void swap(int arr[],int i, int idx){
        int temp=arr[i];
        arr[i]=arr[idx];
        arr[idx]=temp;
    }

}
