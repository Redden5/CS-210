package week12.HW10;

public class AVLTreeNode<T> {

    T data;
    AVLTreeNode<T> left;
    AVLTreeNode<T> right;
    int height;

    //Constructor
    public AVLTreeNode(T data) {
        this.data = data;
        this.left = null;
        this.right = null;
        this.height = 1;
    }

}
