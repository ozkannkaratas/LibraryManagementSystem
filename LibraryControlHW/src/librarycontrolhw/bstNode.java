package librarycontrolhw;

// This class represents a Node structure specifically designed for Binary Search Tree (BST).
// Unlike the regular Node class, this one has left and right child references instead of next/prev.
// BST nodes are organized so that smaller values go to the left and larger values go to the right.
// This is a generic class so it can work with any comparable type (Book, Member, etc.)
public class bstNode<T> {
    // This field points to the left child node in the tree.
    // According to BST property, all values in the left subtree are smaller than
    // this node's data.
    // If there is no left child, this will be null.
    // We use this when searching for smaller values or doing inorder traversal.
    bstNode<T> left;

    // This field points to the right child node in the tree.
    // According to BST property, all values in the right subtree are greater than
    // this node's data.
    // If there is no right child, this will be null.
    // We use this when searching for larger values or doing inorder traversal.
    bstNode<T> right;

    // This field stores the actual data/value that the node carries.
    // In our library system, this can be a Book object or a Member object.
    // The data must be comparable so we can decide whether to go left or right when
    // inserting.
    T data;

    // This constructor creates a new BST node with the given data.
    // When we insert a new element into the tree, we first create a node using this
    // constructor.
    // The left and right references are initially null (meaning no children yet).
    public bstNode(T data) {
        this.data = data;
    }

}
