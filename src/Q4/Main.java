package Q4;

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
                System.out.print("Enter Weight: ");
                double weight = scanner.nextDouble();
                scanner.nextLine();
                Dog dog = new Dog(name,weight);
                pets[count++] = dog;
            }else if(type=='c'){
                System.out.print("Enter colorCoat: ");
                String colorCoat = scanner.nextLine();
                Cat cat = new Cat(name,colorCoat);
                pets[count++] = cat;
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
                    System.out.println("Name: " + pets[i].getName() + " | Type: " + pets[i].getType()+" | Weight: " + ((Dog) pets[i]).getWeight() ) ;
                }
            }
            System.out.println("-----------CAT List-----------");
            for (int i=0;i<count;i++) {
                if(pets[i] instanceof Cat){
                    System.out.println("Name: " + pets[i].getName() + " | Type: " + pets[i].getType() +" | colorCoat: " + ((Cat) pets[i]).getCoatColor() );
                }
            }
        }

    }
}
