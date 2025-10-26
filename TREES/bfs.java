package TREES;
import java.util.*;


public class bfs {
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

static List<List<Integer>> levelOfOrder(Node root){
    Queue<Node> queue=new LinkedList<>();
    List<List<Integer>> wrapList=new LinkedList<>();
    if(root==null){
        return wrapList;
    }
    queue.offer(root);
    while(!queue.isEmpty()){
        int levelSize=queue.size();
        List<Integer>subList=new LinkedList<>();
        for(int i=0;i<levelSize;i++){
            Node current = queue.poll();   
            if(current.left!=null){
                queue.offer(current.left);
            }
             if(current.right!=null){
                queue.offer(current.right);
            }
            subList.add(current.data);
          
        }
          wrapList.add(subList);
    }
    return wrapList;
}

public static void main(String[] args) {
    //bfs =new bfs();
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);
    List<List<Integer>> result = levelOfOrder(root);
        System.out.println(result);

    }
}
