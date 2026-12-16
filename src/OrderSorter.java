// Implements sorting algorithms to organize orders and track operation counts.
public class OrderSorter {

    // Sorts orders in ascending order by total bill using Bubble Sort.
    public static void sortByAmountBubble(Order[] orders) {
        if (orders == null || orders.length < 2) {
            return;
        }
        int n = orders.length;
        int comparisons = 0;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                comparisons++;
                if (orders[j].getTotalAmount() > orders[j + 1].getTotalAmount()) {
                    Order temp = orders[j];
                    orders[j] = orders[j + 1];
                    orders[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            // Stop early if no swaps occurred during this pass.
            if (!swapped) {
                break;
            }
        }
        System.out.printf("Bubble Sort (By Amount) -> Comparisons: %d, Swaps: %d%n", comparisons, swaps);
    }

    // Sorts orders by estimated preparation time using Insertion Sort.
    public static void sortByPrepTimeInsertion(Order[] orders) {
        if (orders == null || orders.length < 2) {
            return;
        }
        int comparisons = 0;
        int shifts = 0;

        for (int i = 1; i < orders.length; i++) {
            Order key = orders[i];
            int j = i - 1;
            while (j >= 0) {
                comparisons++;
                if (orders[j].getTotalPrepTime() > key.getTotalPrepTime()) {
                    orders[j + 1] = orders[j];
                    shifts++;
                    j--;
                } else {
                    break;
                }
            }
            orders[j + 1] = key;
        }
        System.out.printf("Insertion Sort (By Prep Time) -> Comparisons: %d, Shifts: %d%n",
                comparisons, shifts);
    }

    // Sorts orders by order ID using Selection Sort.
    public static void sortByOrderIdSelection(Order[] orders) {
        if (orders == null || orders.length < 2) {
            return;
        }
        int n = orders.length;
        int comparisons = 0;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (orders[j].getOrderId() < orders[minIndex].getOrderId()) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Order temp = orders[i];
                orders[i] = orders[minIndex];
                orders[minIndex] = temp;
                swaps++;
            }
        }
        System.out.printf("Selection Sort (By Order ID) -> Comparisons: %d, Swaps: %d%n",
                comparisons, swaps);
    }
}

