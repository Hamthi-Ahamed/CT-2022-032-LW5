package Q6;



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
    private double weight;

    public Dog(String name, double weight) {
        super(name);
        this.weight = weight;
    }
    public String getType() {
        return "Dog";
    }
    public double getWeight() {
        return weight;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }
}
class Cat extends Pet {
    private String coatColor;
    public Cat(String name,String coatColor) {
        super(name);
        this.coatColor = coatColor;
    }
    public String getType() {
        return "Cat";
    }
    public String getCoatColor() {
        return coatColor;
    }
    public void setCoatColor(String coatColor) {
        this.coatColor = coatColor;
    }
}



