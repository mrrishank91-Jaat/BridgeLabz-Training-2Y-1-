package LinkedList;

public class BasicLinkedList {
    private Node head;

    public void addFirst(int data) {
        Node node = new Node(data);
        node.next = head;
        head = node;
    }

    public void addLast(int data) {
        Node node = new Node(data);
        if (head == null) {
            head = node;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = node;
    }

    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }

    public static void main(String[] args) {
        BasicLinkedList list = new BasicLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addFirst(5);
        list.display();
    }
}
