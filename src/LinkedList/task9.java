package LinkedList;

class Node9 {
    int data;
    Node9 next;

    Node9(int data) {
        this.data = data;
        this.next = null;
    }
}

public class task9 {
    Node9 head;

    void reverse() {
        Node9 prev = null;
        Node9 curr = head;

        while (curr != null) {
            Node9 next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
    }
}