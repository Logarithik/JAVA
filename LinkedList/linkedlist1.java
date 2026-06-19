package LinkedList;

public class linkedlist1 {
	public static void main(String[] args) {
class node{
	int data;
	node next;
	
	node(int data){
		this.data=data;
	}
}

node head=new node(10);
head.next=new node(20);
head.next.next=new node(30);
head.next.next.next=new node(40);

node temp=head;

while(temp!=null) {
	System.out.print(temp.data +" ");
	temp=temp.next;
}
}
}
