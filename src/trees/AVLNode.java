// ==========================
// FILE: src/trees/AVLNode.java
// ==========================

package trees;

public class AVLNode {

    int key;
    int height;

    AVLNode left;
    AVLNode right;

    AVLNode(int d) {

        key = d;
        height = 1;
    }
}