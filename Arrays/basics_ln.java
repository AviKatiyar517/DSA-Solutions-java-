
public class basics_ln {
    public static void displayr(Node head){
        if(head == null) return;
        System.out.print(head.data);
        displayr(head.next);
    }

    // public static void display(Node head){
    //     Node temp = head;
    //     while(temp!= null){
    //         System.out.print(temp.data+" ");
    //         temp = temp.next;
    //     }
    // }
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    } 
    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(3);
        Node c = new Node(9);
        Node d = new Node(8);
        Node e = new Node(16);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e; 
        // System.out.println(a.data);
        // System.out.println(a.next.data); 
        // System.out.println(a.next.next.data); 
        // System.out.println(a.next.next.next.data);  
        // System.out.println(a.next.next.next.next.data); 

    //         Node temp =a;
    //    while(temp!=null){
    //     System.out.print(temp.data +" ");
    //     temp = temp.next;
    //    }

    // display(a);
    displayr(a);
    }

}