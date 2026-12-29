package Stack;

import java.util.Stack;

public class Recursive_add_bottom {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<Integer>();
        Stack<Integer> st2=new Stack<Integer>();

        st.push(22);
        st.push(60);
        st.push(55);
        st.push(26);
        st.push(98);
        System.out.println(st);

        add_bottom(st,100);
        System.out.println(st);
    }

    private static void add_bottom(Stack<Integer> st,int x) {
        if(st.size()==0) {
            st.push(x);
            return;
        }
        int top=st.pop();
        add_bottom(st,x);
        st.push(top);


    }
}
