class Temperature {

    void convert(int celsius) {
        double fahrenheit = (celsius * 9 / 5) + 32;
        System.out.println("Fahrenheit = " + fahrenheit);
    }

    void convert(double fahrenheit) {
        double celsius = (fahrenheit - 32) * 5 / 9;
        System.out.println("Celsius = " + celsius);
    }

    public static void main(String[] args) {
        Temperature t = new Temperature();

        t.convert(30);
        t.convert(98.6);
    }
}