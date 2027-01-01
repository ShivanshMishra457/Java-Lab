class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println(name + " : " + marks + " @" + Integer.toHexString(hashCode()));
    }
}

class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Amit", 85);
        Student s2 = new Student("Priya", 92);
        Student s3 = s1;   // no new object, only a new reference

        s3.marks = 90;     // changes s1 too

        s1.display();
        s2.display();
        s3.display();
        System.out.println("s1 == s3 : " + (s1 == s3));
        System.out.println("s1 == s2 : " + (s1 == s2));
    }
}