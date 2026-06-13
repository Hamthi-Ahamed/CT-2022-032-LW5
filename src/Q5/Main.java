package Q5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Pet[] pets = new Pet[100];
        Dog[] dogs = new Dog[100];

        int count = 0;
        int dogCount = 0;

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
                dogs[dogCount++] = dog;
            }else if(type=='c'){
                System.out.print("Enter colorCoat: ");
                String colorCoat = scanner.nextLine();
                Cat cat = new Cat(name,colorCoat);
                pets[count++] = cat;
            }else{
                System.out.println("Invalid input!!!!");
            }
        }
        System.out.println("-----------Dog Detail-----------");

        if (dogCount==0){
            System.out.println("No Dogs were Entered!");
        }else{
            System.out.println("-----------DOG List-----------");
            int sum=0;
            double min=dogs[0].getWeight();
            double max=dogs[0].getWeight();

            for (int i=0;i<dogCount;i++) {
                    System.out.println("Name: " + pets[i].getName() + " | Type: " + pets[i].getType()+" | Weight: " + ((Dog) pets[i]).getWeight() ) ;
                    double temp = ((Dog) pets[i]).getWeight();
                    min = Math.min(min,temp);
                    max = Math.max(max,temp);
                    sum += temp;

            }
            double avg = sum / dogCount;

            System.out.println("----------- DOG STATISTICS -----------");
            System.out.println("Average Weight: " + avg);
            System.out.println("Minimum Weight: " + min);
            System.out.println("Maximum Weight: " + max);
        }

    }
}
