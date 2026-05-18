class Area {

    void area(int side) {
        System.out.println("Area of Square = " + (side * side));
    }

    void area(int length, int breadth) {
        System.out.println("Area of Rectangle = " + (length * breadth));
    }

    public static void main(String[] args) {
        Area a = new Area();

        a.area(5);
        a.area(10, 4);
    }
}