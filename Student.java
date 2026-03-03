class Student {
    int m1, m2, m3;
    int total;
    float average;

    void calculate() {
        total = m1 + m2 + m3;
        average = total / 3.0f;
    }

    void display() {
        System.out.println("Total Marks = " + total);
        System.out.println("Average = " + average);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.m1 = 80;
        s.m2 = 75;
        s.m3 = 90;

        s.calculate();
        s.display();
    }
}
