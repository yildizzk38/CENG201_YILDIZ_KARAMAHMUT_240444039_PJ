//It’s the class that keeps a single meal from the menu, along with its category, price, and prep time.
public class MenuItem {
    private String name;
    private String category;
    private double price;
    private int prepTime;

    public MenuItem(String name, String category, double price, int prepTime) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.prepTime = prepTime;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getPrepTime() {
        return prepTime;
    }

    @Override
    public String toString() {
        return String.format("%s [%s] - %.2f TL (%d dk)", name, category, price, prepTime);
    }
}