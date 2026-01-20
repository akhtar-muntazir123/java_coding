class LinkedL {
    Node head;

    class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }

    }

    public void addFirst(String data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        } else {
            newNode.next = head;
            head = newNode;
        }

    }

    public void addLast(String data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;
        }

        currNode.next = newNode;
    }

    public String deleteFirst() {
        if (head == null) {
            System.out.println("nothing to be deleted ");
            return null;
        }
        String val = head.data;
        head = head.next;
        return val;
    }

    public String deleteLast() {
        if (head == null) {
            System.out.println("nothing to be deleted");
            return null;
        }
        Node currNode = head;
        while (currNode.next.next != null) {
            currNode = currNode.next;
        }
        String deletedData = currNode.next.data;
        currNode.next = null;
        return deletedData;
    }

    public void printList() {
        if (head == null)
            return;
        Node currNode = head;
        while (currNode != null) {
            System.out.println(currNode.data + "->");
            currNode = currNode.next;
        }

    }

    public static void main(String args[]) {
        LinkedL list = new LinkedL();
        list.addFirst("Muntazir");
        System.out.println(list.deleteFirst());

    }
}