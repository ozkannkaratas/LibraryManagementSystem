package librarycontrolhw;

// This class represents a Book in the library system.
// Each book has information like title, author, id, availability status, and borrow count.
// The class implements Comparable interface so books can be sorted alphabetically by name in BST.
public class Book implements Comparable<Book> {

    // This field stores the title/name of the book.
    // We use this when displaying book information or searching by name.
    // Example: "Harry Potter", "Clean Code", "Data Structures"
    private String bName;

    // This field stores the name of the author who wrote the book.
    // We use this when displaying book information or searching by author.
    // Example: "J.K. Rowling", "Robert Martin", "Thomas Cormen"
    private String author;

    // This field stores the unique identification number of the book.
    // Each book must have a different id - we use this to quickly find books in the
    // hash table.
    // This is the primary key for looking up books in the system.
    // Example: 1, 42, 999
    private int id;

    // This field indicates whether the book is currently available for borrowing.
    // true = book is on the shelf and can be borrowed
    // false = book is already borrowed by someone
    // When someone borrows the book, we set this to false.
    // When someone returns the book, we set this to true.
    private boolean isAvailable;

    // This field counts how many times this book has been borrowed in total.
    // We use this to determine which books are most popular.
    // Every time someone borrows the book, we increment this counter by 1.
    // This value is used by BookHeap to rank the most popular books.
    private int borrowCount;

    // This field stores how many copies of this book exist in the library.
    // Currently not actively used, but could be used for multiple copy management.
    // For example, if there are 3 copies, 3 people could borrow it at the same
    // time.
    private int howManyisThere;

    // This field stores the queue of members waiting to borrow this book.
    // When the book is not available and someone wants to borrow it, they join this
    // queue.
    // When the book is returned, the first person in the queue can borrow it.
    // We use FIFO (First In First Out) logic - whoever came first gets the book
    // first.
    private Queue<Member> waitList = new Queue<>();

    // This constructor creates a new book with the given title, author, and id.
    // When we add a new book to the library, we call this constructor.
    // The book starts as available (true) and borrow count starts at 0.
    public Book(String name, String author, int id) {
        this.bName = name;
        this.author = author;
        this.id = id;
        this.isAvailable = true;
        this.borrowCount = 0;

    }

    // This method returns the title of the book.
    // We use this when displaying the book's name to the user.
    public String getbName() {
        return bName;
    }

    // This method changes the title of the book.
    // We use this if someone wants to correct or update the book's title.
    public void setbName(String name) {
        this.bName = name;
    }

    // This method returns the author's name.
    // We use this when displaying who wrote the book.
    public String getAuthor() {
        return author;
    }

    // This method changes the author's name.
    // We use this if someone wants to correct or update the author information.
    public void setAuthor(String author) {
        this.author = author;
    }

    // This method returns the unique id of the book.
    // We use this id to look up the book quickly in the hash table.
    public int getId() {
        return id;
    }

    // This method changes the id of the book.
    // Be careful: changing id might break hash table lookups if not handled
    // properly.
    public void setId(int id) {
        this.id = id;
    }

    // This method returns whether the book is available for borrowing.
    // Returns true if the book is on the shelf, false if someone has borrowed it.
    public boolean isIsAvailable() {
        return isAvailable;
    }

    // This method sets the availability status of the book.
    // We call setIsAvailable(false) when someone borrows the book.
    // We call setIsAvailable(true) when someone returns the book.
    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    // This method returns how many times this book has been borrowed.
    // We use this number to find the most popular books using the heap.
    public int getBorrowCount() {
        return borrowCount;
    }

    // This method sets the borrow count.
    // Usually we increment it: setBorrowCount(getBorrowCount() + 1) when someone
    // borrows.
    // We decrement it when undo operation reverses a borrow action.
    public void setBorrowCount(int borrowCount) {
        this.borrowCount = borrowCount;
    }

    // This method returns how many copies of this book exist.
    // Currently not actively used in the system.
    public int getHowManyisThere() {
        return howManyisThere;
    }

    // This method sets how many copies of this book exist.
    // Could be used for future multi-copy book management.
    public void setHowManyisThere(int howManyisThere) {
        this.howManyisThere = howManyisThere;
    }

    // This method compares two books by their title alphabetically.
    // It is required by the Comparable interface and used by BST for sorting.
    // Returns negative if this book comes before, positive if after, 0 if equal.
    // Example: "Apple".compareTo("Banana") returns negative because A comes before
    // B.
    public int compareTo(Book other) {
        return this.bName.compareTo(other.bName);
    }

    // This method returns a nicely formatted string representation of the book.
    // We use this when printing book information to the console.
    // Format: "[ID: 42] Harry Potter by J.K. Rowling"
    public String toString() {
        return "[ID: " + getId() + "] " + getbName() + " by " + getAuthor();
    }

    // This method returns the queue of members waiting for this book.
    // We use this to manage the waitlist when the book is unavailable.
    // The first member in the queue will be notified when the book is returned.
    public Queue<Member> getWaitList() {
        return waitList;
    }

}
