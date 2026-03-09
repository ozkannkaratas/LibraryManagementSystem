package librarycontrolhw;

// This class implements a Queue data structure using linked list.
// Queue follows FIFO (First In First Out) principle - the first element added is the first to be removed.
// In our library system, we use this for the book waitlist.
// When a book is unavailable, members who want it join the queue and wait their turn.
// This is a generic class so it can hold any type of data (Member, Book, etc.)
public class Queue<T> {

    // This inner class represents a node in the queue.
    // Each node holds data and a reference to the next node in the queue.
    private class QueueNode {
        // This field stores the actual data in this queue node.
        // In our case, it's usually a Member object who is waiting for a book.
        T data;

        // This field points to the next node in the queue.
        // If this is the last node (rear), next will be null.
        // We use this to traverse from front to rear.
        QueueNode next;

        // This constructor creates a new queue node with the given data.
        // When we add someone to the queue (enqueue), we create a node with this
        // constructor.
        public QueueNode(T data) {
            this.data = data;
            this.next = null;
        }
    }

    // This field points to the front (head) of the queue.
    // The front is where we remove elements from (dequeue operation).
    // When someone returns a book, the member at the front gets it first.
    // If the queue is empty, front is null.
    private QueueNode front;

    // This field points to the rear (tail) of the queue.
    // The rear is where we add new elements (enqueue operation).
    // When a new member wants to wait for a book, they join at the rear.
    // If the queue is empty, rear is null.
    private QueueNode rear;

    // This field keeps track of how many elements are currently in the queue.
    // We increment it when we enqueue, decrement it when we dequeue.
    // Currently not actively used, but useful for checking queue size.
    private int size;

    // This constructor creates an empty queue.
    // Initially, front and rear are null because there are no elements.
    // Size starts at 0.
    public Queue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    // This method adds a new element to the rear (end) of the queue.
    // In library terms: a member joins the waitlist for a book.
    // The new member will be served after everyone who was already waiting.
    public void enqueue(T data) {
        QueueNode newNode = new QueueNode(data);
        if (rear == null) {
            // If the queue is empty, the new node becomes both front and rear.
            // This means it's the only element in the queue.
            front = newNode;
            rear = newNode;
        } else {
            // If the queue already has elements, add the new node at the rear.
            // Update the current rear's next to point to the new node.
            // Then update rear to be the new node.
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    // This method removes and returns the element at the front of the queue.
    // In library terms: the first waiting member gets the book and leaves the
    // queue.
    // Returns null if the queue is empty.
    public T dequeue() {
        if (front == null) {
            // Queue is empty, nothing to remove.
            return null;
        }
        // Save the data from the front node before removing it.
        T removedData = front.data;
        // Move front to the next node in line.
        front = front.next;
        if (front == null) {
            // If front becomes null, the queue is now empty.
            // So rear should also be null.
            rear = null;
        }
        size--;
        return removedData;
    }

    // This method returns the element at the front without removing it.
    // We use this to see who is first in line without actually serving them.
    // Returns null if the queue is empty.
    public T peek() {
        if (front == null) {
            return null;
        }
        return front.data;
    }

    // This method prints all elements in the queue from front to rear.
    // We use this to display the entire waitlist for a book.
    // Format: [Front] Member1 -> Member2 -> Member3 [End]
    public void printQueue() {
        QueueNode current = front;
        if (current == null) {
            // Queue is empty, show appropriate message.
            System.out.println("  [i] Waitlist is empty.");
            return;
        }
        System.out.print("  Waitlist: [Front] ");
        // Traverse through all nodes and print their data.
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println(" [End]");
    }

}
