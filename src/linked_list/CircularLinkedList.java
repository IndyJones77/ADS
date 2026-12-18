package linked_list;

class CLinkedList {
	private class Node {
		int data;
		Node next;

		public Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	private Node tail;
	private int size;

	public void addAtBeginning(int data) {
		Node newNode = new Node(data);

		if (tail == null) {
			tail = newNode;
			tail.next = tail;
		} else {
			newNode.next = tail.next;
			tail.next = newNode;
		}

		size++;
	}

	public void addAtEnd(int data) {
		Node newNode = new Node(data);

		if (tail == null) {
			tail = newNode;
			tail.next = tail;
		} else {
			newNode.next = tail.next;
			tail.next = newNode;
			tail = newNode;
		}

		size++;
	}

	public void addAtPosition(int data, int position) {
		if (position == 0) {
			addAtBeginning(data);
			return;
		}

		if (position == size) {
			addAtEnd(data);
			return;
		}

		Node newNode = new Node(data);
		Node temp = tail.next;

		for (int i = 0; i < position - 1; i++) {
			temp = temp.next;
		}

		newNode.next = temp.next;
		temp.next = newNode;
		size++;
	}

	public void deleteAtBeginning() {
		if (tail == null) {
			System.out.println("List is empty!");
			return;
		}

		if (tail.next == tail) {
			tail = null;
		} else {
			tail.next = tail.next.next;
		}

		size--;
	}

	public void deleteAtEnd() {
		if (tail == null) {
			System.out.println("List is empty!");
			return;
		}

		if (tail.next == tail) {
			tail = null;
		} else {
			Node temp = tail.next;

			while (temp.next != tail) {
				temp = temp.next;
			}

			temp.next = tail.next;
			tail = temp;
		}

		size--;
	}

	public void deleteAtPosition(int position) {
		if (position == 0) {
			deleteAtBeginning();
			return;
		}

		if (position == size - 1) {
			deleteAtEnd();
			return;
		}

		Node temp = tail.next;

		for (int i = 0; i < position - 1; i++) {
			temp = temp.next;
		}

		temp.next = temp.next.next;
		size--;
	}

	public void display() {
		if (tail == null) {
			System.out.println("List is empty!");
			return;
		}

		Node temp = tail.next;

		System.out.print("Head -> ");
		do {
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		} while (temp != tail.next);

		System.out.println("(Back to Head)");
	}

	public int getSize() {
		return size;
	}

	public int getHead() {
		if (tail == null) {
			throw new IllegalStateException("List is empty!");
		}

		return tail.next.data;
	}

	public int getTail() {
		if (tail == null) {
			throw new IllegalStateException("List is empty!");
		}

		return tail.data;
	}
	
	/*
	 * Newly added methods
	 */
	
	public void deleteByValue(int value) {
	    int index = search(value);
	    if (index != -1)
	        deleteAtPosition(index);
	}
	
	public int search(int value) {
	    if (tail == null)
	        return -1;

	    int count = 0;
	    Node temp = tail.next;

	    do {
	        if (temp.data == value) {
	            return count;
	        }
	        temp = temp.next;
	        count++;
	    } while (temp != tail.next);

	    return -1;
	}
	
	public void reverseLinkedList() {
	    if (tail == null || tail.next == tail) {
	        return;
	    }

	    Node head = tail.next;
	    Node prev = tail;
	    Node current = head;
	    Node next = null;

	    do {
	        next = current.next;
	        current.next = prev;
	        prev = current;
	        current = next;
	    } while (current != head);

	    tail = head;
	}
	
	public void sort() {
	    if (tail == null)
	        return;

	    Node head = tail.next;

	    for (Node i = head; i != tail; i = i.next) {
	        for (Node j = i.next; j != head; j = j.next) {
	            if (i.data > j.data) {
	                int temp = i.data;
	                i.data = j.data;
	                j.data = temp;
	            }
	        }
	    }
	}
}

public class CircularLinkedList {

	public static void main(String[] args) {
		CLinkedList list = new CLinkedList();

		list.addAtEnd(10);
		list.addAtEnd(20);
		list.addAtEnd(30);
		list.addAtEnd(40);

		System.out.println("Circular Linked List:");
		list.display();

		System.out.println("Size: " + list.getSize());
		System.out.println("Head: " + list.getHead());
		System.out.println("Tail: " + list.getTail());

		System.out.println("\nAdding 5 at beginning:");
		list.addAtBeginning(5);
		list.display();

		System.out.println("\nAdding 50 at end:");
		list.addAtEnd(50);
		list.display();

		System.out.println("\nDeleting from beginning:");
		list.deleteAtBeginning();
		list.display();

		System.out.println("\nDeleting from end:");
		list.deleteAtEnd();
		list.display();

		System.out.println("Final Size: " + list.getSize());
	}

}
