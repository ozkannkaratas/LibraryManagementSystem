package librarycontrolhw;

// This class represents a Library Member who can borrow books from the library.
// Each member has personal information (name, surname, id) and a list of borrowed books.
// The class implements Comparable interface so members can be sorted alphabetically by name in BST.
public class Member implements Comparable<Member> {
    // This field stores the first name of the member.
    // We use this when displaying member information or searching by name.
    // Example: "John", "Alice", "Mehmet"
    private String name;

    // This field stores the last name (surname) of the member.
    // Combined with the first name, it helps identify the member uniquely.
    // Example: "Smith", "Johnson", "Yilmaz"
    private String surName;

    // This field stores the unique identification number of the member.
    // Each member must have a different id - we use this to quickly find members in
    // the hash table.
    // This is the primary key for looking up members in the system.
    // Example: 101, 102, 230316067
    private int id;

    // This field stores the list of books that the member has currently borrowed.
    // We use a custom LinkedList because arrays have fixed size but borrowed books
    // can change.
    // When a member borrows a book, it gets added to this list.
    // When a member returns a book, it gets removed from this list.
    private BookLinkedList borrowedBooks = new BookLinkedList();

    // This constructor creates a new member with the given name, surname, and id.
    // We call this when registering a new member to the library system.
    // The borrowedBooks list starts empty because new members haven't borrowed
    // anything yet.
    public Member(String name, String surName, int id) {
        this.name = name;
        this.surName = surName;
        this.id = id;
    }

    // This method returns the first name of the member.
    // We use this when we want to display or print the member's name.
    public String getName() {
        return name;
    }

    // This method changes the first name of the member.
    // We use this if the member wants to update their name in the system.
    public void setName(String name) {
        this.name = name;
    }

    // This method returns the last name of the member.
    // We use this when we want to display the member's full name.
    public String getSurName() {
        return surName;
    }

    // This method changes the last name of the member.
    // We use this if the member wants to update their surname in the system.
    public void setSurName(String surName) {
        this.surName = surName;
    }

    // This method returns the unique id of the member.
    // We use this id to look up the member quickly in the hash table.
    public int getId() {
        return id;
    }

    // This method changes the id of the member.
    // Be careful: changing id might break hash table lookups if not handled
    // properly.
    public void setId(int id) {
        this.id = id;
    }

    // This method returns the linked list containing all borrowed books.
    // We use this to see what books the member currently has.
    // We also use this when adding or removing books from the member's borrowed
    // list.
    public BookLinkedList getBorrowedBooks() {
        return borrowedBooks;
    }

    // This method replaces the entire borrowed books list with a new one.
    // This is rarely used - usually we add/remove individual books instead.
    public void setBorrowedBooks(BookLinkedList borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    // This method compares two members by their first name alphabetically.
    // It is required by the Comparable interface and used by BST for sorting.
    // Returns negative if this member comes before, positive if after, 0 if equal.
    // Example: "Alice".compareTo("Bob") returns negative because A comes before B.
    public int compareTo(Member other) {
        return this.name.compareTo(other.name);
    }

    // This method returns a nicely formatted string representation of the member.
    // We use this when printing member information to the console.
    // Format: "[ID: 123] John Smith"
    public String toString() {
        return "[ID: " + getId() + "] " + getName() + " " + getSurName();
    }

}
