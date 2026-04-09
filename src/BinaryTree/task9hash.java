package BinaryTree;

class HashTable3 {
    int[] table = new int[10];

    void add(int value) {
        int index = value % 10;
        table[index] = value;
    }

    int findMax() {
        int max = Integer.MIN_VALUE;
        for (int i : table)
            if (i != 0 && i > max)
                max = i;
        return max;
    }

    int findMin() {
        int min = Integer.MAX_VALUE;
        for (int i : table)
            if (i != 0 && i < min)
                min = i;
        return min;
    }

    void print() {
        for (int i : table)
            System.out.print(i + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        HashTable3 ht = new HashTable3();

        ht.add(18);
        ht.add(4);
        ht.add(29);

        ht.print();

        System.out.println("Min = " + ht.findMin());
        System.out.println("Max = " + ht.findMax());
    }
}