package BinaryTree;

class Node4 {
    int value;
    Node4 left, right;

    Node4(int value) {
        this.value = value;
    }
}

class BinaryTree4 {
    Node4 root;

    Node4 insert(Node4 root, int value) {
        if (root == null) return new Node4(value);

        if (value < root.value)
            root.left = insert(root.left, value);
        else
            root.right = insert(root.right, value);

        return root;
    }

    int findMin(Node4 root) {
        while (root.left != null)
            root = root.left;
        return root.value;
    }

    int findMax(Node4 root) {
        while (root.right != null)
            root = root.right;
        return root.value;
    }
}

public class task4binary {
    public static void main(String[] args) {
        BinaryTree4 tree = new BinaryTree4();

        tree.root = tree.insert(tree.root, 5);
        tree.insert(tree.root, 2);
        tree.insert(tree.root, 9);
        tree.insert(tree.root, 1);

        System.out.println("Min: " + tree.findMin(tree.root));
        System.out.println("Max: " + tree.findMax(tree.root));
    }
}