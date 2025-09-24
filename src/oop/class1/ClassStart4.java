package oop.class1;

public class ClassStart4 {
    public static void main(String[] args) {

        Student[] students = new Student[2];

        students[0] = new Student();
        students[1] = new Student();

        students[0].name = "홍길동";
        students[0].age = 15;
        students[0].grade = 90;

        students[1].name = "장발장";
        students[1].age = 16;
        students[1].grade = 80;

        for(int i=0; i<students.length; i++){
            System.out.println("이름: " + students[i].name + " 나이: " + students[i].age + "세 성적: " + students[i].grade + "점");
        }

        System.out.println("=== 향상된 for문 사용 ===");

        for(Student stu : students) {
            System.out.println("이름: " + stu.name + " 나이: " + stu.age + "세 성적: " + stu.grade + "점");
        }
    }
}