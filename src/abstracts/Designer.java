package abstracts;

public class Designer extends Employee{


    public Designer(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.45;
    }
}
