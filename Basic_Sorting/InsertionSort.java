package Basic_Sorting;
import static Basic_Sorting.Bubble_sorting.print;
import static Basic_Sorting.Bubble_sorting.print;

public class InsertionSort {
    public static void main (String[] args){
        int[] arr={66,56,7,9,1,3,54,7,9,0,1,3};
        print(arr);
        for(int i=1; i<arr.length; i++){
                 int j=i;
            while(j>0 && arr[j]<arr[j-1]){
                int t=arr[j];
                arr[j]=arr[j-1];
                arr[j-1]=t;
                j--;
            }
        }

        print(arr);
    }
}
