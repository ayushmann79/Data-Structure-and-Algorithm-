package DATASTR;
public class LL {
    Node head;
    private int size ;

    LL(){
        this.size=0;
    }

    class Node{
        String data ;
        Node next ;
        Node(String data){
            this.data = data;
            this.next = null;
            size++;
        }
        }

        //Add first 
        public void addFirst(String data){
            Node newNode = new Node(data);
            if(head == null){
                head = newNode;
                return;
            }
            newNode.next=head;
            head = newNode;
        }

        public void addfirst(String data){
            Node newNode = new Node(data);
            if(head == null){
                head = newNode;
                return ;
            }
            newNode.next=head;
            head = newNode;
        }

        public void addLast(String data){
            Node newNode = new Node(data);
            if(head == null){
                head = newNode;
                return;
            }
            Node currNode = head;
            while(currNode.next != null){
                currNode = currNode.next;
            }
            currNode.next = newNode;
        }

        public void addlast(String data){
            Node newNode = new Node(data);
            if(head == null){
                head = newNode;
                return ;
            }
            Node currNode = head;
            while(currNode.next != null){
                currNode = currNode.next;
            }
            currNode.next = newNode;
        }


        //Delete first

        public void deleteFirst(){
            if(head == null){
                System.out.println("The list is empty");
                return ;
            }
            size--;
            head = head.next;
        }

        public void deletefirst(){
            if(head == null){
                System.out.println("The list is empty");
                return;
            }
            size--;
            head = head.next;
        }

        //delete last 

        public void deleteLast(){
            if(head ==null){
                System.out.println("The list is empty");
                return ;
            }
            size--;
            if(head.next == null){
                head = null;
                return;
            }
            Node SecondLast = head;
            Node lastNode = head.next;

            while(lastNode.next!= null){
                lastNode = lastNode.next;
                SecondLast = SecondLast.next;
            }
            SecondLast.next = null;
        }
  

        public void printList(){
            if(head==null){
                System.out.println("List Is empty");
                return;
            }
            Node currNode = head;
            while(currNode != null){
                System.out.print(currNode.data+ "->");
                currNode = currNode.next;
            }
            System.out.println("Null");
           //currNode = currNode.next;
        }

        public int getSize(){
            return size;
        }

        public void reverseIterate(){
            if(head==null || head.next == null){
                return;
            }
            Node prevNode = head;
            Node currNode = head.next;

            while(currNode != null){
                Node nextNode = currNode.next;
                currNode.next = prevNode;
            }
            head.next = null;
            head = prevNode;
        }
        public static void main(String[] args){
            LL list = new LL();

            list.addFirst("Batman");
            list.addFirst("am");
            list.addFirst("I");
           
           // list.printList();

           list.addLast("from");
           
            list.addLast("Gotham");
            list.printList();
            

            System.out.println(list.getSize());
           /*  list.deleteFirst();
            list.printList();

            list.deleteLast();
            list.printList(); */
            list.reverseIterate();
            list.printList();
        }
}
