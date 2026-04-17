class Product {
    String name;
    double price;
    boolean inStock;

    // constructor
    public Product(String name, double price, boolean inStock) {
        this.name = name;
        this.price = price;
        this.inStock = inStock;
    }

    // toString
    public String toString() {
        return name + " - $" + price + " - " + (inStock ? "In stock" : "Out of stock");
    }
}