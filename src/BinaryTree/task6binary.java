package BinaryTree;

class Node6 {
    int value;
    Node6 left, right;

    Node6(int value) {
        this.value = value;
    }
}

class BinaryTree6 {
    Node6 root;

    Node6 insert(Node6 root, int value) {
        if (root == null) return new Node6(value);

        if (value < root.value)
            root.left = insert(root.left, value);
        else
            root.right = insert(root.right, value);

        return root;
    }

    int height(Node6 root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }
}

public class task6binary {
    public static void main(String[] args) {
        BinaryTree6 tree = new BinaryTree6();

        tree.root = tree.insert(tree.root, 5);
        tree.insert(tree.root, 3);
        tree.insert(tree.root, 7);
        tree.insert(tree.root, 2);
        tree.insert(tree.root, 4);

        System.out.println("Height: " + tree.height(tree.root));
    }
}