public class Student {
    private String name;
    private int age;
    private double grade;

    public Student(String name, int age, double grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String study(){
        return getName() + " is studying";
    }

    public String introduce(){
        return getName() + " is" + getAge() + " years old";
    }

    public String displayGrade(){
        return getName() + "'s" + " " + "grade" + " is " + getAge();
    }
}
