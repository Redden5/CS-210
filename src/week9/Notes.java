package week9;

public class Notes {
    /*
    Tree- root-branch-leaf nodes
    tree height- number of branches to reach the lowest node
    Binary Tree- 0,1,2 children nodes allowed to each parent node
        height = 2^(h+1) - 1
        Perfect Binary Tree - Every node has 2 children
        Complete Binary Tree - Last level is not full, but every level before is full
        Full Binary Tree - Every node that has any children has 2 but some have 0

                 6
             5      4
           3   1   7   8
            9   10

        Non-Linear - can traverse tree in many different ways
        Level Order: Go down the levels of the tree from left to right: 6,5,4,3,1,7,8,9,10
        Pre Order:MLR 6,5,3,9,1,10,4,7,8
        In Order:LMR 3,9,5,1,10,6,7,4,8
        Post Order:LRM 9,3,10,1,5,7,8,4,6

        Linked List Implementation- Node: T data, Node left, Node right
        Array Implementation: i = parent node, left children = 2i+1, right children = 2i+2

     */
}
