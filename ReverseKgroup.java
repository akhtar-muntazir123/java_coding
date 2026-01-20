
class ReverseKgroup {

    class Node {
        int data;
        Node next;

        Node(int key) {
            data = key;
            next = null;
        }
    }

    public Node reverseKGroup(Node head, int k) {
        if (head == null || k <= 1)
            return head;

        Node curr = head;
        Node prev = null;
        Node next = null;

        int count = 0;

        // Step 1: check if k nodes exist
        Node temp = head;
        for (int i = 0; i < k; i++) {
            if (temp == null)
                return head;
            temp = temp.next;
        }

        // Step 2: reverse k nodes
        while (count < k && curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            count++;
        }

        // Step 3: recursively reverse remaining list
        if (next != null) {
            head.next = reverseKGroup(next, k);
        }

        // Step 4: prev is new head
        return prev;
    }

    public static void main(String[] args) {
        ReverseKgroup list = new ReverseKgroup();
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        Node head = list.new Node(1);
        Node curr = head;
        for (int i = 1; i < arr.length; i++) {
            curr.next = list.new Node(arr[i]);
            curr = curr.next;
        }

        int k = 3;
        head = list.reverseKGroup(head, k);
        curr = head;
        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.next;
        }
    }
}