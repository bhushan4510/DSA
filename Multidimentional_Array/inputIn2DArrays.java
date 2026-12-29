package Multidimentional_Array;
import java.util.*;
public class inputIn2DArrays {
    public static void main(String[] args){
        Scanner in= new Scanner(System.in);
        System.out.println("Enter row and colum of array:");
        int n=in.nextInt();
        int m=in.nextInt();

        int [][]arr=new int[n][m];

        System.out.println("Enter a element of array:");
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print("arr["+i+"]"+"["+j+"] :");
                arr[i][j]=in.nextInt();
            }

        }

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

    }
}
