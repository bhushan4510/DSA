package Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr ={2,53,79,76,5,4,24,9,};
        int []brr=new int[arr.length];
        int n=0;
        for (int i = arr.length-1; i <=0 ; i--) {
            brr[i]=arr[n];
            n++;
            System.out.println(brr[i]);
        }
    }
}
