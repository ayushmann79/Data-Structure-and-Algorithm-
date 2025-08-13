package DATASTR;
import java.util.LinkedList;
import java.util.Queue;
import java.util.*;
public class BinaryTree {
    
    static class Node{
        int data ;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

     static class BinaryTreeYT{
        static int idx = -1;
        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right =  buildTree(nodes);

            return newNode;
        }

    } 
    public static void preorder(Node root){
        if(root == null){
            return ;
        }
        System.out.println(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void inOrder(Node root){
        if(root == null){
            return ;
        }
        inOrder(root.left);
        System.out.println(root.data+" ");
        inOrder(root.right);
    }

    public static void postOrder(Node root){
        if(root == null){
            return ;
        }
        postOrder(root.left);
        postOrder(root.right);
        System.out.println(root.data+" ");
    }

    public static void levelOrder(Node root){
        if(root == null){
            return ;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()){
            Node currNode = q.remove();
            if(currNode == null){
                System.out.println();
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
                
            }else{
                System.out.println(currNode.data+" ");
                if(currNode.left!= null){
                    q.add(currNode.left);
                }
                if(currNode.right != null){
                    q.add(currNode.right);
                }
            }

        }
    }

    public static int countOfNode(Node root){
        if(root == null){
            return 0;
        }

        int leftNode = countOfNode(root.left);
        int rightNode = countOfNode(root.right);

        return leftNode + rightNode +1;
    }

    public static int sumOfNode(Node root){
        if(root == null){
            return 0;
        }

        int leftSum = countOfNode(root.left);
        int rightSum= countOfNode(root.right);

        return leftSum + rightSum + root.data;
    }

    public static int Height(Node root){
        if(root == null){
            return 0;
        }

        int leftHeight = Height(root.left);
        int rightHeight = Height(root.right);

        int myHeight = Math.max(leftHeight , rightHeight)+1;
        return myHeight;
    }

    public static int diameter(Node root){
        if(root==null){
            return 0;
        }

        int diam1 = diameter(root.left);
        int diam2 = diameter(root.right);
        int diam3 = Height(root.left)+Height(root.right)+1;

        return Math.max(diam3 , Math.max(diam1 , diam2));
    }

    public static void main(String args[]){
        int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTreeYT tree = new BinaryTreeYT();
        Node root = tree.buildTree(nodes);
         System.out.println(root.data); 
        //preorder(root);
      //  inOrder(root);
      //  postOrder(root);System.out.println("*************");
      //  levelOrder(root);
      /*   System.out.println(countOfNode(root));
        System.out.println(sumOfNode(root));
        System.out.println(Height(root));
        System.out.println(diameter(root)); */
    }
}
