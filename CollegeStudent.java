class CollegeStudent {
    int rollNo;
    String name;
    String course;

    void input(int r, String n, String c) {
        rollNo = r;
        name = n;
        course = c;
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
    }

    public static void main(String[] args) {
        CollegeStudent s = new CollegeStudent();

        s.input(101, "Paras", "B.Tech");

        s.display();
    }
}