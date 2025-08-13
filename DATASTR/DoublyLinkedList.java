package DATASTR;

 
    class Node {
        int data;
        Node next, prev;
    
        // Constructor to create a new node
        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    
    public class DoublyLinkedList {
    
        Node head; // Pointer to the head of the list
    
        // Function to insert an element at the head of the list
        public void insertAtHead(int data) {
            // Step 1: Create a new node
            Node newNode = new Node(data);
    
            // Step 2: If the list is empty, make the new node the head
            if (head == null) {
                head = newNode;
            } else {
                // Step 3: Link the new node to the current head
                newNode.next = head;
                head.prev = newNode;
    
                // Step 4: Update the head pointer to the new node
                head = newNode;
            }
        }

        public void insertAtTail(int data ){
            Node newNode = new Node(data);

            if(head ==null){
                head = newNode;
                return;
            }

            Node current = head;
            while(current.next != null){
                current = current.next;
            }

            current.next =newNode;
            newNode.prev = current;
        }

        public void reverseList(){
            Node current  = head;
            Node temp = null;

            while(current!= null){
                temp = current.prev;
                current.prev = current.next;
                current.next = temp;

                current = current.prev;
            }
            if(temp != null){
                head = temp.prev;
            }
        }
        


        public void insertAtKth(int data, int k) {
            // Step 1: Create a new node
            Node newNode = new Node(data);
    
            // Step 2: If the list is empty or k is 1, insert at the head
            if (k == 1 || head == null) {
                if (head != null) {
                    newNode.next = head;
                    head.prev = newNode;
                }
                head = newNode;
                return;
            }
    
            // Step 3: Traverse to the (k-1)th node
            Node current = head;
            int count = 1;
            while (current != null && count < k - 1) {
                current = current.next;
                count++;
            }
    
            // Step 4: If we reached the end, insert at the tail
            if (current == null || current.next == null) {
                current.next = newNode;
                newNode.prev = current;
            } else {
                // Step 5: Insert between current and current.next
                newNode.next = current.next;
                current.next.prev = newNode;
                current.next = newNode;
                newNode.prev = current;
            }
        }

    
        // Function to print the list from head to tail
        public void printList() {
            Node current = head;
            while (current != null) {
                System.out.print(current.data + " ");
                current = current.next;
            }
            System.out.println();
        }
    
        public static void main(String[] args) {
            DoublyLinkedList dll = new DoublyLinkedList();
    
            // Insert elements at the head of the list
            dll.insertAtHead(10);
            dll.insertAtHead(20);
            dll.insertAtHead(45);
            dll.insertAtHead(30);
            dll.insertAtHead(35);
            System.out.println("List after inserting elements at the head:");
            dll.printList();  // Should print: 30 20 10

            System.out.println();
            System.out.println();

            dll.insertAtTail(60);
            dll.insertAtTail(70);
            dll.insertAtTail(80);
            dll.insertAtTail(90);
            System.out.println("List after inserting elements at the head:");
            dll.printList();

            System.out.println();
            System.out.println();
            dll.insertAtKth(14, 6);
            dll.printList();

            System.out.println();
            System.out.println();
            
            dll.reverseList();
            dll.printList();
        }
    }
    

