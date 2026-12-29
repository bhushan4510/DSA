package Arrays;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Array_List {

    public static void main(String[] args) {
        ArrayList<Integer> arr=new ArrayList<>();

        arr.add(45);
        arr.add(10);
        arr.add(9);
        arr.add(18);
        arr.add(7);
        arr.add(72);
        System.out.println(arr.get(1));//arr[2]
        arr.set(5,53);//arr[5]=53;

      //  System.out.println(arr);//not traversing array by our slave

//        int n=arr.size(); // arr.length
//        for (int i = 0; i <n ; i++) {
//            System.out.print(arr.get(i)+" ");
//        }
//        System.out.println();
//
//        for (int elm :arr){
//            System.out.print(elm+" ");
//        }

        //45 10 9 18 7 53
        arr.add(78);//45 10 9 18 7 53 """78"""
        arr.add(5,100);//45, 10, 9, 18, 7, 100, 53, 78

        arr.remove(arr.size()-1);// 45, 10, 9, 18, 7, 100, 53

        System.out.println(arr);//45, 10, 9, 18, 7, 100, 53

int i=0, j=arr.size()-1;
        while (i<j){
            int temp=arr.get(i);
            arr.set(i, arr.get(j));
            arr.set(j,temp);
i++;
j--;
        }


       // Collections.reverse(arr);//[53, 100, 7, 18, 9, 10, 45]
        System.out.println(arr);
    }
}
