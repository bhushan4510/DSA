package Basic_Sorting;
import static Basic_Sorting.Bubble_sorting.print;
import static Basic_Sorting.Bubble_sorting.print;
public class Selection_Sort_Big {

    public static void main (String[] args){
        int[] arr={37,49,7,-6,35,-24,3,9,1,95};
        int n=arr.length;

        print(arr);
        for (int i = 0; i < n-1; i++) {

            int max=Integer.MIN_VALUE;
            int mindex=-1;
            for (int j = i; j <n ; j++) {
                if(arr[j]>max){
                    max=arr[j];
                    mindex=j;
                }
            }
            int t=arr[i];
            arr[i]=arr[mindex];
            arr[mindex]=t;
        }
        print(arr);
        System.out.println("Selection sort large ");
    }

}
