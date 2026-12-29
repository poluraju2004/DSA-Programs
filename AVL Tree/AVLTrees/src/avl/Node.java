package avl;

class Node {
    int key;
    int height;
    Node left, right;

    Node(int key) {
        this.key = key;
        this.height = 0; // Leaf node height = 0
    }
}
