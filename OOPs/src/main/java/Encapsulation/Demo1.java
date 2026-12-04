package Encapsulation;

public class Demo1 {
    public static void main(String[] args) {
        Student student = new Student();


        student.setId(1);
        student.setName("komal");
        student.setAddress("pune");

        System.out.println(student.getId());
        System.out.println(student.getName());
        System.out.println(student.getAddress());
    }
}
