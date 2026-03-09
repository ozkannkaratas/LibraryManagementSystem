package librarycontrolhw;

import java.util.Hashtable;

import java.util.Scanner;

// This is the main entry point of the Library Management System.
// It contains the main() method which starts the program.
// This class displays the menu and handles user input.
// It delegates all actual operations to the GenerallibManager class.
public class LibraryControlHW {

    // This is the main method - where the program starts executing.
    // It creates the manager, generates sample data, and runs the menu loop.
    public static void main(String[] args) {
        // Create the library manager that handles all operations.
        GenerallibManager generalManager = new GenerallibManager();

        // Generate sample books and members for testing.
        generalManager.generateBooks();
        generalManager.generateMembers();

        // Create Scanner to read user input from console.
        Scanner scn = new Scanner(System.in);

        // Display welcome message with a nice border.
        System.out.println("\n\n           WELCOME TO CBU LIBRARY MANAGEMENT SYSTEM       ");

        // Main program loop - runs until user chooses to exit (option 0).
        while (true) {
            // Display the main menu with all available options.
            // Each option demonstrates a different data structure:
            // - Hash Table: Adding items, searching by ID
            // - BST: Displaying sorted lists
            // - Heap: Showing popular books
            // - Stack: Undo functionality
            // - Queue: Waitlist management
            // - Linked List: Borrowed books tracking
            System.out.println("  [1]  Add New Book                                       ");
            System.out.println("  [2]  Add New Member                                     ");
            System.out.println("  [3]  Borrow Book                                        ");
            System.out.println("  [4]  Return Book                                        ");
            System.out.println("  [5]  Search Book                                        ");
            System.out.println("  [6]  Show Popular Books (Heap)                          ");
            System.out.println("  [7]  Undo Last Action (Stack)                           ");
            System.out.println("  [8]  Show Waitlist (Queue)                              ");
            System.out.println("  [9]  Display All Books (BST In-Order)                   ");
            System.out.println(" [10]  Display All Members (BST In-Order)                 ");
            System.out.println(" [11]  View Member's Borrowed Books                       ");
            System.out.println("  [0]  Exit                                               ");
            System.out.print("\n>> Enter your choice: ");

            // Read the user's menu choice.
            int choice = scn.nextInt();

            // Get references to BST trees for displaying sorted lists.
            BSTree bstForBooks = generalManager.getBstT();
            BSTree bstForMembers = generalManager.getBstMembers();

            System.out.println();

            // Process the user's choice using switch statement.
            switch (choice) {
                case 1:
                    // Add a new book to the library.
                    // Uses: Hash Table (for storage), BST (for sorting)
                    generalManager.addBook();
                    break;
                case 2:
                    // Add a new member to the library.
                    // Uses: Hash Table (for storage), BST (for sorting)
                    generalManager.addMember();
                    break;
                case 3:
                    // Borrow a book - member takes a book from library.
                    // Uses: Hash Table (lookup), Linked List (store borrowed books), Queue
                    // (waitlist)
                    System.out.print(">> Enter Member ID: ");
                    int memberId = scn.nextInt();
                    scn.nextLine();
                    generalManager.borrowBook(generalManager.getAllMembers().get(memberId));
                    break;
                case 4:
                    // Return a book - member gives back a borrowed book.
                    // Uses: Linked List (remove from borrowed books)
                    System.out.print(">> Enter Member ID: ");
                    int id = scn.nextInt();
                    scn.nextLine();
                    Member borrowedMember = generalManager.getAllMembers().get(id);
                    generalManager.returnBook(borrowedMember);
                    break;
                case 5:
                    // Search for books - sub menu with different search options.
                    // Option 1: Search by ID uses Hash Table (O(1) - very fast!)
                    // Options 2,3: Search by name/author uses linear search (O(n))
                    System.out.println("│       SEARCH OPTIONS           ");
                    System.out.println("─────────────────────────────────");
                    System.out.println(" [1]  Search by ID (Hash)       ");
                    System.out.println("  [2]  Search by Name (BST)      ");
                    System.out.println("  [3]  Search by Author (BST)    ");
                    System.out.print(">> Enter search option: ");
                    int searchChoice = scn.nextInt();
                    scn.nextLine();
                    if (searchChoice == 1) {
                        // Search by ID - uses hash table for O(1) lookup.
                        System.out.print(">> Enter Book ID: ");
                        int searchId = scn.nextInt();
                        scn.nextLine();
                        generalManager.searchBookByID(searchId);
                    } else if (searchChoice == 2) {
                        // Search by name - uses linear search through master list.
                        System.out.print(">> Enter Book Name: ");
                        String searchName = scn.nextLine();
                        generalManager.searchBookByName(searchName);
                    } else if (searchChoice == 3) {
                        // Search by author - uses linear search through master list.
                        System.out.print(">> Enter Author Name: ");
                        String searchAuthor = scn.nextLine();
                        generalManager.searchBookByAuthor(searchAuthor);
                    } else {
                        System.out.println("[!] Invalid choice. Please try again.");
                    }
                    break;
                case 6:
                    // Show most popular books using Max Heap.
                    // Heap allows us to efficiently get the book with highest borrow count.
                    // Uses: Heap data structure
                    generalManager.showMostPopularBooks();
                    break;
                case 7:
                    // Undo the last action using Stack.
                    // Stack's LIFO property means we can undo actions in reverse order.
                    // Uses: Stack data structure
                    generalManager.undoLastAction();
                    break;
                case 8:
                    // Show the waitlist for a book using Queue.
                    // Queue's FIFO property means first person to request gets the book first.
                    // Uses: Queue data structure
                    generalManager.showWaitList();
                    break;
                case 9:
                    // Display all books in alphabetical order using BST.
                    // Inorder traversal of BST gives us sorted output (A to Z).
                    // Uses: Binary Search Tree data structure
                    System.out.println("--- All Books (In-Order Traversal) ---");
                    bstForBooks.seeTree();
                    break;
                case 10:
                    // Display all members in alphabetical order using BST.
                    // Inorder traversal of BST gives us sorted output (A to Z).
                    // Uses: Binary Search Tree data structure
                    System.out.println("--- All Members (In-Order Traversal) ---");
                    bstForMembers.seeTree();
                    break;
                case 11:
                    // View books borrowed by a specific member.
                    // Uses: Linked List data structure
                    generalManager.seeBorrowedBookList();
                    break;
                case 0:
                    // Exit the program.
                    // Display goodbye message and close the scanner.
                    System.out.println("      Thank you for using CBU Library System!             ");
                    System.out.println("                     Goodbye!                             ");
                    scn.close();
                    return;
                default:
                    // User entered an invalid option.
                    System.out.println("[!] Invalid option. Please enter a number between 0-11.");
            }
            // Print a blank line for readability before showing menu again.
            System.out.println();
        }
    }

}
