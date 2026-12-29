package Basic_Sorting;

import static Basic_Sorting.Bubble_sorting.print;

public class Selection_Sort_Small {
    public static void main (String args[]){
        int[] arr={37,49,7,-6,35,-24,3,9,1,95};
        int n=arr.length;

        print(arr);

        for(int i=0; i<n-1;i++){
           int min= Integer.MAX_VALUE;
           int mindex=-1;
           for(int j=i; j<n;j++){

               if(arr[j]<min){
                   min=arr[j];
                   mindex=j;
               }
           }

           int t=arr[i];
           arr[i]=arr[mindex];
           arr[mindex]=t;
        }

        print(arr);
        System.out.println("Selection sort");
    }


}
