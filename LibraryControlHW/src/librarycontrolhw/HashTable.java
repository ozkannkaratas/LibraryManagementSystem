package librarycontrolhw;

// This class implements a Hash Table data structure with separate chaining for collision handling.
// Hash Table allows O(1) average time complexity for insert, delete, and search operations.
// We use this in the library system to quickly find books and members by their ID.
// Instead of searching through all elements, we use the ID to directly calculate the position.
// "Separate chaining" means when two keys hash to the same index, we store them in a linked list.
// This is a generic class: K is the key type (Integer for ID), V is the value type (Book/Member).
public class HashTable<K, V> {
    // This field is the array that stores the hash table buckets.
    // Each bucket can hold a linked list of NodeHash elements (for collision
    // handling).
    // The index is calculated using the hash function: key.hashCode() % size
    // If two keys have the same hash, they are chained in the same bucket.
    private NodeHash<K, V>[] table;

    // This field stores the size (number of buckets) of the hash table.
    // A larger size means fewer collisions but more memory usage.
    // We use this to calculate indices: index = key.hashCode() % size
    private int size;

    // This constructor creates a hash table with default size of 10 buckets.
    // For small datasets, 10 buckets is usually enough.
    public HashTable() {
        this(10);
    }

    // This constructor creates a hash table with the specified size.
    // Use a larger size for better performance with more elements.
    // The array is initially filled with nulls (empty buckets).
    public HashTable(int size) {
        this.size = size;
        this.table = (NodeHash<K, V>[]) new NodeHash[size];
    }

    // This method adds a key-value pair to the hash table.
    // In library terms: store a book or member with their ID as the key.
    // If the key already exists, the value is updated (no duplicate keys).
    // If there's a collision, the new element is added to the chain.
    public void put(K key, V value) {
        // Calculate the bucket index using hash function.
        int index = key.hashCode() % size;
        if (table[index] == null) {
            // Bucket is empty, create the first node in this bucket.
            table[index] = new NodeHash<>(key, value);
            return;
        }

        // Bucket is not empty, we need to traverse the chain.
        NodeHash<K, V> current = table[index];
        NodeHash<K, V> prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                // Found existing key, update the value.
                current.value = value;
                return;
            }
            prev = current;
            current = current.next;
        }
        // Key not found in chain, add new node at the end.
        prev.next = new NodeHash<>(key, value);
    }

    // This method removes a key-value pair from the hash table.
    // In library terms: remove a book or member from the system.
    // We find the key in the chain and update pointers to skip over it.
    public void remove(K key) {
        // Calculate the bucket index.
        int index = key.hashCode() % size;

        NodeHash<K, V> current = table[index];
        NodeHash<K, V> prev = null;

        while (current != null) {

            if (current.key.equals(key)) {
                // Found the key, now remove it.

                if (prev == null) {
                    // The node to remove is the first in the chain.
                    // Make the next node the new head of this bucket.
                    table[index] = current.next;
                }

                else {
                    // The node to remove is in the middle or end of the chain.
                    // Skip over it by updating prev's next pointer.
                    prev.next = current.next;
                }
                return;
            }

            prev = current;
            current = current.next;
        }
        // If we reach here, the key was not found.
    }

    // This method retrieves the value associated with a key.
    // In library terms: look up a book or member by their ID.
    // This is the main advantage of hash table - O(1) average lookup time!
    // Returns null if the key is not found.
    public V get(K key) {
        // Calculate the bucket index.
        int index = key.hashCode() % size;
        NodeHash<K, V> current = table[index];
        // Traverse the chain to find the key.
        while (current != null) {
            if (current.key.equals(key)) {
                // Found the key, return the associated value.
                return current.value;
            }
            current = current.next;
        }
        // Key not found in the chain.
        return null;
    }

}

// This class represents a node in the hash table's chain (linked list).
// Each node stores a key-value pair and a reference to the next node.
// We use this for separate chaining collision resolution.
class NodeHash<K, V> {
    // This field stores the key (e.g., book ID or member ID).
    // We use this to identify and find the element in the hash table.
    // The key is used to calculate the hash index.
    K key;

    // This field stores the value (e.g., Book object or Member object).
    // This is the actual data we want to store and retrieve.
    V value;

    // This field points to the next node in the chain.
    // If there are multiple elements with the same hash index, they form a chain.
    // If this is the last node in the chain, next is null.
    NodeHash<K, V> next;

    // This constructor creates a new hash node with the given key and value.
    // The next pointer is initially null (not connected to any other node).
    NodeHash(K key, V value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}
