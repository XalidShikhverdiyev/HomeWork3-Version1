package abstracts;

public class Main {
    static void main() {
        System.out.println("====== Designer Info ======");
        Designer designer = new Designer("Famil", 21);
        System.out.println(designer.displayInfo());
        System.out.println(designer.calculateBonus());

        System.out.println("====== Developer Info ======");
        Developer developer = new Developer("Ali" , 34);
        System.out.println(developer.displayInfo());
        System.out.println(developer.calculateBonus());

        System.out.println("====== Manager Info ======");
        Manager manager = new Manager("Sakit" , 29);
        System.out.println(manager.displayInfo());
        System.out.println(manager.calculateBonus());
    }
}
