package librarycontrolhw;

import java.util.ArrayList;

// This class implements a Max Heap data structure using ArrayList.
// A heap is a complete binary tree where parent is always greater than children (max heap).
// We use this to find the most popular books in the library.
// The book with the highest borrow count is always at the top of the heap.
// Heap operations are efficient: add and remove both take O(log n) time.
public class BookHeap {

    // This field stores the heap elements in an ArrayList.
    // We use ArrayList instead of array because it can grow dynamically.
    // The element at index 0 is always the root (maximum element).
    // For any element at index i:
    // - Parent is at index: (i-1)/2
    // - Left child is at index: 2*i+1
    // - Right child is at index: 2*i+2
    private ArrayList<Book> heap;

    // This constructor creates an empty heap.
    // The ArrayList starts empty and will grow as we add books.
    public BookHeap() {
        heap = new ArrayList<>();
    }

    // This method returns the most popular book (the one with highest borrow
    // count).
    // In a max heap, the maximum element is always at index 0 (the root).
    // This operation is O(1) because we just return the first element.
    // Returns null if the heap is empty.
    public Book getMostPopular() {
        if (heap.isEmpty()) {
            return null;
        } else {
            return heap.get(0);
        }
    }

    // This method adds a new book to the heap.
    // In library terms: we want to track this book's popularity.
    // We add the book to the end, then "bubble it up" to maintain heap property.
    public void add(Book book) {
        // First, add the book at the end of the ArrayList.
        heap.add(book);
        // Then, move it up to its correct position.
        moveUp(heap.size() - 1);
    }

    // This helper method moves an element up the heap until heap property is
    // satisfied.
    // We compare the element with its parent and swap if it's greater.
    // This ensures that larger values (more popular books) rise to the top.
    public void moveUp(int index) {
        while (index > 0) {
            // Calculate the parent's index.
            int parent = (index - 1) / 2;
            // If current element is less than or equal to parent, heap property is
            // satisfied.
            if (heap.get(index).getBorrowCount() <= heap.get(parent).getBorrowCount()) {
                break;
            }
            // Otherwise, swap current element with parent.
            // This moves the more popular book higher in the heap.
            Book temp = heap.get(index);
            heap.set(index, heap.get(parent));
            heap.set(parent, temp);

            // Move up to parent's position and continue checking.
            index = parent;
        }

    }

    // This method removes and returns the most popular book (root of heap).
    // In library terms: get and remove the book with highest borrow count.
    // We replace root with the last element, then "bubble it down" to fix the heap.
    // Returns null if the heap is empty.
    public Book removeTop() {
        if (heap.isEmpty()) {
            return null;
        }
        // Save the root (most popular book) to return later.
        Book root = heap.get(0);
        // Remove the last element from the heap.
        Book last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            // Put the last element at the root position.
            heap.set(0, last);
            // Move it down to its correct position.
            moveDown(0);
        }
        return root;
    }

    // This helper method moves an element down the heap until heap property is
    // satisfied.
    // We compare the element with its children and swap with the larger child if
    // needed.
    // This ensures that larger values stay above smaller values.
    public void moveDown(int index) {
        int size = heap.size();
        while (true) {
            // Calculate indices of left and right children.
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int largest = index;

            // Check if left child exists and is larger than current largest.
            if (left < size && heap.get(left).getBorrowCount() > heap.get(largest).getBorrowCount()) {
                largest = left;
            }

            // Check if right child exists and is larger than current largest.
            if (right < size && heap.get(right).getBorrowCount() > heap.get(largest).getBorrowCount()) {
                largest = right;
            }
            // If current element is the largest, heap property is satisfied.
            if (largest == index) {
                break;
            }
            // Otherwise, swap current element with the larger child.
            Book temp = heap.get(index);
            heap.set(index, heap.get(largest));
            heap.set(largest, temp);

            // Move down to child's position and continue checking.
            index = largest;
        }
    }

}
