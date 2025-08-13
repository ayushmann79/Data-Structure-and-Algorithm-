package DATASTR;

public class DoubleLink {
    
    public static class Node{
       public int data;
        public Node next;
        public Node prev;

        public Node(int data1 , Node next1 , Node prev1){
            data = data1;
            next = next1;
            prev = prev1;
        }

        public Node(int data1){
            this.data = data1;
            this.next = null;
            this.prev = null;
        }
    }

    public static void print(Node head){
        while(head != null){
            System.out.print(head.data + "->");
            head = head.next;
        }
        System.out.println();
    }

    private static Node convertArr2DLL(int[] arr){
        Node head =  new Node(arr[0]);
        Node prev  = head;
        for(int i =1 ; i<arr.length ; i++){
            Node temp = new Node(arr[i] , null, prev);

            prev.next = temp;
            prev = temp;
        }
        return head;
    }


    //Deletion of a head node
    public static Node deleteHead(Node head){
        if(head == null || head.next == null){
            return null;
        }

        Node prev = head;
        head =head.next;

        head.prev = null;
        prev.next = null;

        return head;
    }

//Delete Tail of Linked list

    public static Node deleteTail(Node head){   
        if(head == null || head.next == null){
            return null;
        }
        Node tail = head;
        while(tail.next != null){
            tail = tail.next;
        }
        Node newTail = tail.prev;
        newTail.next = null;
        tail.prev = null;
         
        return head;

    }

    

    static  Node removeKth(Node head, int k) {
        if (head == null) {
            return null; 
        }

        Node current = head;
        int cnt = 1;

        
        while (current != null && cnt < k) {
            current = current.next;
            cnt++;
        }

         
        if (current == null) {
            return head;
        }

        
        if (current.prev == null) {
            head = current.next;  
            if (head != null) {
                head.prev = null;
            }
        }
         
        else if (current.next == null) {
            current.prev.next = null;  
        }
        // For middle nodes
        else {
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }

        // Clear the removed node's links
        current.next = null;
        current.prev = null;

        return head;
    }

    static void deleteNode(Node temp){
        Node prev = temp.prev;
        Node front = temp.next;

        if(front == null){
            prev.next = null;
            temp.prev = null;
            return;
        }
        prev.next = front;
        front.prev = prev;

        temp.next = temp.prev = null;

    }



    //Insertion of the node into Double linked list

     void insertEleBefHead(Node head , int val){
        Node newNode = new Node(val);

        if(head==null){
            head = newNode;
            return ;
        }
        newNode.next= head;

        head.prev = newNode;
        head = newNode;
    }

    public static void main(String[] args){
        int[] arr = {12,5,8,9};
        Node head = convertArr2DLL(arr);
        print(head);

       /*  head = deleteHead(head);
        print(head); */

       /*  head = deleteTail(head);
        print(head); */

       /*  head = removeKth(head , 3);
        print(head); */

        /* deleteNode(head.next.next);
        print(head);
 */
         
    
    }
}


