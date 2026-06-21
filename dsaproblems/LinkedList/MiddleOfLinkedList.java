package dsaproblems.LinkedList;

public class MiddleOfLinkedList {
public static void main(String[] args) {
      // System.out.println("Hello, World!");

      Node node1=new Node(1);
      Node node2=new Node(2);
      Node node3=new Node(3);
      Node node4=new Node(4);
      Node node5=new Node(5);
      Node node6=new Node(6);
      // Node node6=new Node(6);

      node1.next=node2;
      node2.next=node3;
      node3.next=node4;
      node4.next=node5;
      node5.next=node6;
      Node res=MiddleOfNode(node1);
      System.out.println(res.data);

    }

    public static Node MiddleOfNode(Node node){
        Node slow=node;
        Node fast=node;
        while(fast!=null && fast.next!=null){
          slow=slow.next;
          fast=fast.next.next;
        }
        return slow;
    }


}


 class Node{
  int data;
  Node next;
  Node(int data){
    this.data=data;
  }

}
    