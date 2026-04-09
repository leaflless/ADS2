package BinaryTree;

class Node5 {
    int value;
    Node5 left, right;

    Node5(int value) {
        this.value = value;
    }
}

class BinaryTree5 {
    Node5 root;

    boolean isEmpty() {
        return root == null;
    }

    void deleteTree() {
        root = null;
    }
}

public class task5binary {
    public static void main(String[] args) {
        BinaryTree5 tree = new BinaryTree5();

        System.out.println("Is tree empty? " + tree.isEmpty());

        tree.root = new Node5(5);

        System.out.println("Is tree empty? " + tree.isEmpty());

        tree.deleteTree();

        System.out.println("Is tree empty? " + tree.isEmpty());
    }
}