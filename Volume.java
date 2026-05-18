class Volume {

    void volume(int side) {
        System.out.println("Volume of Cube = " + (side * side * side));
    }

    void volume(int length, int breadth, int height) {
        System.out.println("Volume of Cuboid = " + (length * breadth * height));
    }

    public static void main(String[] args) {
        Volume v = new Volume();

        v.volume(3);
        v.volume(4, 5, 6);
    }
}