package Stack;
import java.util.*;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val=val;

    }
}
class Mystack{
        Node head;
        int len;
         int peek() {
             if(head==null){
                 System.out.println("Stack is Overflow");
             }
             return head.val;
         }
         int pop() {
             if(head==null){
                 System.out.println("Stack is overflow");
             }
                int x=head.val;
                 head = head.next;
                 len--;
                 return x;
             }
         void push(int val){
             Node temp= new Node(val);
             if(len==0){
                 head=temp;
             }else{
                 temp.next=head;
                 head=temp;
             }

             len++;
         }
        int size(){return len;}

        void display(){
             Node temp=head;
             while(temp!=null){
                 System.out.println(temp.val);
                 temp=temp.next;
             }
        }
    }


public class LLImplimentationOfStack {
    public static void main(String[] args) {
       Mystack st=new Mystack();

       st.push(58); st.push(36); st.push(27); st.push(87);
       st.display();
        System.out.println( st.size());
        System.out.println(st.peek());
    }
}
