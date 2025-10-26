package rough;

public class search1 {
    
 static class Node{
        int data;
        Node next;
        Node(int data1 ){
            this.data=data1;
            this.next=null;
        }
    }
    static class linkedList{
    public static Node convertArr2LL(int arr[]){
        Node  head=new Node(arr[0]);
         Node mover=head;
         for (int i = 1; i < arr.length; i++) {
            Node temp=new Node(arr[i]);
            mover.next=temp;
            mover=temp;
         }
         return head;
    }
    //search
    static boolean search(Node head,int target){
        Node temp=head;
        while(temp!=null){
            if(temp.data==target){
                return true; 
                
            }
            temp=temp.next;
            
        }
        return false;
    }
    //deletionHead
    static Node deleteHead(Node head){
        if(head==null){
            return null;
        }
        head=head.next;
        return head;
    }
    //deleteTail
    static Node deleteTail(Node head){
        if(head==null||head.next==null){
            return null;
        }
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;

        return head;
    }

    //deleteAtKthPosition
 static Node deleteAtKthPosition(Node head,int k){
        if(head==null){
            return head;
        }
        if(head.data == k){ // ✅ safely handle if target is at head
        return head.next;
    }
        // if(k==1){
        //     return head.next;
        // }
        Node temp=head;
       // int cnt=0;
        Node prev=null;
        while(temp!=null){
           // cnt++;
            if(temp.data==k){
                prev.next=prev.next.next;
                break;
            }
            prev=temp;
            temp=temp.next;
        }


        return head;
    }

    public static void print(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
        System.out.println("null");
    }
}
    public static void main(String[] args) {
       int arr[]={1,2,3,4,5};
      int k=1;
       Node head=linkedList.convertArr2LL(arr);
       head=linkedList.deleteAtKthPosition(head,k);
       linkedList.print(head);










    //    int target=4;
    //    if(linkedList.search(head,target)){
    //     System.out.println("Found");
    //    }else{
    //     System.out.println("Not Found");
    //    }
        
    }
}


