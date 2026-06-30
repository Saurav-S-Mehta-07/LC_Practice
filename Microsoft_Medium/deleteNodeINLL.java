package Microsoft_Medium;

public class deleteNodeINLL {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val  = val;
        }
    }

    public static void printList(Node head){
        Node ptr = head;
        while(ptr!=null){
            System.out.print(ptr.val + " ");
            ptr = ptr.next;
        }
    }

    public static void deleteNode(Node node){
        node.val = node.next.val;
        node.next = node.next.next;
    }
    public static void main(String[] args) {
        Node head = new Node(4);
        Node delete = head.next = new Node(5);
        head.next.next = new Node(1);
        head.next.next.next = new Node(9);

        deleteNode(delete);
        printList(head);
    }
}
