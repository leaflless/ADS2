package LinkedList;

class Node5 {
    int data;
    Node5 next;

    Node5(int data) {
        this.data = data;
        this.next = null;
    }
}

public class task5 {
    Node5 head;

    boolean search(int key) {
        Node5 temp = head;

        while (temp != null) {
            if (temp.data == key) return true;
            temp = temp.next;
        }

        return false;
    }
}