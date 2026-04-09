package LinkedList;

class Node10 {
    int data;
    Node10 next;

    Node10(int data) {
        this.data = data;
        this.next = null;
    }
}

public class task10 {
    Node10 head;

    Node10 insertSorted(Node10 sorted, Node10 node) {
        if (sorted == null || sorted.data >= node.data) {
            node.next = sorted;
            return node;
        }

        Node10 temp = sorted;
        while (temp.next != null && temp.next.data < node.data) {
            temp = temp.next;
        }

        node.next = temp.next;
        temp.next = node;

        return sorted;
    }

    void sort() {
        Node10 sorted = null;
        Node10 curr = head;

        while (curr != null) {
            Node10 next = curr.next;
            sorted = insertSorted(sorted, curr);
            curr = next;
        }

        head = sorted;
    }
}