public class LinkedList {
    Node head;

    void add(int v) {
        Node baru = new Node(v);
        if (head == null) head = baru;
        else {
            Node p = head;
            while (p.next != null) p = p.next;
            p.next = baru;
        }
    }

    boolean isEmpty() { return head == null; }

    Node removeFirst() {
        if (head == null) return null;
        Node removed = head;
        head = head.next;
        return removed;
    }
}
