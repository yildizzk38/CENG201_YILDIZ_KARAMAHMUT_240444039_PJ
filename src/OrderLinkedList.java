// Custom singly linked list to store and manage active restaurant orders.
public class OrderLinkedList {
    private static class Node {
        Order data;
        Node next;

        Node(Order data) {
            this.data = data;
        }
    }

    private Node head;
    private int size;

    // Appends a new order to the end of the linked list.
    public void insertAtEnd(Order order) {
        Node newNode = new Node(order);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    // Inserts an order at the head of the list (useful for priority orders).
    public void insertAtFront(Order order) {
        Node newNode = new Node(order);
        newNode.next = head;
        head = newNode;
        size++;
    }

    // Searches for an order by its unique ID.
    public Order findById(int orderId) {
        Node current = head;
        while (current != null) {
            if (current.data.getOrderId() == orderId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // Deletes an order node by matching order ID.
    public boolean removeById(int orderId) {
        if (head == null) {
            return false;
        }

        if (head.data.getOrderId() == orderId) {
            head = head.next;
            size--;
            return true;
        }

        Node prev = head;
        Node current = head.next;
        while (current != null) {
            if (current.data.getOrderId() == orderId) {
                prev.next = current.next;
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    // Converts linked list nodes into an array for sorting operations.
    public Order[] toArray() {
        Order[] arr = new Order[size];
        Node current = head;
        int index = 0;
        while (current != null) {
            arr[index++] = current.data;
            current = current.next;
        }
        return arr;
    }

    public void displayAll() {
        if (head == null) {
            System.out.println("Active order list is empty.");
            return;
        }
        Node current = head;
        while (current != null) {
            current.data.printOrderDetails();
            current = current.next;
        }
    }
}