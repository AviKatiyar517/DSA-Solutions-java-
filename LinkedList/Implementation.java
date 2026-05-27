public class Implementation {
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }
    }
    public static class linkedlist{
        Node head = null;
        Node tail = null;
        int size = 0;
        void insertAtEnd(int val){
            Node temp = new Node(val);
            if(head == null){
                head = temp;
                
            }
            else{
            tail.next = temp;
            }
            tail = temp;
            size++;
        }

        void insertAtHead(int val){
            Node temp = new Node(val);
            if(head == null){
                head = temp;
            }else{
                temp.next = head;
                head = temp;
            }
            size++;
        }
        void deleteAt(int idx){
            Node temp = head;
            if(idx ==0) head = head.next;
            
            for(int i =1; i<idx; i++){
                temp = temp.next;
            }
            if(idx == size-1) tail = temp;
            temp.next = temp.next.next;
            size--;
            
        }

         void insertAt(int idx , int val){
            Node t = new Node(val);
            Node temp = head;
            if(idx == size){
                insertAtEnd(val);
                return;
            }else if(idx ==0){
                insertAtHead(val);+
                return;
            }
            else if(idx <0 || idx > size){
                System.out.println("wrong index");
            }

            for(int i =1; i<= idx-1; i++){
                temp = temp.next;
            }
            t.next = temp.next;
                temp.next = t;
                size++;
         }

        void display(){
            Node temp = head;
            while(temp != null){
                System.out.print(temp.data + "  ");
                temp = temp.next;
            }
        }

        // int size(){
        //     Node temp = head;
        //     int count =0;
        //     while(temp != null){
        //         count++;
  
        //         temp = temp.next;
        //     }
        //     return count;
        // }
    }
    public static void main(String[] args) {
        linkedlist ll = new linkedlist();
        ll.insertAtEnd(11);
        ll.insertAtEnd(12);
        ll.insertAtEnd(13);
        ll.insertAtEnd(14);
        ll.insertAtEnd(15);
        // ll.insertAtHead(6);
        // ll.insertAtHead(7);
        
        ll.display();
        System.out.println();
        ll.insertAt(4,100);
        ll.display();
        System.out.println();
        System.out.println(ll.tail.data);
        System.out.println(ll.size);
        ll.deleteAt(0);
        ll.display();
        System.out.println();
        System.out.println(ll.size);
        
    }
}
