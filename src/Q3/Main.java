package Q3;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Pet[] pets = new Pet[100];

        int count = 0;
        while (count < pets.length) {
            System.out.print("Enter the pet's name: ");
            String name = scanner.nextLine();

            if(name.equalsIgnoreCase("STOP")){
                break;
            }
            System.out.print("Enter the pet type for Dog(d),for Cat(c): ");
            char type = scanner.nextLine().charAt(0);

            if(type=='d'){
                Dog dog = new Dog(name);
                pets[count] = dog;
                count++;
            }else if(type=='c'){
                Cat cat = new Cat(name);
                pets[count] = cat;
                count++;
            }else{
                System.out.println("Invalid input!!!!");
            }
        }
        System.out.println("-----------Pet List-----------");

        if (count==0){
            System.out.println("No pets were Entered!");
        }else{
            System.out.println("-----------DOG List-----------");
            for (int i=0;i<count;i++) {
                if(pets[i] instanceof Dog){
                    System.out.println("Name: " + pets[i].getName() + " | Type: " + pets[i].getType());
                }
            }
            System.out.println("-----------CAT List-----------");
            for (int i=0;i<count;i++) {
                if(pets[i] instanceof Cat){
                    System.out.println("Name: " + pets[i].getName() + " | Type: " + pets[i].getType());
                }
            }
        }

    }
}