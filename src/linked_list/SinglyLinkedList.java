package linked_list;

class Node {
	int data;
	Node next;
	public Node(int data) {
		super();
		this.data = data;
		this.next = null;
	}
}

class LinkedList {
	Node head;
	int size;
	
	public void insertAtEnd(int data) {
		Node newNode = new Node(data);
		
		if (head == null) {
			head=newNode;
			size++;
			return;
		}
		
		Node temp=head;
		
		while(temp.next!=null) {
			temp=temp.next;
		}
		temp.next=newNode;
		newNode.next=null;
		size++;
	}
	
	public void insertAtBeginning(int data) {
		Node newNode = new Node(data);
		
		if (head == null) {
			head=newNode;
			size++;
			return;
		}
		
		newNode.next=head;
		head=newNode;
		size++;
	}
	
	public void insertAtPosition(int data, int position) {
		Node newNode = new Node(data);
		
		if(position<0 || position>size) System.out.println("Invalid position");
		if(position==0) {
			insertAtBeginning(data);
			return;
		}
		
		Node temp=head;
		
	    for(int i=0; i<position-1; i++) {
	    	temp=temp.next;
	    }
	    
	    newNode.next = temp.next;
	    temp.next=newNode;
	    size++;
	}
	
	public void deleteFromBeginning() {
		if(head==null) {
			return;
		}
		
		head=head.next;
		size--;
	}
	
	public void deleteFromEnd() {
		if(head==null) {
			return;
		}
		
		Node temp=head;
		while(temp.next.next!=null) {
			temp=temp.next;
		}
		
		temp.next=null;
		size--;
	}
	
	public void deleteAtPosition(int position) {
		if(position<0 || position>size) System.out.println("Invalid position");
		if(position==0) {
			deleteFromBeginning();
			return;
		}
		
		Node temp=head;
		for(int i=0; i<position-1; i++) {
	    	temp=temp.next;
	    }
		temp.next=temp.next.next;
		size--;
	}
	
	public void deleteByValue(int value) {
		int index = search(value);
		deleteAtPosition(index);
	}

	public int search(int value) {
		int count=0;
		Node temp=head;
		while(temp!=null) {
			if(temp.data==value) {
				return count;
			}
			temp=temp.next;
			count++;
		}
		return -1;
	}
	
	public void reverseLinkedList() {
		if (head==null || head.next==null) {
			return;
		}
		
		Node prev=null;
		Node current=head;
		Node next = null;
		
		while(current!=null) {
			next=current.next;
			current.next=prev;
			prev=current;
			current=next;
		}
		
		head = prev;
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
	
	public void display() {
		Node temp=head;
		System.out.print("Head -> ");
		while(temp!=null) {
			System.out.print(temp.data+" -> ");
			temp=temp.next;
		}
		System.out.println(" null");
	}
}

public class SinglyLinkedList {
	public static void main(String[] args) {
		LinkedList llist = new LinkedList();
		
		llist.insertAtEnd(3);
		llist.insertAtEnd(5);
		llist.insertAtEnd(8);
		llist.insertAtEnd(6);
		llist.insertAtEnd(4);
		llist.insertAtBeginning(7);
		llist.insertAtPosition(25, 2);
		
		System.out.println(llist.search(25));
		
		llist.display();
		
		llist.reverseLinkedList();

		llist.display();
		
		llist.sort();
		
		llist.display();
	}
}
