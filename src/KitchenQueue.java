// Custom FIFO queue representing the kitchen order preparation line.
public class KitchenQueue {
    private static class Node {
        Order order;
        Node next;

        Node(Order order) {
            this.order = order;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    // Adds an incoming order to the rear of the kitchen queue.
    public void enqueue(Order order) {
        order.setStatus("IN_KITCHEN");
        Node newNode = new Node(order);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    // Removes and returns the oldest order from the front of the queue.
    public Order dequeue() {
        if (isEmpty()) {
            return null;
        }
        Order removed = front.order;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        removed.setStatus("READY");
        return removed;
    }

    // Returns the next order to be prepared without removing it.
    public Order peek() {
        return isEmpty() ? null : front.order;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }

    public Order[] toArray() {
        Order[] arr = new Order[size];
        Node current = front;
        int idx = 0;
        while (current != null) {
            arr[idx++] = current.order;
            current = current.next;
        }
        return arr;
    }

    public void displayQueue() {
        if (isEmpty()) {
            System.out.println("Kitchen queue is empty.");
            return;
        }
        Node current = front;
        int pos = 1;
        while (current != null) {
            System.out.println("  " + pos + ". " + current.order);
            current = current.next;
            pos++;
        }
    }
}