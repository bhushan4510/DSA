package Linear_Serach;
import java.util.Scanner;
public class Linear_1 {
    public static void main(String[] args) {
      Scanner in =new Scanner(System.in);
int[] nums={2,54,67,65,32,1,-6,35,253};
        System.out.print("Enter element you want to search :");
int target=in.nextInt();
int ans =linear1(nums,target);
        System.out.println(ans);
    }

    public static int linear1(int[] arr, int target ){
        if(arr.length<1){
            return -1;
        }
        for (int index=0; index<arr.length; index++){
            if(arr[index] == target){
                return index;
            }
        }
return -1;
    }
}
