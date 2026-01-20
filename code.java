class Student {
    String name;
    int age;
    String course;

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }

    public static void main(String[] args) {
        System.out.println("Student Information");
        System.out.println("-------------------");

        Student student = new Student();
        student.name = "Aurelyn May Palamara";
        student.age = 20;
        student.course = "BSIT";

        student.displayInfo();
    }
}