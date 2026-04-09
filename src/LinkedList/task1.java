package LinkedList;

class Node1 {
    int data;
    Node1 next;

    Node1(int data) {
        this.data = data;
        this.next = null;
    }
}

public class task1 {
    Node1 head;

    void addFirst(int data) {
        Node1 newNode = new Node1(data);
        newNode.next = head;
        head = newNode;
    }

    void print() {
        Node1 temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        task1 list = new task1();
        list.addFirst(1);
        list.addFirst(2);
        list.addFirst(3);
        list.print();
    }
}