package BinaryTree;

class Node2 {
    int value;
    Node2 left, right;

    Node2(int value) {
        this.value = value;
    }
}

class BinaryTree2 {
    Node2 root;

    Node2 insert(Node2 root, int value) {
        if (root == null) return new Node2(value);

        if (value < root.value)
            root.left = insert(root.left, value);
        else
            root.right = insert(root.right, value);

        return root;
    }

    Node2 delete(Node2 root, int value) {
        if (root == null) return null;

        if (value < root.value)
            root.left = delete(root.left, value);
        else if (value > root.value)
            root.right = delete(root.right, value);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            Node2 min = findMin(root.right);
            root.value = min.value;
            root.right = delete(root.right, min.value);
        }

        return root;
    }

    Node2 findMin(Node2 root) {
        while (root.left != null)
            root = root.left;
        return root;
    }

    void print(Node2 root) {
        if (root != null) {
            print(root.left);
            System.out.print(root.value + " ");
            print(root.right);
        }
    }
}

public class task2binary {
    public static void main(String[] args) {
        BinaryTree2 tree = new BinaryTree2();

        tree.root = tree.insert(tree.root, 5);
        tree.insert(tree.root, 3);
        tree.insert(tree.root, 7);
        tree.insert(tree.root, 2);

        tree.root = tree.delete(tree.root, 3);

        tree.print(tree.root);
    }
}