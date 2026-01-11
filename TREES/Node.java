package Trees;

//import treeProblems.Node;

public class Node {
    int data;
    Node left;
    Node right;
    public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
   
}

class binaryTree{
     public static void main(String[] args) {
        Node root=new Node(5);
        root.left=new Node(6);
        root.right=new Node(4);
        root.left.left=new Node(8);
        root.left.right=new Node(9);
        root.right.left=new Node(10);
        root.right.right=new Node(12);
        System.out.println("Root:"+root.data);
        System.out.println(root.left.data);
        System.out.println(root.right.data);
        System.out.println(root.left.left.data);
        System.out.println(root.left.right.data);
        System.out.println(root.right.left.data);
        System.out.println(root.right.right.data);
    }

}
