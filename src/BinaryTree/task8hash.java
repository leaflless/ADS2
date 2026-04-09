package BinaryTree;

class HashTable2 {
    int[] table = new int[10];

    void add(int value) {
        int index = value % 10;
        table[index] = value;
    }

    int sum() {
        int s = 0;
        for (int i : table)
            s += i;
        return s;
    }

    void print() {
        for (int i : table)
            System.out.print(i + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        HashTable2 ht = new HashTable2();

        ht.add(12);
        ht.add(25);
        ht.add(7);

        ht.print();
        System.out.println("Sum = " + ht.sum());
    }
}