class Interest {

    void calculate(int p, int r, int t) {
        int si = (p * r * t) / 100;
        System.out.println("Simple Interest = " + si);
    }

    void calculate(double p, double r, double t) {
        double ci = p * Math.pow((1 + r / 100), t) - p;
        System.out.println("Compound Interest = " + ci);
    }

    public static void main(String[] args) {
        Interest i = new Interest();

        i.calculate(10000, 5, 2);
        i.calculate(10000.0, 5.0, 2.0);
    }
}