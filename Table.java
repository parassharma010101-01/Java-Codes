class Table {

    void printTable(int num) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }

    void printTable(int num, int limit) {
        for (int i = 1; i <= limit; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }

    public static void main(String[] args) {
        Table t = new Table();

        t.printTable(5);

        System.out.println();

        t.printTable(7, 15);
    }
}