public class StudentInfo {

    int id;
    String name;
    int age;
    double marks;

    void display() {

        System.out.println("Id : " + id);
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Marks : " + marks);
    }

    public static void main(String[] args) {

        StudentInfo s1 = new StudentInfo();

        s1.id = 101;
        s1.name = "Varun";
        s1.age = 19;
        s1.marks = 85;

        s1.display();

        System.out.println();
        StudentInfo s2 = new StudentInfo();

        s2.id = 102;
        s2.name = "Vinod";
        s2.age = 20;
        s2.marks = 90;
        s2.display();

        System.out.println();
        StudentInfo s3 = new StudentInfo();
        s3.id = 103;
        s3.name = "Hari";
        s3.age = 21;
        s3.marks = 95;
        s3.display();

    }
}
