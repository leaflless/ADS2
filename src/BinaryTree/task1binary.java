package BinaryTree;

class Node1 {
    int value;
    Node1 left, right;

    Node1(int value) {
        this.value = value;
    }
}

class BinaryTree1 {
    Node1 root;

    Node1 insert(Node1 root, int value) {
        if (root == null) return new Node1(value);

        if (value < root.value)
            root.left = insert(root.left, value);
        else
            root.right = insert(root.right, value);

        return root;
    }

    void print(Node1 root) {
        if (root != null) {
            print(root.left);
            System.out.print(root.value + " ");
            print(root.right);
        }
    }
}

public class task1binary {
    public static void main(String[] args) {
        BinaryTree1 tree = new BinaryTree1();

        tree.root = tree.insert(tree.root, 5);
        tree.insert(tree.root, 3);
        tree.insert(tree.root, 7);
        tree.insert(tree.root, 2);

        tree.print(tree.root);
    }
}