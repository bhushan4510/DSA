package Basic_Sorting;



public class Reverse_Bubble_Sort {
    public static void main(String[] args) {
        int arr[]={37,49,7,-6,35,-24,3,9,1,95};
        int n=arr.length;

        print(arr);

        // Bubble sort optimised
        for (int i = 0; i < n-1; i++) {
            int sort=0;
            for (int j = 0; j < n-1-i; j++) {
                if(arr[j]< arr[j+1]){
                    int team =arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=team;
                    sort++;
                }
            }
            if (sort==0){
                break;
            }

        }
        print(arr);



    }

    public static void print(int[] arr) {

        for (int x:arr){
            System.out.print(x+" ");
        }
        System.out.println();
    }
}
