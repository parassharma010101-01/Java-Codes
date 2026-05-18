class Mobile {
    String brand;
    int price;
    int storage;

    void input(String b, int p, int s) {
        brand = b;
        price = p;
        storage = s;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Storage: " + storage + "GB");
    }

    public static void main(String[] args) {
        Mobile m = new Mobile();

        m.input("Samsung", 25000, 128);

        m.display();
    }
}