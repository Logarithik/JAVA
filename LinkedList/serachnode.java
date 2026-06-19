package LinkedList;

public class serachnode {
	    public static void main(String[] args) {

	        Node head = new Node(10);
	        head.next = new Node(20);
	        head.next.next = new Node(30);
	        head.next.next.next = new Node(40);

	        int value = 30;

	        Node temp = head;
	        int index = 0;
	        int result = -1;

	        while (temp != null) {
	            if (temp.data == value) {
	                result = index;
	                break;
	            }
	            temp = temp.next;
	            index++;
	        }

	        System.out.println(result);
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
