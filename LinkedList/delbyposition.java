package LinkedList;

public class delbyposition {
	    public static void main(String[] args) {

	        Node head = new Node(10);
	        head.next = new Node(20);
	        head.next.next = new Node(30);
	        head.next.next.next = new Node(40);

	        int position = 2;

	        if (position == 0) {
	            head = head.next;
	        } else {
	            Node temp = head;
	            int index = 0;

	            while (temp != null && temp.next != null) {
	                if (index == position - 1) {
	                    temp.next = temp.next.next;
	                    break;
	                }
	                temp = temp.next;
	                index++;
	            }
	        }

	        Node temp = head;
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
