package avl;

public class AVLTrees {
    Node root;

    // Returns -1 for an empty subtree.
    int height(Node node) {
        return node == null ? -1 : node.height;
    }

    // Balance factor = left subtree height - right subtree height.
    int getBalance(Node node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    // Recalculate the height of a node.
    void updateHeight(Node node) {
        if (node != null) {
            node.height = 1 + Math.max(height(node.left), height(node.right));
        }
    }

    // Right rotation (LL case).
    Node rightRotate(Node y) {
        Node x = y.left;
        Node t2 = x.right;

        x.right = y;
        y.left = t2;

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    // Left rotation (RR case).
    Node leftRotate(Node x) {
        Node y = x.right;
        Node t2 = y.left;

        y.left = x;
        x.right = t2;

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    // Insert a key and return the new root of this subtree.
    Node insert(Node node, int key) {
        if (node == null) {
            return new Node(key);
        }

        if (key < node.key) {
            node.left = insert(node.left, key);
        } else if (key > node.key) {
            node.right = insert(node.right, key);
        } else {
            return node; // Duplicate keys are not inserted.
        }

        updateHeight(node);
        int balance = getBalance(node);

        // LL case.
        if (balance > 1 && key < node.left.key) {
            return rightRotate(node);
        }

        // RR case.
        if (balance < -1 && key > node.right.key) {
            return leftRotate(node);
        }

        // LR case.
        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL case.
        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Public insertion method.
    public void addNode(int key) {
        root = insert(root, key);
    }

    // Find the smallest node in a subtree.
    Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    // Delete a key and return the new root of this subtree.
    Node delete(Node node, int key) {
        if (node == null) {
            return null;
        }

        if (key < node.key) {
            node.left = delete(node.left, key);
        } else if (key > node.key) {
            node.right = delete(node.right, key);
        } else {
            // Case 1 and 2: zero or one child.
            if (node.left == null || node.right == null) {
                Node child = (node.left != null) ? node.left : node.right;
                node = child;
            } else {
                // Case 3: two children. Replace with inorder successor.
                Node successor = minValueNode(node.right);
                node.key = successor.key;
                node.right = delete(node.right, successor.key);
            }
        }

        // If the deleted node was a leaf, this subtree is now empty.
        if (node == null) {
            return null;
        }

        updateHeight(node);
        int balance = getBalance(node);

        // LL case.
        if (balance > 1 && getBalance(node.left) >= 0) {
            return rightRotate(node);
        }

        // LR case.
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RR case.
        if (balance < -1 && getBalance(node.right) <= 0) {
            return leftRotate(node);
        }

        // RL case.
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Public deletion method.
    public void deleteNode(int key) {
        root = delete(root, key);
    }

    // Search for a key.
    public boolean search(int key) {
        Node current = root;

        while (current != null) {
            if (key == current.key) {
                return true;
            } else if (key < current.key) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return false;
    }

    // Inorder traversal: Left, Root, Right.
    void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.key + " ");
            inorder(node.right);
        }
    }

    public void inOrder() {
        System.out.print("AVL Tree (Inorder): ");
        inorder(root);
        System.out.println();

        if (root == null) {
            System.out.println("Tree is empty.");
        } else {
            System.out.println("Root: " + root.key);
            System.out.println("Height: " + root.height);
            System.out.println("Root Balance Factor: " + getBalance(root));
        }
    }

    // Preorder traversal: Root, Left, Right.
    void preorder(Node node) {
        if (node != null) {
            System.out.print(node.key + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }

    public void preOrder() {
        System.out.print("Preorder: ");
        preorder(root);
        System.out.println();
    }

    // Postorder traversal: Left, Right, Root.
    void postorder(Node node) {
        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.key + " ");
        }
    }

    public void postOrder() {
        System.out.print("Postorder: ");
        postorder(root);
        System.out.println();
    }

    // Display the balance factor of every node.
    void displayBalanceFactors(Node node) {
        if (node != null) {
            displayBalanceFactors(node.left);
            System.out.println("Node: " + node.key
                    + ", Height: " + node.height
                    + ", Balance Factor: " + getBalance(node));
            displayBalanceFactors(node.right);
        }
    }

    public void displayBalanceFactors() {
        if (root == null) {
            System.out.println("Tree is empty.");
        } else {
            displayBalanceFactors(root);
        }
    }
}

