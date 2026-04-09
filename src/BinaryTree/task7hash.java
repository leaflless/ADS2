package BinaryTree;

class HashTable1 {
    int[] table = new int[10];

    void add(int value) {
        int index = value % 10;
        table[index] = value;
    }

    void remove(int value) {
        int index = value % 10;
        table[index] = 0;
    }

    void print() {
        for (int i : table)
            System.out.print(i + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        HashTable1 ht = new HashTable1();

        ht.add(15);
        ht.add(22);
        ht.add(37);

        System.out.println("After adding:");
        ht.print();

        ht.remove(22);

        System.out.println("After removing 22:");
        ht.print();
    }
}