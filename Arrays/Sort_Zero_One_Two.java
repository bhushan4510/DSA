package Arrays;

public class Sort_Zero_One_Two {
    public static void main(String[] args) {
        int a[]={1,2,1,0,0,0,2,2,2,0,0,0,1,1,0,2,1,};
        int n=a.length;
        int z=0, o=0,t=0;
        for (int i = 0; i < n; i++) {
            if (a[i] ==0) z++;
            if (a[i]==1)o++;
            if(a[i]==2)t++;

            }
        System.out.println("0 ="+z+ " 1="+o+" 2="+t);

        for (int i = 0; i < n; i++) {

            if (i<z) {
                a[i]=0;
            }else if(i<(z+o)){                               // IMP condition i<(z+o);
                a[i]=1;
            }else {
                a[i]=2;
            }

        }

        for (int x:a){
            System.out.print(x+" ");
        }

        }

    }

