class Product {
    int productId;
    String productName;
    int quantity;
    double price;

    void input(int id, String name, int q, double p) {
        productId = id;
        productName = name;
        quantity = q;
        price = p;
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Product p = new Product();

        p.input(1, "Laptop", 5, 55000);

        p.display();
    }
}