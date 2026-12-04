package LinkedList;

public class Student {
    private String name;
    public Student(String name){
        this.name = name;
    }
    public static void main(String[] args) {
        Student s1 = new Student("Vishal");
        System.out.println(s1.name);
    }
}
