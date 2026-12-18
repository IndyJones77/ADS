package linked_list;

class DCLinkedList {

    private Node tail;
    private int size;

    private class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public void addAtBeginning(int data) {
        Node newNode = new Node(data);

        if (tail == null) {
            tail = newNode;
            tail.next = tail;
            tail.prev = tail;
        } else {
            newNode.next = tail.next;
            newNode.prev = tail;
            tail.next.prev = newNode;
            tail.next = newNode;
        }

        size++;
    }

    public void addAtEnd(int data) {
        addAtBeginning(data);
        tail = tail.next;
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
        newNode.prev = temp;
        temp.next.prev = newNode;
        temp.next = newNode;

        size++;
    }

    public void deleteAtBeginning() {
        if (tail == null) {
            return;
        }

        if (tail.next == tail) {
            tail = null;
        } else {
            tail.next = tail.next.next;
            tail.next.prev = tail;
        }

        size--;
    }

    public void deleteAtEnd() {
        if (tail == null) {
            return;
        }

        if (tail.next == tail) {
            tail = null;
        } else {
            tail.prev.next = tail.next;
            tail.next.prev = tail.prev;
            tail = tail.prev;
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

        Node targetNode = temp.next;

        temp.next = targetNode.next;
        targetNode.next.prev = temp;

        size--;
    }

    public void deleteByValue(int value) {
        int index = search(value);

        if (index != -1) {
            deleteAtPosition(index);
        }
    }

    public int search(int value) {
        if (tail == null) {
            return -1;
        }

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
        Node current = head;
        Node next = null;

        do {
            next = current.next;
            current.next = current.prev;
            current.prev = next;
            current = next;

        } while (current != head);

        tail = head;
    }

    public void sort() {
        if (tail == null) {
            return;
        }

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

    public void forwardTraversal() {
        if (tail == null) {
            System.out.println("List is empty!");
            return;
        }

        Node temp = tail.next;

        System.out.print("Head -> ");

        do {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;

        } while (temp != tail.next);

        System.out.println("(Back to Head)");
    }

    public void backwardTraversal() {
        if (tail == null) {
            System.out.println("List is empty!");
            return;
        }

        Node temp = tail;

        System.out.print("Tail -> ");

        do {
            System.out.print(temp.data + " <-> ");
            temp = temp.prev;

        } while (temp != tail);

        System.out.println("(Back to Tail)");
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
}

public class CircularDoublyLinkedList {

    public static void main(String[] args) {

        DCLinkedList list = new DCLinkedList();

        list.addAtEnd(30);
        list.addAtEnd(10);
        list.addAtEnd(40);
        list.addAtEnd(20);

        list.forwardTraversal();
        list.backwardTraversal();

        list.addAtBeginning(50);
        list.forwardTraversal();

        list.addAtPosition(25, 2);
        list.forwardTraversal();

        list.deleteAtBeginning();
        list.forwardTraversal();

        list.deleteAtEnd();
        list.forwardTraversal();

        list.deleteAtPosition(1);
        list.forwardTraversal();

        System.out.println("Index of 40: " + list.search(40));

        list.deleteByValue(40);
        list.forwardTraversal();

        System.out.println("After reversing:");
        list.reverseLinkedList();
        list.forwardTraversal();
        list.backwardTraversal();

        System.out.println("After sorting:");
        list.sort();
        list.forwardTraversal();

        System.out.println("Size: " + list.getSize());
        System.out.println("Head: " + list.getHead());
        System.out.println("Tail: " + list.getTail());
    }
}