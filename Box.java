class Box {
    int length;
    int breadth;

    // Default Constructor
    Box() {
        length = 0;
        breadth = 0;
    }

    // Parameterized Constructor
    Box(int l, int b) {
        length = l;
        breadth = b;
    }

    void display() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
    }

    public static void main(String[] args) {
        Box b1 = new Box();

        Box b2 = new Box(10, 5);

        b1.display();
        b2.display();
    }
}