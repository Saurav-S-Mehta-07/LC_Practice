package Microsoft_Medium;

public class reverseLinkedList {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }

    public static Node reverse(Node head){
       if(head.next == null) return head;
       Node nxt = head.next;
       Node nextNode = reverse(head.next);
       head.next = null;
       nxt.next = head;
       return nextNode;
    }

    public static void printList(Node head){
        Node ptr = head;
        while(ptr!=null){
            System.out.println(ptr.val);
            ptr  = ptr.next;
        }
    }
  public static void main(String[] args) {
      Node head = new Node(1);
      head.next = new Node(2);
      head.next.next = new Node(3);
      head.next.next.next = new Node(4);
      head.next.next.next.next = new Node(5);

      head = reverse(head);
      printList(head);
      
  }   
}
