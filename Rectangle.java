class Rectangle {
    int length;
    int breadth;

    void input(int l, int b) {
        length = l;
        breadth = b;
    }

    int area() {
        return length * breadth;
    }

    public static void main(String[] args) {
        Rectangle r = new Rectangle();

        r.input(10, 5);

        System.out.println("Area = " + r.area());
    }
}