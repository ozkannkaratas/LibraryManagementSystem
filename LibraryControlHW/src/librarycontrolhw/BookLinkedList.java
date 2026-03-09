package librarycontrolhw;

// This class implements a Doubly Linked List data structure.
// Unlike arrays, linked lists can grow and shrink dynamically as we add or remove elements.
// We use this to store the list of books that a member has borrowed.
// "Doubly" means each node has references to both the next AND previous nodes.
// This makes deletion faster because we can easily access both neighbors.
// This is a generic class so it can hold any type of data (Book, etc.)
public class BookLinkedList<T> {
    // This field points to the first node (head) of the linked list.
    // If the list is empty, head is null.
    // We start traversal from the head when we want to go through all elements.
    Node head = null;

    // This method adds a new element to the end of the linked list.
    // In library terms: when a member borrows a book, we add it to their borrowed
    // list.
    // We traverse to the end of the list and attach the new node there.
    public void add(T data) {
        // Create a new node with the data.
        Node newNode = new Node(data);
        if (head == null) {
            // If the list is empty, the new node becomes the head.
            // This is the first element being added.
            this.head = newNode;
            newNode = head;
        } else {
            // If the list already has elements, traverse to the end.
            Node temp = head;
            while (temp.next != null) {
                // Keep moving until we find the last node (where next is null).
                temp = temp.next;
            }
            // Now temp is the last node. Attach the new node after it.
            temp.next = newNode;
            // Set the new node's prev to point back to temp (doubly linked).
            newNode.prev = temp;

        }
    }

    // This method removes a specific element from the linked list.
    // In library terms: when a member returns a book, we remove it from their
    // borrowed list.
    // We search for the element and then update the pointers to skip over it.
    public void remove(T data) {
        if (head == null) {
            // List is empty, nothing to remove.
            System.out.println("[!] The list is empty.");
        } else {
            // Search for the node containing the data.
            Node temp = head;
            while (!temp.data.equals(data) && temp.data != null) {
                temp = temp.next;
            }
            if (temp == null) {
                // Reached the end without finding the data.
                System.out.println("[!] Book not found in the list.");
            } else if (temp == head) {
                // The node to remove is the head (first element).
                // Make the second node the new head.
                temp.prev = null;
                head = temp.next;
                System.out.println("[✓] Item removed.");

            } else if (temp.next == null) {
                // The node to remove is the last element (tail).
                // Just make the previous node's next point to null.
                temp.prev.next = null;
                System.out.println("[✓] Item removed.");

            } else {
                // The node to remove is somewhere in the middle.
                // Connect the previous node to the next node, skipping over temp.
                temp.next.prev = temp.prev;
                temp.prev.next = temp.next;
                System.out.println("[✓] Item removed.");

            }
        }
    }

    // This method prints all elements in the linked list.
    // In library terms: shows all books a member has currently borrowed.
    // We traverse from head to the end, printing each element.
    public void seeList() {
        if (head == null) {
            // List is empty.
            System.out.println("[i] No items in the list.");
        } else {
            Node<T> temp = head;
            // Traverse and print each element.
            while (temp.next != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
            // Print the last element (the while loop stops before printing it).
            System.out.println(temp.data);
        }
    }

    // This method searches for a book by its ID and returns it.
    // In library terms: find a specific book in the member's borrowed list.
    // We traverse the list and compare each book's ID with the target ID.
    // Returns the Book if found, null if not found.
    public Book getBook(int bookID) {
        if (head == null) {
            // List is empty, member hasn't borrowed any books.
            System.out.println("[i] You have not borrowed any books.");
            return null;
        } else {
            Node<Book> temp = head;
            // Traverse until we find the book with matching ID or reach the end.
            while (temp.data.getId() != bookID && temp.next != null) {
                temp = temp.next;
            }
            if (temp.data.getId() == bookID) {
                // Found the book, return it.
                return temp.data;
            } else {
                // Reached the end without finding the book.
                return null;
            }
        }

    }

}
