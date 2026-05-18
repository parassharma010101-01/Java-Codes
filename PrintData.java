class PrintData {

    void print(int a) {
        System.out.println("Integer: " + a);
    }

    void print(double a) {
        System.out.println("Double: " + a);
    }

    void print(String a) {
        System.out.println("String: " + a);
    }

    public static void main(String[] args) {
        PrintData p = new PrintData();

        p.print(10);
        p.print(5.5);
        p.print("Hello Java");
    }
}