public class AddTwoNumbers {
    public static  Node addTwoNumbers(Node num1, Node num2) {
        Node ans = new Node(-1);
        Node it = ans;

        int carry = 0;

        while (num1 != null || num2 != null || carry != 0) {
            int val1 = num1 != null ? num1.data : 0;
            int val2 = num2 != null ? num2.data : 0;

            int sum = val1 + val2 + carry;
            int digit = sum % 10;
            carry = sum / 10;

            Node newNode = new Node(digit);
            it.next = newNode;
            it = it.next;
            num1 = num1 != null ? num1.next : null;
            num2 = num2 != null ? num2.next : null;
        }

        return ans.next;
    }

    public static void main(String[] args) {
        LinkedList ll1 = new LinkedList();
        ll1.insertAtHead(2);
        ll1.insertAtTail(4);
        ll1.insertAtTail(3);
        ll1.printLL();

        LinkedList ll2 = new LinkedList();
        ll2.insertAtHead(5);
        ll2.insertAtTail(6);
        ll2.insertAtTail(4);
        ll2.printLL();

        ll2.printLL(addTwoNumbers(ll1.head, ll2.head));
        System.out.println(70 % 10);
    }
}
