package LinkedList_1;

import java.util.Scanner;



public class DisplayLinkedList {

    public static void displayRec(Node head){

        if(head==null) return;
        displayRec(head.next);
        System.out.print(head.val+" ");

    }
    public static void display(Node head){
       Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;// very important
        }
//        for(Node temp=head; temp!=null; temp=temp.next){
//            System.out.print(temp.val+" ");
//        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
       // Node a=new Node(in.nextInt());
        Node a=new Node(10);
        Node b=new Node(86);
        Node c=new Node(76);
        Node d= new Node(95);
        Node e = new Node(45);
        Node f=new Node(5);
        a.next=b; b.next=c;
        c.next=d; d.next=e;
        e.next=f;
        //display(a);
        //displayRec(a);
        System.out.println(get(a,2));
    }

    private static int get(Node head, int idx) {
       Node temp=head;
        for(int i=1; i<=idx; i++){
            temp=temp.next;
        }

       return temp.val;
    }
}
