// Holds customer order details and manages ordered items using a singly linked list.
public class Order {
    private static class ItemNode {
        MenuItem item;
        int quantity;
        ItemNode next;

        ItemNode(MenuItem item, int quantity) {
            this.item = item;
            this.quantity = quantity;
        }
    }

    private int orderId;
    private int tableNumber;
    private boolean vip;
    private String status;
    private ItemNode head;
    private double totalAmount;
    private int totalPrepTime;

    public Order(int orderId, int tableNumber, boolean vip) {
        this.orderId = orderId;
        this.tableNumber = tableNumber;
        this.vip = vip;
        this.status = "CREATED";
    }

    // Adds an item to the order or increments quantity if it already exists.
    public void addItem(MenuItem item, int quantity) {
        if (item == null || quantity <= 0) {
            return;
        }

        ItemNode current = head;
        while (current != null) {
            if (current.item.getName().equalsIgnoreCase(item.getName())) {
                current.quantity += quantity;
                recalculateTotals();
                return;
            }
            current = current.next;
        }

        ItemNode newNode = new ItemNode(item, quantity);
        if (head == null) {
            head = newNode;
        } else {
            ItemNode tail = head;
            while (tail.next != null) {
                tail = tail.next;
            }
            tail.next = newNode;
        }
        recalculateTotals();
    }

    // Removes an item from the linked list by its name.
    public boolean removeItem(String itemName) {
        if (head == null) {
            return false;
        }

        if (head.item.getName().equalsIgnoreCase(itemName)) {
            head = head.next;
            recalculateTotals();
            return true;
        }

        ItemNode prev = head;
        ItemNode current = head.next;
        while (current != null) {
            if (current.item.getName().equalsIgnoreCase(itemName)) {
                prev.next = current.next;
                recalculateTotals();
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    // Updates total bill and estimated preparation time after list changes.
    private void recalculateTotals() {
        double sumPrice = 0.0;
        int maxPrep = 0;

        ItemNode current = head;
        while (current != null) {
            sumPrice += current.item.getPrice() * current.quantity;
            if (current.item.getPrepTime() > maxPrep) {
                maxPrep = current.item.getPrepTime();
            }
            current = current.next;
        }

        this.totalAmount = sumPrice;
        this.totalPrepTime = maxPrep;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public boolean isVip() {
        return vip;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public int getTotalPrepTime() {
        return totalPrepTime;
    }

    public void printOrderDetails() {
        String tag = vip ? " [VIP]" : "";
        System.out.printf("Order #%d%s | Table %d | Status: %s | Total: $%.2f | Est. Time: %d min%n",
                orderId, tag, tableNumber, status, totalAmount, totalPrepTime);
        ItemNode current = head;
        while (current != null) {
            System.out.printf("   * %dx %s ($%.2f)%n",
                    current.quantity, current.item.getName(),
                    current.item.getPrice() * current.quantity);
            current = current.next;
        }
    }

    @Override
    public String toString() {
        String tag = vip ? " [VIP]" : "";
        return String.format("Order #%d%s (Table %d, %s, $%.2f, %d min)",
                orderId, tag, tableNumber, status, totalAmount, totalPrepTime);
    }
}