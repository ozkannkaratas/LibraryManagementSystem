package librarycontrolhw;

import com.sun.source.tree.BinaryTree;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

// This class is the main manager for all library operations.
// It contains all the data structures (Hash Tables, BST, Heap, Stack) and methods to manage them.
// Think of this as the "brain" of the library system that handles:
// - Adding/removing books and members
// - Borrowing and returning books
// - Searching for books
// - Showing popular books
// - Undo functionality
public class GenerallibManager {
    // This hash table stores all books with their ID as the key.
    // Hash table allows us to find any book instantly by its ID (O(1) time).
    // Key: Integer (book ID), Value: Book object
    // Example: allBooks.get(123) returns the book with ID 123.
    HashTable<Integer, Book> allBooks = new HashTable<Integer, Book>();

    // This hash table stores all members with their ID as the key.
    // Hash table allows us to find any member instantly by their ID (O(1) time).
    // Key: Integer (member ID), Value: Member object
    // Example: allMembers.get(101) returns the member with ID 101.
    HashTable<Integer, Member> allMembers = new HashTable<Integer, Member>();

    // This Binary Search Tree stores all books sorted by their name.
    // BST allows us to display all books in alphabetical order quickly.
    // We use inorder traversal to print books from A to Z.
    private BSTree<Book> bstT = new BSTree<>();

    // This Binary Search Tree stores all members sorted by their name.
    // BST allows us to display all members in alphabetical order quickly.
    // We use inorder traversal to print members from A to Z.
    private BSTree<Member> bstMembers = new BSTree<>();

    // This ArrayList keeps a master list of all books.
    // We use this for:
    // 1. Finding most popular books (building the heap)
    // 2. Searching books by name or author (linear search)
    // Unlike hash table, this allows us to iterate through all books.
    private ArrayList<Book> masterBookList = new ArrayList<>();

    // This Stack stores all actions performed (for undo feature).
    // Stack uses LIFO: the last action can be undone first.
    // Each action is stored as a string like "ADD_BOOK: 123" or "BORROW_BOOK:
    // 101:123"
    // When user clicks undo, we pop the last action and reverse it.
    private Stack<String> undoStack = new Stack<>();

    // This method generates 10 sample books for testing purposes.
    // It uses Random with a fixed seed so the same books are generated every time.
    // Each book gets a random name, author, and ID.
    // Books are added to: hash table, BST, and master list.
    public void generateBooks() {
        // Random with fixed seed for reproducible results.
        Random rnd = new Random(230316067);
        Random rnd1 = new Random(230316067);

        for (int i = 0; i < 10; i++) {
            // Generate random book name and author.
            String bName = "book" + rnd.nextInt(1000);
            String author = "author" + rnd.nextInt(1000);
            int id = rnd1.nextInt(500);

            // Create the book object.
            Book book = new Book(bName, author, id);

            // Add to hash table for O(1) lookup by ID.
            getAllBooks().put(book.getId(), book);

            // Add to BST for sorted display.
            getBstT().insert(book);

            // Add to master list for iteration and popularity tracking.
            masterBookList.add(book);

        }
        System.out.println("[i] Sample books have been generated successfully.");

    }

    // This method generates 10 sample members for testing purposes.
    // It uses Random with a fixed seed so the same members are generated every
    // time.
    // Each member gets a random name, surname, and ID.
    // Members are added to: hash table and BST.
    public void generateMembers() {
        Random rnd = new Random(230316067);
        Random rnd2 = new Random(230316067);

        for (int i = 0; i < 10; i++) {
            // Generate random member name and surname.
            String mName = "member" + rnd.nextInt(500);
            String surName = "lastNameM" + rnd.nextInt(1000);
            int id = rnd2.nextInt(750);

            // Create the member object.
            Member newMember = new Member(mName, surName, id);

            // Add to hash table for O(1) lookup by ID.
            getAllMembers().put(newMember.getId(), newMember);

            // Add to BST for sorted display.
            getBstMembers().insert(newMember);
        }
        System.out.println("[i] Sample members have been generated successfully.");

    }

    // This method adds a new member to the library system.
    // It asks the user for name, surname, and ID via Scanner.
    // The new member is added to both hash table and BST.
    // The action is pushed to undo stack so it can be reversed.
    public void addMember() {
        Scanner scn = new Scanner(System.in);

        // Get member information from user.
        System.out.print(">> Enter first name: ");
        String name = scn.nextLine();
        System.out.print(">> Enter last name: ");
        String surName = scn.nextLine();
        System.out.print(">> Enter member ID: ");
        int id = scn.nextInt();
        scn.nextLine();

        // Create new member object.
        Member nMember = new Member(name, surName, id);

        // Add to BST for sorted display.
        getBstMembers().insert(nMember);

        // Add to hash table for O(1) lookup.
        getAllMembers().put(id, nMember);

        System.out.println("[✓] Member added successfully!");

        // Push action to undo stack so we can reverse it later.
        undoStack.push("ADD_MEMBER: " + id);
    }

    // This method adds a new book to the library system.
    // It asks the user for book title, author, and ID via Scanner.
    // The new book is added to hash table, BST, and master list.
    // The action is pushed to undo stack so it can be reversed.
    public void addBook() {
        Scanner scn = new Scanner(System.in);

        // Get book information from user.
        System.out.print(">> Enter book title: ");
        String bName = scn.nextLine();
        System.out.print(">> Enter author name: ");
        String author = scn.nextLine();
        System.out.print(">> Enter book ID: ");
        int id = scn.nextInt();
        scn.nextLine();

        // Create new book object.
        Book newBook = new Book(bName, author, id);

        // Add to hash table for O(1) lookup.
        getAllBooks().put(id, newBook);

        // Add to BST for sorted display.
        getBstT().insert(newBook);

        System.out.println("[✓] Book added successfully!");

        // Add to master list for iteration.
        masterBookList.add(newBook);

        // Push action to undo stack.
        undoStack.push("ADD_BOOK: " + id);
    }

    // This method allows a member to borrow a book.
    // It asks for the book ID and checks if the book is available.
    // If available: the book is added to member's borrowed list.
    // If not available: the member is added to the book's waitlist (Queue).
    // The action is pushed to undo stack.
    public void borrowBook(Member whoBorrow) {
        Scanner scn = new Scanner(System.in);

        // Get the book ID from user.
        System.out.print(">> Enter book ID to borrow: ");
        int id = scn.nextInt();
        scn.nextLine();

        // Look up the book in the hash table.
        Book book = getAllBooks().get(id);

        if (whoBorrow != null) {
            if (book == null) {
                // Book with this ID doesn't exist.
                System.out.println("[!] Book not found in the library.");
            } else {
                if (book.isIsAvailable()) {
                    // Book is available, proceed with borrowing.

                    // Add book to member's borrowed books list.
                    whoBorrow.getBorrowedBooks().add(book);

                    // Mark book as unavailable.
                    book.setIsAvailable(false);

                    // Increment the borrow count (for popularity tracking).
                    book.setBorrowCount(book.getBorrowCount() + 1);

                    System.out.println("[✓] Book borrowed successfully!");

                    // Push action to undo stack with format "BORROW_BOOK: memberID:bookID"
                    undoStack.push("BORROW_BOOK: " + whoBorrow.getId() + ":" + book.getId());
                } else {
                    // Book is not available, add member to waitlist.
                    // Queue uses FIFO: first person to request gets the book first.
                    book.getWaitList().enqueue(whoBorrow);
                    System.out.println(
                            "[i] Book is unavailable. " + whoBorrow.getName() + " has been added to the waitlist.");
                }
            }
        } else {
            // Invalid member ID was provided.
            System.out.println("[!] Invalid member ID.");
        }
    }

    // This method displays the most popular books using a Max Heap.
    // Popularity is measured by borrow count - more borrows = more popular.
    // We create a temporary heap, add all borrowed books, then remove them one by
    // one.
    // Removing from max heap gives us books in order of popularity (highest first).
    public void showMostPopularBooks() {
        if (masterBookList.isEmpty()) {
            System.out.println("[!] There are no books in the system.");
            return;
        }


        System.out.println("│          MOST POPULAR BOOKS (Heap)          │");


        // Create a temporary heap for sorting by popularity.
        BookHeap tempHeap = new BookHeap();
        int addedCount = 0;

        // Only add books that have been borrowed at least once.
        for (Book b : masterBookList) {
            if (b.getBorrowCount() > 0) {
                tempHeap.add(b);
                addedCount++;
            }
        }

        if (addedCount == 0) {
            System.out.println("[i] No books have been borrowed yet.");
            return;
        }

        // Remove books from heap one by one (max heap gives us largest first).
        int count = 1;
        while (true) {
            Book topBook = tempHeap.removeTop();
            if (topBook == null)
                break;
            System.out.println("  " + count + ". " + topBook.getbName() +
                    " | Author: " + topBook.getAuthor() +
                    " | Borrowed: " + topBook.getBorrowCount() + " times");
            count++;
        }
    }

    // This method displays all books borrowed by a specific member.
    // It asks for member ID and shows their borrowed books list.
    // Uses the BookLinkedList traversal to print all books.
    public void seeBorrowedBookList() {
        Scanner scn = new Scanner(System.in);

        System.out.print(">> Enter member ID: ");
        int id = scn.nextInt();
        scn.nextLine();

        // Look up member in hash table.
        if (getAllMembers().get(id) != null) {
            System.out.println("\n--- Borrowed Books List ---");
            // Print the member's borrowed books list.
            getAllMembers().get(id).getBorrowedBooks().seeList();
        } else {
            System.out.println("[!] Member not found.");
        }
    }

    // This method allows a member to return a borrowed book.
    // It shows the member's borrowed books, asks which one to return.
    // The book is removed from member's list and marked as available.
    public void returnBook(Member whoBorrow) {
        Scanner scn = new Scanner(System.in);

        // Show the member's currently borrowed books.
        System.out.println("\n--- Your Borrowed Books ---");
        whoBorrow.getBorrowedBooks().seeList();

        // Ask which book to return.
        System.out.print(">> Enter book ID to return: ");
        int bookId = scn.nextInt();
        scn.nextLine();

        // Check if the member has this book.
        if (whoBorrow.getBorrowedBooks().getBook(bookId) != null) {
            // Mark the book as available again.
            whoBorrow.getBorrowedBooks().getBook(bookId).setIsAvailable(true);
            // Remove the book from member's borrowed list.
            whoBorrow.getBorrowedBooks().remove(whoBorrow.getBorrowedBooks().getBook(bookId));
            System.out.println("[✓] Book returned successfully!");
        } else {
            System.out.println("[!] Book not found in your borrowed list.");
        }
    }

    // This method displays the waitlist (Queue) for a specific book.
    // When a book is unavailable, members who want it join the waitlist.
    // The Queue shows who is waiting and in what order they will get the book.
    public void showWaitList() {
        Scanner scn = new Scanner(System.in);

        System.out.print(">> Enter book ID to view waitlist: ");
        int bookId = scn.nextInt();
        scn.nextLine();

        // Look up the book in hash table.
        Book book = getAllBooks().get(bookId);

        if (book != null) {
            System.out.println("\n┌─────────────────────────────────────────────┐");
            System.out.println("│               WAITLIST (Queue)              │");
            System.out.println("└─────────────────────────────────────────────┘");
            System.out.println("  Book: " + book.getbName() + " (ID: " + bookId + ")");
            // Print the queue contents.
            book.getWaitList().printQueue();
        } else {
            System.out.println("[!] Book not found.");
        }
    }

    // This method undoes the last action using the Stack data structure.
    // It pops the most recent action from the stack and reverses it.
    // Supported undo actions: ADD_BOOK, ADD_MEMBER, BORROW_BOOK
    // This demonstrates the LIFO (Last In First Out) property of stacks.
    public void undoLastAction() {
        // Pop the most recent action from the stack.
        String action = undoStack.pop();

        if (action == null) {
            System.out.println("[!] No action to undo.");
            return;
        }

        // Parse the action string to understand what to undo.
        // Format: "ACTION_TYPE: id" or "BORROW_BOOK: memberID:bookID"
        String[] parts = action.split(":");
        String actionType = parts[0];
        int id = Integer.parseInt(parts[1]);

        // Reverse the action based on its type.
        switch (actionType) {
            case "ADD_BOOK":
                // Undo book addition by removing the book.
                getAllBooks().remove(id);
                System.out.println("[✓] Undo successful: Book addition reversed.");
                break;
            case "ADD_MEMBER":
                // Undo member addition by removing the member.
                getAllMembers().remove(id);
                System.out.println("[✓] Undo successful: Member addition reversed.");
                break;
            case "BORROW_BOOK":
                // Undo borrow by returning the book.
                int bookId = Integer.parseInt(parts[2]);
                Member member = getAllMembers().get(id);
                Book book = getAllBooks().get(bookId);
                if (member != null && book != null) {
                    // Remove book from member's list.
                    member.getBorrowedBooks().remove(book);
                    // Mark book as available.
                    book.setIsAvailable(true);
                    // Decrement borrow count.
                    if (book.getBorrowCount() > 0) {
                        book.setBorrowCount(book.getBorrowCount() - 1);
                    }
                    System.out.println("[✓] Undo successful: Book borrowing reversed.");
                }
                break;
            default:
                System.out.println("[!] This action cannot be undone.");
        }
    }

    // This method returns the BST containing all books.
    // We use this to display books in sorted order.
    public BSTree<Book> getBstT() {
        return bstT;
    }

    // This method sets/replaces the book BST.
    // Rarely used - usually we just add to the existing tree.
    public void setBstT(BSTree bstT) {
        this.bstT = bstT;
    }

    // This method returns the BST containing all members.
    // We use this to display members in sorted order.
    public BSTree<Member> getBstMembers() {
        return bstMembers;
    }

    // This method sets/replaces the member BST.
    // Rarely used - usually we just add to the existing tree.
    public void setBstMembers(BSTree bstMembers) {
        this.bstMembers = bstMembers;
    }

    // This method returns the hash table containing all books.
    // We use this for O(1) book lookup by ID.
    public HashTable<Integer, Book> getAllBooks() {
        return allBooks;
    }

    // This method sets/replaces the book hash table.
    // Rarely used - usually we just add/remove from existing table.
    public void setAllBooks(HashTable<Integer, Book> allBooks) {
        this.allBooks = allBooks;
    }

    // This method returns the hash table containing all members.
    // We use this for O(1) member lookup by ID.
    public HashTable<Integer, Member> getAllMembers() {
        return allMembers;
    }

    // This method sets/replaces the member hash table.
    // Rarely used - usually we just add/remove from existing table.
    public void setAllMembers(HashTable<Integer, Member> allMembers) {
        this.allMembers = allMembers;
    }

    // This method searches for a book by its ID using the hash table.
    // Hash table lookup is O(1) which is very fast!
    // This is the fastest way to find a book if you know its ID.
    public void searchBookByID(int id) {
        // Direct lookup in hash table - O(1) time.
        Book foundBook = allBooks.get(id);

        if (foundBook != null) {
            System.out.println(foundBook.toString());
        } else {
            System.out.println("[!] No book found with ID: " + id);
        }
    }

    // This method searches for books by name (partial match).
    // It goes through all books and checks if the name contains the search term.
    // Case-insensitive search (both "harry" and "Harry" will match "Harry Potter").
    // This is O(n) because we need to check every book.
    public void searchBookByName(String name) {
        boolean found = false;
        System.out.println("\n--- Search Results for: '" + name + "' ---");

        // Linear search through all books.
        for (Book b : masterBookList) {
            // Check if book name contains the search term (case-insensitive).
            if (b.getbName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println("  " + b.toString());
                found = true;
            }
        }

        if (!found) {
            System.out.println("[!] No books found with that name.");
        }
    }

    // This method searches for books by author name (partial match).
    // It goes through all books and checks if the author contains the search term.
    // Case-insensitive search (both "rowling" and "Rowling" will match "J.K.
    // Rowling").
    // This is O(n) because we need to check every book.
    public void searchBookByAuthor(String author) {
        boolean found = false;
        System.out.println("\n--- Books by Author: '" + author + "' ---");

        // Linear search through all books.
        for (Book b : masterBookList) {
            // Check if author name contains the search term (case-insensitive).
            if (b.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                System.out.println("  " + b.toString());
                found = true;
            }
        }

        if (!found) {
            System.out.println("[!] No books found by that author.");
        }
    }
}
