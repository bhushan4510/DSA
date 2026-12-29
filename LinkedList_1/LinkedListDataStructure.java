package LinkedList_1;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val=val;
    }
}
class Linkedlist{
   //user defined data structure
   Node head;
   Node tail;
   int size;


 int search(int val){
     if(head==null) return -1;

     Node temp=head;
     int idx=0;
     while(temp!=null){
         if(temp.val==val) return idx;
         idx++;
         temp=temp.next;
     }

 return -1;
 }
    void addAtHead(int val) {
        Node temp = new Node(val);
        if(head==null) head=tail=temp;
        else {
            temp.next = head;
            head = temp;
        }
        size++;
    }
   void addAtTail(int val){
      Node temp=new Node(val);
      if(tail==null) head=tail=temp;
      else{
      tail.next=temp;
      tail=temp;
      }
      size++;
   }
    void deleteAtHead() {
        if(head==null){
            System.out.println("List Is Empty");
            return;
        }
        head=head.next;
        if(head==null) tail=null;
        size--;

    }
    void display() {
       if(head==null) return;
       Node temp= head;
       while(temp!=null){
           System.out.print(temp.val+" ");
           temp=temp.next;
       }
        System.out.println();
    }
    int get(int idx) {
      Node temp = head;
      for (int i = 1; i <= idx; i++) {
          temp = temp.next;
      }
      return temp.val;
  }
    void insert(int val, int idx) {
     if(idx<0 || idx>size) System.out.println("Invalid Index");
     else if(idx==0) addAtHead(val);
     else if(idx==size) addAtTail(val);
     else{
         Node temp =head;
         for(int i=1; i<=idx-1; i++){
             temp=temp.next;
         }
         Node t=new Node(val);
         t.next=temp.next;
         temp.next=t;
         size++;
     }
    }
    void delete(int idx) {
     if(idx<0 || idx>=size) {
         System.out.println("Invalid Index");
         return;
     }
     if(idx==0){
         deleteAtHead();
         return;
     }
     Node temp=head;
     for(int i=1;i<=idx; i++){
         temp=temp.next;
     }
     temp.next=temp.next.next; //delete
     if(idx==size-1) tail=temp;
     size--;
    }
     }
public class LinkedListDataStructure {
    public static void main(String[] args) {

       Linkedlist l1=new Linkedlist();

        l1.addAtTail(10);
        l1.addAtTail(150);
        l1.addAtTail(103);
        l1.addAtTail(980);
       l1.display();
        l1.addAtHead(45);
        l1.display();
        l1.deleteAtHead();
        l1.display();
        System.out.println(l1.size);
        l1.insert(40,2);
        l1.display();
        l1.addAtHead(45);
        l1.display();
        System.out.println(l1.get(0));
       // l1.delete(3);

    }



}

