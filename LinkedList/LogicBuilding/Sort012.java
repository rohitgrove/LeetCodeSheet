public class Sort012 {
    public static Node createList(Node head, int val) {
        Node head0 = new Node(-1);
        Node curr = head0;
        Node temp = head;
        while (temp != null) {
            if (temp.data == val) {
                curr.next = new Node(val);
                curr = curr.next;
            }
            temp = temp.next;
        }

        head0 = head0.next;
        return head0;
    }

    public static Node segregate(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node head0 = createList(head, 0);
        Node head1 = createList(head, 1);
        Node head2 = createList(head, 2);

        Node temp = head0;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = head1;

        temp = head1;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = head2;

        return head0;
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.insertAtHead(1);
        ll.insertAtTail(2);
        ll.insertAtTail(2);
        ll.insertAtTail(1);
        ll.insertAtTail(2);
        ll.insertAtTail(0);
        ll.insertAtTail(2);
        ll.insertAtTail(2);

        ll.printLL();
        ll.printLL(segregate(ll.head));
    }
}
