package DATASTR;
import java.util.*;

class Node{
    int data;
    Node next;

    Node(int data , Node next1){
        this.data = data;
        this.next = next;
    }

    Node(int data1){
        this.data = data1;
        this.next = null;
    }
}
public class checkLinkedlist {

    private static int lengthofaLL(Node head){
        int cnt=0;
        Node temp=head;
         
        while(temp!=null){
            temp = temp.next;
            cnt++; 
        }
        return cnt;
    }
    
    public static int checkIfPresent(Node head , int desiredElement){
        Node temp = head;

        while(temp != null){
            if(temp.data == desiredElement)
            return 1;

            temp = temp.next;
        }
        return 0;
    }

    public static void main(String[] args) {
        int[] arr = {7,9,3,8,4,2};
        Node head = new Node(arr[0]);
        head.next = new Node(arr[1]);
        head.next.next= new Node(arr[2]);

        int val =3;

        System.out.println(checkIfPresent(head, val));
        System.out.println(lengthofaLL(head));
    }
}
