

public class BinarySearch {
    public static void main (String args[]){
        int[] nums={-1,0,3,5,9,12};
        int target=9;
        System.out.println(binary(nums,9));

    }
    public static int binary(int[] nums, int target){
        int l=0,h=nums.length-1;
        while(l<=h){
            int mid=(l+h)/2;
            if(nums[mid]>target) h=mid-1;
            else if (nums[mid]<target) l=mid+1;
            else if(nums[mid]==target) return mid;
        }
return -1;

    }
}
