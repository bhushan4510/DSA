package Basic_Sorting;

public class Merge_Sort {

    public static void main(String[] args) {
        int []arr= {0,-13,56,2,1,65,45,68,86};
        mergesort(arr);
        for(int x:arr) System.out.print(x+" ");

    }
    private static void mergesort(int[] arr) {

        int n=arr.length;
        if(n==1) return;    // 1 length array always sort, no need to sort it.
        // Step 1 : Create 2 new empty arrays of size n/2 each.
        int[]a=new int[n/2]; int []b=new int[n-n/2];
        // Step 2 : Copy-past arr into a & b.
        int idx=0;
        for(int i=0; i<a.length; i++) a[i]=arr[idx++];
        for(int i=0; i<b.length; i++) b[i]=arr[idx++];

        //Step 3 : Magic, passing both a & b to recursion.
        mergesort(a);mergesort(b);
        // Step 4 : Merge 'a' and 'b' into arr
         marge(a,b,arr);

    }
    public static void marge(int[] a, int[] b, int[] c) {
        int i=0,j=0,k=0;

        while(i<a.length && j<b.length){
             if (a[i]<=b[j])  c[k++]=a[i++];
              else c[k++]=b[j++];
        }
        while (i<a.length) c[k++]=a[i++];
        while (j<b.length) c[k++]=b[j++];
    }
}
