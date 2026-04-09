package LinkedList;

class Node6 {
    int data;
    Node6 next;

    Node6(int data) {
        this.data = data;
        this.next = null;
    }
}

public class task6 {
    Node6 head;

    void insert(int data, int pos) {
        Node6 newNode = new Node6(data);

        if (pos == 0) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node6 temp = head;
        for (int i = 0; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) return;

        newNode.next = temp.next;
        temp.next = newNode;
    }
}