package LinkedList;

class Node3 {
    int data;
    Node3 next;

    Node3(int data) {
        this.data = data;
        this.next = null;
    }
}

public class task3 {
    Node3 head;

    void removeLast() {
        if (head == null || head.next == null) {
            head = null;
            return;
        }

        Node3 temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
    }
}
