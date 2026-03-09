package librarycontrolhw;

// This class implements a Binary Search Tree (BST) data structure.
// BST is a tree structure where each node has at most 2 children.
// The key property: left child values < parent value < right child values.
// This organization allows us to display elements in sorted order (alphabetically).
// We use this in the library system to list all books and members sorted by name.
// This is a generic class - T must implement Comparable so we can compare values.
public class BSTree<T extends Comparable<T>> {

    // This field points to the root (top) node of the tree.
    // The root is the starting point for all tree operations.
    // If the tree is empty, root is null.
    // All other nodes are descendants of the root.
    private bstNode<T> root;

    // This method adds a new element to the tree.
    // The element will be placed in the correct position to maintain BST property.
    // In library terms: adding a new book or member to the sorted tree.
    public void insert(T value) {
        // Start the recursive insertion from the root.
        root = insertRec(root, value);
    }

    // This is a helper method that recursively finds the correct position for
    // insertion.
    // It compares the new value with current node and decides to go left or right.
    // When it finds an empty spot (null), it creates a new node there.
    private bstNode<T> insertRec(bstNode<T> root, T value) {

        if (root == null) {
            // Found an empty spot! Create a new node here.
            // This is the base case of the recursion.
            bstNode newNode = new bstNode<>(value);
            return newNode;

        } else if (value.compareTo(root.data) > 0) {
            // New value is greater than current node.
            // According to BST property, it should go to the right subtree.
            root.right = insertRec(root.right, value);
        } else {
            // New value is less than or equal to current node.
            // According to BST property, it should go to the left subtree.
            root.left = insertRec(root.left, value);
        }

        return root;
    }

    // This method displays all elements in the tree in sorted order.
    // In library terms: list all books or members alphabetically by name.
    // Uses inorder traversal which visits: left subtree -> root -> right subtree.
    public void seeTree() {
        if (root == null) {
            // Tree is empty.
            System.out.println("[i] The tree is empty.");
        } else {
            // Start the inorder traversal from the root.
            inorderRec(root);

        }

    }

    // This is a helper method that performs inorder traversal recursively.
    // Inorder traversal visits nodes in ascending order (smallest to largest).
    // For each node: first visit left subtree, then print node, then visit right
    // subtree.
    // This guarantees sorted output because of BST property.
    public void inorderRec(bstNode<T> node) {
        if (node == null) {
            // Base case: reached a null node, stop recursion.
            return;
        }
        // First, visit all nodes in the left subtree (smaller values).
        inorderRec(node.left);
        // Then, print the current node (middle value).
        System.out.println(node.data);
        // Finally, visit all nodes in the right subtree (larger values).
        inorderRec(node.right);
    }

}
