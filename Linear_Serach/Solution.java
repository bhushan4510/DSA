package Linear_Serach;

class Solution {
    public static void main(String[] args) {
        int[] arr={12,345,2,6,7896};
        System.out.println(findNumbers(arr));
    }
    public static int findNumbers(int[] nums) {
        int count=0;
        for(int num:nums){
            if(even(num)){
                count++;
            }
        }
        return count;
    }
  public static boolean even(int num){
        int nd=digit(num);
        if(nd%2==0) return true;
        return false;
    }
   public static int digit(int num){
        int count=0;
        if(num==0) {return 1;}
        if(0>num){num=-num;}

        while(num>0){
            count++;
            num=num/10;
        }



        return count;
    }

}