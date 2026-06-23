class Node{
    int data;
    Node next;
    public Node(int data){
        this.data = data;
        this.next = null;
    }
}
class Linkedlist{
    Node head=null;
    //Insertion operations
    //1.insertion at for the first time
    public void addFirst(int data){
    Node node=new Node(data);
    if(head==null){
        head=node;
        return;     
    }
    //insertion at beginning
    node.next=head;
    head=node;
}
//2.Insertion at last
public void addLast(int data){
    Node node=new Node(data);
    //when the linked list is empty
    if(head==null){
        head=node;
        return;
    }
    Node temp=head;
    //when linked list contain elements
    while(temp.next!=null){
        temp=temp.next;

    }
    temp.next=node;   
}
//3. Insertion at specified location
public void addSpecify(int data,int pos){
    Node node=new Node(data);
    Node temp=head;    
    while(pos>2){
        temp=temp.next;
        pos--;
    }
    node.next=temp.next;
    temp.next=node;
}
//Deletion
//1.delete node at beginning
public void deleteFirst(){
    if(head==null){
        System.out.println("Linked list empty you cannot delete");
        return;
    }
    if(head.next==null){
    head=null;
    return;
    }
    head=head.next;
}
public void deletelast(){
    if(head==null){
      System.out.println("Linked list empty you cannot delete");
        return;  
    }
    if(head.next==null){
    head=null;
    return;
    }
    Node temp=head;
    while(temp.next.next!=null)//this condition is for  second last node
    {
        temp=temp.next;
    }
    temp.next=null;

}
public void deletepos(int pos)//for this approach we need two pointers current and previous
{
    Node prev=null;
    Node curr=head;
    while(pos>1){
        prev=curr;
        curr=curr.next;
        pos--;
    }
    prev.next=curr.next;
    curr.next=null;
}
public void display()//to print the values in the linked list
{
    Node temp=head;
    while(temp!=null){
        System.out.print(temp.data+"->");
        temp=temp.next;
    }
    System.out.print("null");
    System.out.println();

}
}
public class Linkedlistexample {
public static void main(String[] args){
Linkedlist ll=new Linkedlist();
ll.addFirst(40);
ll.addFirst(60);
ll.addFirst(80);
ll.addLast(55);
ll.addLast(30);
ll.addSpecify(70, 2);
ll.display();

// ll.deleteFirst();
// ll.display();
// ll.deletelast();
// ll.display();
// ll.deletepos(2);
// ll.display();
}    
}
