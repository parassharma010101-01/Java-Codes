class Distance {

    void distance(int meters) {
        System.out.println("Distance in KM = " + (meters / 1000.0));
    }

    void distance(double kilometers) {
        System.out.println("Distance in Meters = " + (kilometers * 1000));
    }

    public static void main(String[] args) {
        Distance d = new Distance();

        d.distance(5000);
        d.distance(2.5);
    }
}