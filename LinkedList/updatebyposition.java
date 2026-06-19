package LinkedList;

public class updatebyposition {
	    public static void main(String[] args) {

	        Node head = new Node(10);
	        head.next = new Node(20);
	        head.next.next = new Node(30);
	        head.next.next.next = new Node(40);

	        int position = 2;
	        int newValue = 35;

	        Node temp = head;
	        int index = 0;

	        while (temp != null) {
	            if (index == position) {
	                temp.data = newValue;
	                break;
	            }
	            temp = temp.next;
	            index++;
	        }

	        temp = head;
	        while (temp != null) {
	            System.out.print(temp.data + " ");
	            temp = temp.next;
	        }
	    }
	}

	class Node {
	    int data;
	    Node next;

	    Node(int data) {
	        this.data = data;
	        this.next = null;
	    }
}
