package queues;

class CQueue {
	int[] array;

	int front, rear, maxSize, count;

	public CQueue(int size) {
		maxSize = size;
		array = new int[maxSize];
		front = 0;
		rear = -1;
		count = 0;
	}

	public void enqueue(int element) {
		if (isFull()) {
			System.out.println("Queue Overflow");
			return;
		}

		rear = (rear + 1) % maxSize;
		array[rear] = element;
		count++;
	}

	public int dequeue() {
		if (isEmpty()) {
			System.out.println("Queue underflow");
			return -1;
		}
		int element = array[front];
		front = (front + 1) % maxSize;
		count--;
		return element;
	}

	boolean isEmpty() {
		return count == 0;
	}

	boolean isFull() {
		return count == maxSize;
	}
	
	public int peek() {
    	return array[front];
    }

	public void display() {
		if (isEmpty()) {
			System.out.println("Circular Queue is empty!");
			return;
		}

		int i = front;
		int currentCount = 0;

		while (currentCount < count) {
			System.out.println(array[i] + " ");
			i = (i + 1) % maxSize;
			currentCount++;
		}
		System.out.println();
	}
}

public class CircularQueue {
	public static void main(String[] args) {
        CQueue queue = new CQueue(5);
        
        // Adding elements
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        
        queue.display();  // Output: Queue: 10 20 30 40 50
        
        // Trying to add to a full queue
        queue.enqueue(60);  // Output: Queue Overflow!
        
        // Removing elements
        queue.dequeue();  // Output: 10 removed from queue
        queue.dequeue();  // Output: 20 removed from queue
        
        queue.display();  // Output: Queue: 30 40 50
    }
}
