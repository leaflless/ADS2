package LinkedList;

class Node8 {
    int data;
    Node8 next;

    Node8(int data) {
        this.data = data;
        this.next = null;
    }
}

public class task8 {
    Node8 head;

    void merge(task8 other) {
        if (head == null) {
            head = other.head;
            return;
        }

        Node8 temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = other.head;
    }
}
