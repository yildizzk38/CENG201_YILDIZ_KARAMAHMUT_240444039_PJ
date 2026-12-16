// Custom LIFO stack used to track recent operations and support undo functionality.
public class ActionStack {
    private static class Node {
        String actionText;
        Order snapshotOrder;
        String previousStatus;
        Node next;

        Node(String actionText, Order snapshotOrder, String previousStatus) {
            this.actionText = actionText;
            this.snapshotOrder = snapshotOrder;
            this.previousStatus = previousStatus;
        }
    }

    private Node top;
    private int size;

    // Pushes a new action record onto the top of the stack.
    public void push(String actionText, Order order, String previousStatus) {
        Node newNode = new Node(actionText, order, previousStatus);
        newNode.next = top;
        top = newNode;
        size++;
    }

    // Pops the latest action and restores the order's previous status.
    public String undoLastAction() {
        if (isEmpty()) {
            return "No actions available to undo.";
        }
        Node popped = top;
        top = top.next;
        size--;

        if (popped.snapshotOrder != null && popped.previousStatus != null) {
            popped.snapshotOrder.setStatus(popped.previousStatus);
        }
        return "Undone -> " + popped.actionText;
    }

    public String peekAction() {
        return isEmpty() ? "Action history is empty." : top.actionText;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

    public void displayHistory() {
        if (isEmpty()) {
            System.out.println("Action history is empty.");
            return;
        }
        Node current = top;
        int idx = 1;
        while (current != null) {
            System.out.println("  " + idx + ". " + current.actionText);
            current = current.next;
            idx++;
        }
    }
}