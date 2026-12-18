package linked_list;

class DLinkedList {
	Node head;
	Node tail;
	int size;

	class Node {
		int data;
		Node next;
		Node prev;

		Node(int data) {
			this.data = data;
			this.next = null;
			this.prev = null;
		}
	}

	public void forwardTraversal() {
		if (head == null) {
			System.out.println("No element in the list1");
			return;
		}
		Node temp = head;
		System.out.print("HEAD->");
		while (temp != null) {
			System.out.print(temp.data + "<->");
			temp = temp.next;
		}
		System.out.print("->NULL");
	}

	public void backwardTraversal() {
		if (head == null) {
			System.out.println("No element in the list1");
			return;
		}

		Node temp = tail;
		System.out.print("Null<-");
		while (temp != null) {
			System.out.print(temp.data + "<->");

			temp = temp.prev;
		}
		System.out.print("<-HEAD");
	}

	public void addAtBeginning(int data) {
		Node newNode = new Node(data);

		size++;
		if (head == null) {
			head = tail = newNode;
			return;
		}

		newNode.next = head;
		head.prev = newNode;
		head = newNode;
	}

	public void addAtEnd(int data) {
		Node newNode = new Node(data);

		size++;
		if (head == null) {
			head = tail = newNode;
			return;
		}

		tail.next = newNode;
		newNode.prev = tail;
		tail = newNode;
	}

	public void addAtPosition(int data, int position) {
		if (position == 0) {
			addAtBeginning(data);
			return;
		}
		Node temp = head;
		for (int i = 0; i < position - 1; i++) {
			temp = temp.next;
		}

		if (temp == tail) {
			addAtEnd(data);
			return;
		}

		size++;
		Node newNode = new Node(data);
		newNode.next = temp.next;
		newNode.prev = temp;
		temp.next.prev = newNode;
		temp.next = newNode;
	}

	public void deleteAtBeginning() {
		if (head == null) {
			System.out.println("DLL is empty");
			return;
		}

		size--;
		if (head == tail) {
			head = tail = null;
			return;
		}

		Node temp = head;

		head = head.next;
		head.prev = null;
		temp.next = null;
	}

	public void deleteAtEnd() {
		if (tail == null) {
			System.out.println("DLL is empty");
			return;
		}
		size--;

		if (head == tail) {
			head = tail = null;
			return;
		}

		tail = tail.prev;
		tail.next = null;
	}

	public void deleteByPosition(int position) {
		if (position == 0) {
			deleteAtBeginning();
			return;
		}

		Node temp = head;
		for (int i = 0; i < position - 1; i++) {
			temp = temp.next;
		}

		if (temp.next == tail) {
			deleteAtEnd();
			return;
		}

		size--;

		Node targetNode = temp.next;
		temp.next = targetNode.next;
		targetNode.next.prev = temp;
		targetNode.next = null;
		targetNode.prev = null;
	}

	public int getSize() {
		return size;
	}
	
	/*
	 * Newly Added methods
	 */
	
	public void deleteByValue(int value) {
	    int index = search(value);
	    if (index != -1)
	        deleteByPosition(index);
	}
	
	public int search(int value) {
	    int count = 0;
	    Node temp = head;

	    while (temp != null) {
	        if (temp.data == value) {
	            return count;
	        }
	        temp = temp.next;
	        count++;
	    }

	    return -1;
	}
	
	public void reverseLinkedList() {
	    if (head == null || head == tail) {
	        return;
	    }

	    Node current = head;
	    Node next = null;

	    while (current != null) {
	        next = current.next;
	        current.next = current.prev;
	        current.prev = next;
	        current = next;
	    }

	    Node temp = head;
	    head = tail;
	    tail = temp;
	}
	
	public void sort() {
	    for (Node i = head; i != null; i = i.next) {
	        for (Node j = i.next; j != null; j = j.next) {
	            if (i.data > j.data) {
	                int temp = i.data;
	                i.data = j.data;
	                j.data = temp;
	            }
	        }
	    }
	}
}

public class DoublyLinkedList {

	public static void main(String[] args) {
		DLinkedList dll = new DLinkedList();

		dll.addAtEnd(10);
		dll.addAtEnd(20);
		dll.addAtEnd(30);
		dll.addAtEnd(40);

		dll.forwardTraversal();

		dll.backwardTraversal();

		System.out.println("After adding 8000 at beginning...");
		dll.addAtBeginning(8000);
		dll.forwardTraversal();

		// 8000->10->10000->20->30->40
		dll.addAtPosition(10000, 2);
		dll.forwardTraversal();

		dll.addAtPosition(5000000, 5);
		dll.forwardTraversal();
		// 8000->10->10000->20->30->5000000->40

		dll.addAtPosition(7000000, 7);
		dll.forwardTraversal();

		dll.deleteByPosition(7);
		dll.forwardTraversal();
		dll.backwardTraversal();
	}

}
