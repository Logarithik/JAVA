package LinkedList;

public class doublylist1 {
	public static void main(String[] args) {
		class Node{
			int data;
			Node prev;
			Node next;
			
			Node(int data){
				this.data=data;
			}
		}
		
		Node head=new Node(20);
		Node second=new Node(30);
		Node third=new Node(40);
		
		head.next=second;
		second.prev=head;
		second.next=third;
		third.prev=second;
		
		Node first=new Node(10);
		
		first.next=head;
		head.prev=first;
		head=first;
		
		Node temp=head;
		
		while(temp!=null){
			System.out.print(temp.data +" ");
			temp=temp.next;
		}
	}
	

}
