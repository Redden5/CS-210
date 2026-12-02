package week12.HW10;

import java.util.Comparator;

public class MU_AVL_Tree<T> {

    private AVLTreeNode<T> root;
    private Comparator<T> comparator;

    //Constructor
    public MU_AVL_Tree (Comparator<T> comp) {
        this.root = null;
        this.comparator = comp;
    }

    //Method to insert data
    public void insert (T data) {
        root = insert(root, data);
    }

    //Recursive method to help with insertion
    private AVLTreeNode<T> insert (AVLTreeNode<T> node, T data) {
        //Normal BST insertion
        if (node == null) return new AVLTreeNode<>(data);

        if (comparator.compare(data, node.data) < 0) {
            node.left = insert(node.left, data);
        } else if (comparator.compare(data, node.data) > 0) {
            node.right = insert(node.right, data);
        } else {
            return node;
        }

        //Update height of ancestor node
        node.height = Math.max(getHeight(node.left), getHeight(node.right)) + 1;

        //Get balance factor and then re-balance the tree
        int balance = getBalance(node);

        //4 cases for unbalance:

        //Left-Left case:
        if (balance > 1 && comparator.compare(data, node.left.data) < 0) {
            return rightRotate(node);
        }

        //Right-Right case:
        if (balance < -1 && comparator.compare(data, node.right.data) > 0) {
            return leftRotate(node);
        }

        //Left-Right case:
        if (balance > 1 && comparator.compare(data, node.left.data) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        //Right-Left case:
        if (balance < -1 && comparator.compare(data, node.right.data) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    //Right rotation method
    private AVLTreeNode<T> rightRotate(AVLTreeNode<T> y) {
        AVLTreeNode<T> x = y.left;
        AVLTreeNode<T> T2 = x.right;

        //Perform rotation
        x.right = y;
        y.left = T2;

        //Update heights
        y.height = Math.max(getHeight(y.left), getHeight(y.right)) + 1;
        x.height = Math.max(getHeight(x.left), getHeight(x.right)) + 1;

        //return the new root
        return x;
    }

    //Left rotation method
    private AVLTreeNode<T> leftRotate(AVLTreeNode<T> x) {
        AVLTreeNode<T> y = x.right;
        AVLTreeNode<T> T2 = y.left;

        //Perform rotation
        y.left = x;
        x.right = T2;

        //Update the heights
        x.height = Math.max(getHeight(x.left) , getHeight(x.right)) + 1;
        y.height = Math.max(getHeight(y.left), getHeight(y.right)) + 1;

        //Return the new root
        return y;
    }

    private int getHeight(AVLTreeNode<T> node) {
        if (node == null) return 0;
        return node.height;
    }

    private int getBalance (AVLTreeNode<T> node) {
        if (node == null) return 0;
        return getHeight(node.left) - getHeight(node.right);
    }

    //In-order traversal (for de-bugging)
    public void inorder() {
        inorder(root);
    }

    private void inorder(AVLTreeNode<T> node) {
        if (node != null) {
            inorder(node.left);
            System.out.println(node.data + " ");
            inorder(node.right);
        }
    }

}
