public class ReverseList {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }
    public static void display(Node head){
        if(head ==null) {
            System.out.println();
            return;
        }
        System.out.print(head.val +" ");
        display(head.next);
       
        
    }
    // USING RECURSION---
    public static Node reverse(Node head){
        if(head.next == null) return head;
        Node newHead = reverse(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }


    // USING ITERATION --
    public static Node reverseiterative(Node head){
        Node curr = head;
        Node prev = null;
        Node agla = null;
        while(curr !=null){
            agla = curr.next;
            curr.next = prev;
            prev = curr;
            curr = agla;
        }
        return prev;
    }
    public static void main(String[] args) {
        
        Node a = new Node(100);
        Node b = new Node(13);
        Node c = new Node(4);
        Node d = new Node(5);
        Node e = new Node(12);
        Node f = new Node(10);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        // displayrev(a);
        // Node r = reverse(a);
        // display(r);
        Node rt = reverseiterative(a);
        display(rt);
        
    }
}
