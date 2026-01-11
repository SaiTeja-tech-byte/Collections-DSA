package treePackages;


class Node{
    int data;
    Node left,right;
    public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
}
public class maxPath1{
       int Max = Integer.MIN_VALUE;
    public int maxPath1(Node root){
        maxDepth1(root);
        return Max;
    }

    public int maxDepth1(Node root){
          if(root==null)return 0;
          int lh=Math.max(0,maxDepth1(root.left));
          int rh=Math.max(0,maxDepth1(root.right));
          Max=Math.max(Max,lh+rh+root.data);
        
          return root.data+Math.max(lh,rh);
    }
    public static void main(String[] args) {
         Node root = new Node(1);
         root.left=new Node(2);
          root.right=new Node(3);
         root.left.left=new Node(4);
          root.left.right=new Node(5);
           root.right.right=new Node(3);

         maxPath tree = new maxPath();

          //int depth = tree.maxDepth1(root);
          int maxpath= tree.maxPath1(root);

         // System.out.println("Maximum Depth:"+depth);
            System.out.println("MaxPath of Tree: " + maxpath);
    }
    
}