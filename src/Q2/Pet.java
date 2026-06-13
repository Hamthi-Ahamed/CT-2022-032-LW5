package Q2;

public class Pet {
    String name;

    public Pet(String name) {
        this.name = name;
    }
    public String getType() {
        return "Pet";
    }
    public String getName() {
        return name;
    }
}

class Dog extends Pet {
    public Dog(String name) {
        super(name);
    }
    public String getType() {
        return "Dog";
    }
}

class Cat extends Pet {
    public Cat(String name) {
        super(name);
    }
    public String getType() {
        return "Cat";
    }
}