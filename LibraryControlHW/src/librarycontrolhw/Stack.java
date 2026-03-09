package librarycontrolhw;

// This class implements a Stack data structure using linked list.
// Stack follows LIFO (Last In First Out) principle - the last element added is the first to be removed.
// In our library system, we use this for the UNDO feature.
// Every action (add book, add member, borrow book) is pushed onto the stack.
// When user wants to undo, we pop the last action and reverse it.
// This is a generic class so it can hold any type of data (String, etc.)
public class Stack<T> {

    // This field points to the top of the stack.
    // The top is where we add (push) and remove (pop) elements.
    // If the stack is empty, top is null.
    // The most recently added element is always at the top.
    private Node<T> top;

    // This field keeps track of how many elements are currently in the stack.
    // We increment it when we push, decrement it when we pop.
    // Useful for checking if the stack is empty or how many undo actions are
    // available.
    private int size;

    // This method adds a new element to the top of the stack.
    // In library terms: we record an action so we can undo it later.
    // The new element becomes the new top, and its next points to the old top.
    // Example: After adding a book, we push "ADD_BOOK: 123" onto the stack.
    public void push(T data) {
        // Create a new node with the data.
        Node<T> newNode = new Node<>(data);
        // Make the new node point to the current top.
        newNode.next = top;
        // Update top to be the new node.
        top = newNode;
        size++;
    }

    // This method removes and returns the element at the top of the stack.
    // In library terms: we get the last action and remove it so we can undo it.
    // Returns null if the stack is empty.
    // Example: If last action was "ADD_BOOK: 123", we pop it and reverse the add.
    public T pop() {
        if (isEmpty()) {
            // Stack is empty, nothing to pop.
            return null;
        }
        // Save the data from the top node before removing it.
        T data = top.data;
        // Move top to the next node (which was previously second from top).
        top = top.next;
        size--;
        return data;
    }

    // This method checks if the stack is empty.
    // Returns true if there are no elements in the stack.
    // We use this to check if there are any actions that can be undone.
    public boolean isEmpty() {
        return top == null;
    }

    // This method prints all elements in the stack from top to bottom.
    // We use this to see the history of all actions that can be undone.
    // The topmost element (most recent action) is printed first.
    public void printStack() {
        if (isEmpty()) {
            System.out.println("[i] Stack is empty.");
            return;
        }
        Node<T> current = top;
        System.out.println("--- Undo Stack (LIFO) ---");
        // Traverse through all nodes and print their data.
        while (current != null) {
            System.out.println(" <- " + current.data);
            current = current.next;
        }
        System.out.println("------------");
    }
}
