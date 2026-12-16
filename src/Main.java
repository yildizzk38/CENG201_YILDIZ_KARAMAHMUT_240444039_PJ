// Driver class demonstrating Linked List, Queue, Stack, and Sorting scenarios.
public class Main {
    public static void main(String[] args) {
        MenuItem burger = new MenuItem("Classic Burger", "Main Course", 14.50, 15);
        MenuItem pasta = new MenuItem("Truffle Pasta", "Main Course", 16.00, 18);
        MenuItem lemonade = new MenuItem("Fresh Lemonade", "Beverage", 4.00, 3);
        MenuItem cheesecake = new MenuItem("Cheesecake", "Dessert", 7.50, 8);

        System.out.println("=== TASK 1: ORDER & ITEM MANAGEMENT WITH LINKED LIST ===");
        OrderLinkedList activeOrders = new OrderLinkedList();

        Order order1 = new Order(204, 5, false);
        order1.addItem(burger, 1);
        order1.addItem(lemonade, 2);
        order1.addItem(cheesecake, 1);
        order1.removeItem("Fresh Lemonade");

        Order order2 = new Order(201, 2, true);
        order2.addItem(pasta, 2);
        order2.addItem(lemonade, 2);

        Order order3 = new Order(209, 8, false);
        order3.addItem(burger, 2);
        order3.addItem(cheesecake, 2);

        activeOrders.insertAtEnd(order1);
        activeOrders.insertAtFront(order2);
        activeOrders.insertAtEnd(order3);
        activeOrders.displayAll();

        System.out.println("\n=== TASK 2: KITCHEN QUEUE (FIFO) ===");
        KitchenQueue kitchenQueue = new KitchenQueue();
        ActionStack actionStack = new ActionStack();

        enqueueAndLog(kitchenQueue, actionStack, order2);
        enqueueAndLog(kitchenQueue, actionStack, order1);
        enqueueAndLog(kitchenQueue, actionStack, order3);

        System.out.println("Next order in line (peek): " + kitchenQueue.peek());
        kitchenQueue.displayQueue();

        Order prepared = kitchenQueue.dequeue();
        if (prepared != null) {
            actionStack.push("Order #" + prepared.getOrderId() + " marked as READY",
                    prepared, "IN_KITCHEN");
            System.out.println("Order completed by kitchen: " + prepared);
        }

        System.out.println("\n=== TASK 3: ACTION STACK (UNDO/HISTORY) & SORTING ALGORITHMS ===");
        System.out.println(actionStack.undoLastAction());
        System.out.println("Order status after undo: " + prepared);
        System.out.println("Current action history:");
        actionStack.displayHistory();

        System.out.println();
        Order[] byAmount = activeOrders.toArray();
        OrderSorter.sortByAmountBubble(byAmount);
        for (Order o : byAmount) {
            System.out.println("  " + o);
        }

        System.out.println();
        Order[] byPrep = activeOrders.toArray();
        OrderSorter.sortByPrepTimeInsertion(byPrep);
        for (Order o : byPrep) {
            System.out.println("  " + o);
        }

        System.out.println();
        Order[] byId = activeOrders.toArray();
        OrderSorter.sortByOrderIdSelection(byId);
        for (Order o : byId) {
            System.out.println("  " + o);
        }

        System.out.println("\n=== TASK 4: INTEGRATED SYSTEM SUMMARY ===");
        System.out.println("Total registered orders: " + activeOrders.size());
        System.out.println("Orders waiting in kitchen: " + kitchenQueue.size());
    }

    // Helper method to enqueue an order and record the state transition on the stack.
    private static void enqueueAndLog(KitchenQueue queue, ActionStack stack, Order order) {
        String prevStatus = order.getStatus();
        queue.enqueue(order);
        stack.push("Order #" + order.getOrderId() + " added to kitchen queue", order, prevStatus);
    }
}
