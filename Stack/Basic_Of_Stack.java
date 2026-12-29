package Stack;

import java.util.Stack;

public class Basic_Of_Stack {
    public static void main(String[] args) {
        Stack<Integer> st= new Stack<Integer>();
        System.out.println(st.empty());
        System.out.println(st.size()==0);
        st.push(45);
        st.push(50);
        st.push(55);
        st.push(60);
        System.out.println(st); // A.S O(n)
        System.out.println(st.peek());
        System.out.println(st.pop());

        System.out.println(st);

        Stack<Integer> st2=new Stack<Integer>();
        System.out.println("Reverse Order");
        while(st.size()>0){
            int top=st.pop();
            System.out.println(top);
            st2.push(top);

        }

        System.out.println(st.empty());
        System.out.println("Original order");
        while(st2.size()>0){
            st.push(st2.pop());
            System.out.println(st.peek());
        }
        System.out.println(st.empty());
//        int [] arr= new int[st.size()];
//        int i=0;
//        while(st.size()>0){
//            arr[i]=st.pop();
//            i++;
//        }
//        System.out.println(st.empty());
//        for(int ele:arr){
//            System.out.println(ele);
//        }
    }
}
