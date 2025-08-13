package DATASTR;
import java.util.*;
public class Queue {
    static class QueueY{
    static int arr[];
    static int size;
    static int rear = -1;
    static int front = -1; 
    
    QueueY(int n){
        arr = new int[n];
        this.size = n;
    }
    public static boolean isEmpty(){
        return rear == -1 && front ==-1;
    }
    public static boolean isFull(){
        return (rear+1) % size == front;
    }

    public static void add(int data){
        /* if(rear == size-1){
            System.out.println("Full Queue");
            return ;
        } */
        if(isFull()){
            System.out.println("Full Queue");
            return ;
        }
        rear = (rear+1) %size ;


       // rear ++;
        arr[rear] = data;
    }
    public static int remove(){
        if(isEmpty()){
            System.out.println("empty queue");
            return -1;
        }

        int front = arr[0];
        for(int i = 0 ; i<rear ; i++){
            arr[i] = arr[i+1];
        }
        rear--;
        return front ;
    }

    public static int peek(){
        if(isEmpty()){
            System.out.println("empty queue");
            return -1;
        }

        return arr[0];
        
         
    }
}
    public static void main(String[] args){
        QueueY q = new QueueY(5);
        q.add(1);
        q.add(2);
        q.add(3);

         
            while(!q.isEmpty()){
                System.out.print(q.peek()+" ");
                q.remove();
            }
        }
    }

     
