package LinkedList;

public class delbyvalue {
	    public static void main(String[] args) {

	        Node head = new Node(10);
	        head.next = new Node(20);
	        head.next.next = new Node(30);
	        head.next.next.next = new Node(40);

	        int value = 30;

	        if (head != null && head.data == value) {
	            head = head.next;
	        } else {
	            Node temp = head;

	            while (temp != null && temp.next != null) {
	                if (temp.next.data == value) {
	                    temp.next = temp.next.next;
	                    break;
	                }
	                temp = temp.next;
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
