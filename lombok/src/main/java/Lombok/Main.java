package Lombok;

public class Main {
    public static void main(String[] args) {
        Student student = Student.builder()
                .name("Błażej")
                .age(25)
                .build();
        System.out.println(student);
//        Student s2 = new Student("Kacper", 30);
//
//        System.out.println(s1.getName());
//        System.out.println(s2.getAge());
//
//        System.out.println(s1.equals(s2));
//        System.out.println(s1.hashCode() == s2.hashCode());
//
//        s1.setAge(20);
//        System.out.println(s1);
    }
}
