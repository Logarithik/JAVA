package LinkedList;

public class updatebyvalue {
	    public static void main(String[] args) {

	        Node head = new Node(10);
	        head.next = new Node(20);
	        head.next.next = new Node(30);
	        head.next.next.next = new Node(40);

	        int oldValue = 30;
	        int newValue = 35;

	        Node temp = head;

	        while (temp != null) {
	            if (temp.data == oldValue) {
	                temp.data = newValue;
	                break;
	            }
	            temp = temp.next;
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

