package person;

public class Main {
    static void main() {
        System.out.println("====== Teacher ======");
        Teacher teacher = new Teacher("Kamil" , 34 , "Matimatics");
        System.out.println(teacher.info());
        System.out.println(teacher.getSubject());
        System.out.println(teacher.teach());

        System.out.println("====== Student ======");
        Student student = new Student("Amil" , 12 , 3212);
        System.out.println(student.study());
    }
}
