package DATASTR;
public class ListNode {
    int val;
    ListNode next;
    ListNode(int val){this.val = val;};
    
    public  ListNode rotateRight(ListNode  head , int k){
        if(head == null || k==0) return head;
         
        ListNode current = head;
        int length =1;
        while (current.next!=null) {
            current = current.next;
            length++;
        }
        current.next = head;

        k = k%length;
        int stepsToNewHead = length - k;
        ListNode newTail = current ;
        while (stepsToNewHead--> 0) {
            newTail = newTail.next;
            
        }
        ListNode newHead = newTail.next;

        return newHead;
        
        
        
        
        }

        
}
