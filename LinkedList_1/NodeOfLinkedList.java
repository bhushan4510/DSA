package LinkedList_1;


public class NodeOfLinkedList {
    public static void main(String[] args) {
   Node a=new Node(10);
  Node b=new Node(86);
   Node c=new Node(76);
  Node d= new Node(95);
  Node e = new Node(45);
  a.next=b;
  b.next=c;
  c.next=d;
  d.next=e;

        System.out.println(a.next);
        System.out.println(b);

    }
}
