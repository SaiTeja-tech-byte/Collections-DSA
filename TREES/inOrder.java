package Trees;

public class inOrder {
    public static class Node {
    int data;
    Node left;
    Node right;
    public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
   
}

void inOrder(Node node){
    if(node==null){
         return;
    }
    System.out.println(node.data);
    inOrder(node.left);
    System.out.println(node.data);
    inOrder(node.right);
}

public static void main(String[] args) {
    inOrder Tree=new inOrder();
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);
        Tree.inOrder(root);

    }
}
