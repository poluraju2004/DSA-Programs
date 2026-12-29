package avl;

public class Main {
    public static void main(String[] args) {
       AVLTrees tree=new AVLTrees();

        // Insert elements.
        int[] values = {10, 20, 30, 40, 50, 25};

        for (int value : values) {
            tree.addNode(value);
        }

        System.out.println("After insertion:");
        tree.inOrder();
        tree.preOrder();
        tree.postOrder();

        System.out.println("Balance factors:");
        tree.displayBalanceFactors();

        // Search operation.
        int searchKey = 25;
        System.out.println("Search " + searchKey + ": "
                + (tree.search(searchKey) ? "Found" : "Not Found"));

        // Delete operation.
        System.out.println("Deleting 40...");
        tree.deleteNode(40);

        System.out.println("After deletion:");
        tree.inOrder();
        tree.preOrder();
        tree.postOrder();

        System.out.println("Balance factors after deletion:");
        tree.displayBalanceFactors();
    }
}
