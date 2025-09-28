public class Product {
    private String productId;
    private String name;
    private String description;
    private double price;
    private boolean available;

    public Product(String p1, String laptop, String highPerformanceLaptop, double v, String brandA) {
        this.productId = p1;
        this.name = laptop;
        this.description = highPerformanceLaptop;
        this.price = v;
        this.available = true; // Default to available
    }

    public boolean isAvailable()
    {
       return this.available;
    }

    public double getPrice() {
        return this.price;
    }

    public String getName() {
        return this.name;
    }

    public Object getProductId() {
        return this.productId;
    }
}
