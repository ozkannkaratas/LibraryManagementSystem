package librarycontrolhw;

// This class represents a Node structure that is used in LinkedList and Stack data structures.
// A node is a basic building block that holds data and references to other nodes.
// This is a generic class so it can hold any type of data (Book, Member, String, etc.)
public class Node<T> {
    // This field stores the actual data/value that the node carries.
    // It can be any type like Book, Member, or String depending on how the Node is
    // used.
    // For example, in BookLinkedList it stores Book objects, in Stack it stores
    // String messages.
    T data;

    // This field points to the next node in the list.
    // If this is the last node in the list, next will be null.
    // We use this to traverse the list from beginning to end.
    Node<T> next;

    // This field points to the previous node in the list.
    // If this is the first node in the list, prev will be null.
    // We use this for doubly linked list operations to traverse backwards.
    // This allows us to remove nodes more efficiently.
    Node<T> prev;

    // This constructor creates a new node with the given data.
    // When we create a node, we pass the data it should hold.
    // The next and prev references are initially null.
    public Node(T data) {
        this.data = data;
    }

}
