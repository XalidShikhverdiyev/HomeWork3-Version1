package animals;

public class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String eat(){
        return getName() + " eating";
    }

    public String sleep(){
        return getName() + " is sleeping";
    }

    public String makeSound(){
        return getName() + " makes sound";
    }
}
