package BinaryTree;

class Node3 {
    int value;
    Node3 left, right;

    Node3(int value) {
        this.value = value;
    }
}

class BinaryTree3 {
    Node3 root;
    int even = 0;
    int odd = 0;

    Node3 insert(Node3 root, int value) {
        if (root == null) return new Node3(value);

        if (value < root.value)
            root.left = insert(root.left, value);
        else
            root.right = insert(root.right, value);

        return root;
    }

    void countEvenOdd(Node3 root) {
        if (root == null) return;

        if (root.value % 2 == 0)
            even++;
        else
            odd++;

        countEvenOdd(root.left);
        countEvenOdd(root.right);
    }
}

public class task3binary {
    public static void main(String[] args) {
        BinaryTree3 tree = new BinaryTree3();

        tree.root = tree.insert(tree.root, 5);
        tree.insert(tree.root, 2);
        tree.insert(tree.root, 7);
        tree.insert(tree.root, 8);

        tree.countEvenOdd(tree.root);

        System.out.println("Even: " + tree.even);
        System.out.println("Odd: " + tree.odd);
    }
}