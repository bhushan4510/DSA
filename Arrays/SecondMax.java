package Arrays;

public class SecondMax {
    public static void main(String[] args) {
        int[] arr= {1,64,7,5,46,64,};
        int max =Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]>max){

                max=arr[i];
            }}
            for (int j = 0; j < arr.length; j++) {
                if (arr[j]>max2 && arr[j]!=max)
                    max2=arr[j];
            }


        System.out.println("Second maximum number of array is "+max2);
    }
}
