package BinaryTree;

class HashTable4 {
    int[] table = new int[10];

    void add(int value) {
        int index = value % 10;
        table[index] = value;
    }

    void printEvenOdd() {
        System.out.print("Even: ");
        for (int i : table)
            if (i != 0 && i % 2 == 0)
                System.out.print(i + " ");

        System.out.println();

        System.out.print("Odd: ");
        for (int i : table)
            if (i != 0 && i % 2 != 0)
                System.out.print(i + " ");

        System.out.println();
    }

    void print() {
        for (int i : table)
            System.out.print(i + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        HashTable4 ht = new HashTable4();

        ht.add(11);
        ht.add(20);
        ht.add(7);
        ht.add(14);

        ht.print();
        ht.printEvenOdd();
    }
}