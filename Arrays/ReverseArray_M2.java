package Arrays;

public class ReverseArray_M2 {
    public static void main(String[] args) {
        int[] arr = {2,35,6,732,568,4,2345};
        int n = arr.length;
        int i=0,j=n-1;

        while (i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }
//        for (int k = 0; k < n; k++) {
//            System.out.print(arr[k]);
//        }
    }
}
