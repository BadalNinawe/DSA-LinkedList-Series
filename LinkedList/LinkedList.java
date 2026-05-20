public class LinkedList{
  // create a node class
  public static int size;
  public static class Node{
    int data;
    Node next;
    public Node(int data){
      this.data=data;
      this.next=null;
    }
  }
  // create head and tail nodes
  public static Node head;
  public static Node tail;

  // add first node to the linked list
  public static void  addFirst(int data){
    Node newNode=new Node(data);
    size++;
    if(head==null){
      head=tail=newNode;
      return;
    }
    newNode.next=head;
    head=newNode;
    
  }

  // add last node to the linked list
  public static void addLast(int data){
    
    Node newNode=new Node(data);
    size++;
    if(head==null){
      tail=head=newNode;
      return;
    }
    tail.next=newNode;
  
    tail=newNode;
      
  }
  
  // print the linked list
  public static void printList(){
    Node temp=head;
    while(temp!=null){
      System.out.print(temp.data + "->");
      temp=temp.next;
    }
    System.out.println("null");
  }

  // add node at specific index
  public static void addAtIndex(int index,int data){
    Node newNode=new Node(data);
    size++;
    int i=0;
    if(index==0){
      addFirst(data);
      return;
    }
    Node temp=head;
    Node prev=null;
    while(index>i){
      prev=temp;  
      temp=temp.next;
      i++;
    }
    System.out.println(prev.data);
    System.out.println(temp.data);
    
    newNode.next=temp;
    prev.next=newNode;
    // size++;
  }
  
  // removeFirst node from the linked list
  public static void removeFirst(){
    if(head==null){
      System.out.println("LinkedList is Empty");
      return;
    }
    head=head.next;
    size--;
  }
  
  //  removeLast node from the linked list
  public static void removeLast(){
    if(size==0){
      System.out.println("LinkedList is Empty");
      return ;
    }else if(size==1){
      head=tail=null;
      size--;
      return;
    }
    Node temp=head;
    // Node prev=null;
    // while(temp.next!=null){
    //   prev=temp;
    //   temp=temp.next;
    // }
    // prev.next=null;
    for(int i=0;i<size-2;i++){
      temp=temp.next;
    }
    temp.next=null;
   tail=temp;
    size--;
  }
  
  // search Node in linked list
  public static int iterativeSearch(int key){
    int i=0;
    Node temp=head;
    while(temp!=null){
      
      if(temp.data==key){
        return i;
      }
      temp=temp.next;
      i++;

    }
    return -1;
  }

  // search a tree in linked list using recursion
  public static int helper(Node head,int key){
    if(head==null){
      return -1;
    }
    
    if(head.data==key){
      return 0;
    }

    int idx=helper(head.next,key);

    if(idx==-1){
      return -1;
    }
  
    return idx+1;
  }
  public static int recursionSearch(int key){
    return helper(head,key);
  }
  
  // reverse a linked list
  public static void main(String args[]){
    // create a linked list
    LinkedList ll=new LinkedList();
    ll.addFirst(3);
    ll.addFirst(2);
    ll.addFirst(1);
    ll.addFirst(5);
    ll.addFirst(4);
    // ll.printList();
    // ll.addAtIndex(1,9);
    // ll.printList();
    // ll.removeFirst();
    // ll.removeLast();
    ll.printList();
    
    System.out.println("size:" +size);
    System.out.println("index of 90 :"+iterativeSearch(90));
    System.out.println("index at 2:"+recursionSearch(2));
  }
}