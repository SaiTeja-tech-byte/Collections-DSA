package Trees;

public class postOrder {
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

void postOrder(Node node){
    if(node==null){
         return;
    }
    postOrder(node.left);
    postOrder(node.right);
    System.out.println(node.data);
}

public static void main(String[] args) {
    postOrder Tree=new postOrder();
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);
        Tree.postOrder(root);

    }
}
