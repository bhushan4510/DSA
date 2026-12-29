package Multidimentional_Array;


import java.util.ArrayList;

public class List {
    public static void main(String[] args) {
        ArrayList<Integer> a=new ArrayList<>();
             a.add(45); a.add(7); a.add(76);

        ArrayList<Integer> b=new ArrayList<>();
        b.add(99); b.add(23); b.add(75);

        ArrayList<Integer> c=new ArrayList<>();
        c.add(88); c.add(65); c.add(1);

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        list.add(a); list.add(b); list.add(c);
/*



        for(int i = 0; i < list.size(); i++){
            for (int j = 0; j < list.get(i).size(); j++) {
                System.out.print(list.get(i).get(j)+" ");
            }
            System.out.println();
        }

        System.out.println();

for(ArrayList<Integer> row :list){
    for (int num:row){
        System.out.print(num+" ");
    }
    System.out.println();

        }
*/
        System.out.println(list.get(0).add(1));

    }
}
