public class basicsln {
    
    static void display(Node head){          //using recursion
        if(head ==null) return;
        System.out.print(head.data + "  " );
         display(head.next);
         System.out.print(head.data + "  ");
    }

    public static class Node {
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
        
    }

//  LENGTH METHOD using iteraion-----
    
    static int Length(Node head){
        int count =0;
        while(head != null){
            count++;
            head = head.next;
        }
        return count;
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
        // System.out.println(e.next);

        // Node temp = a;

        // for(int i =1; i<=5; i++){
        //     // if(temp.next == null) return;
        //     System.out.print(temp.data +"  ");
        //     temp = temp.next; 
           
        // }

        // while(temp != null){
        //     System.out.print(temp.data + "  ");
        //     temp = temp.next;
        // }

            display(a);
           
            System.out.println(Length(a));
        
    }
}
