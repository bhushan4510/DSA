package Stack;

import java.util.Stack;

import java.util.*;
public class at_any_position {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<Integer>();
        Stack<Integer> st2=new Stack<Integer>();

st.push(22);
        st.push(60);
        st.push(55);
        st.push(26);
        st.push(98);
        System.out.println("jsgdj sdjbhcd"+st);
        Scanner in=new Scanner(System.in);
        int i=in.nextInt();
        index_value(i,st,st2);
        add_ele(i,st,st2,87);
        remove_ele(i,st,st2);


    }

    private static void add_ele(int i, Stack<Integer> st, Stack<Integer> st2 ,int x) {
        while(st.size()>i){
            int top=st.peek();
            st2.push(top);
            st.pop();
        }
        st.push(x);
        while(st2.size()>0){
            st.push(st2.pop());
        }
        System.out.println("After adding Element "+st);

    }

    private static void remove_ele(int i, Stack<Integer> st, Stack<Integer> st2) {
        while(st.size()>i){

            st2.push(st.pop());

        }
        st.pop();
        while(st2.size()>0){
            st.push(st2.pop());
        }
        System.out.println("After Remove Element "+st);
    }

    public static void index_value(int i,Stack st,Stack st2){
        // give value of index

        while(st.size()>i){
            st2.push(st.pop());
        }
        System.out.println(st2.peek());

        while(st2.size()>0){
            st.push(st2.pop());
        }
    }
}
