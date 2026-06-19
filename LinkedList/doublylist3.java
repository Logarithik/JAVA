package LinkedList;

public class doublylist3 {
	    public static void main(String[] args) {

	        class Node {
	            int data;
	            Node prev;
	            Node next;

	            Node(int data) {
	                this.data = data;
	            }
	        }

	        Node head = new Node(10);
	        Node second = new Node(20);
	        Node third = new Node(30);

	        head.next = second;
	        second.prev = head;
	        second.next = third;
	        third.prev = second;

	        // Delete last node
	        Node temp = head;

	        while (temp.next != null) {
	            temp = temp.next;
	        }

	        temp.prev.next = null;

	        temp = head;

	        while (temp != null) {
	            System.out.print(temp.data + " ");
	            temp = temp.next;
	        }
	    }
	
}
