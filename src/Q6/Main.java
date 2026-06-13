package Q6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Pet[] pets = new Pet[100];
        Dog[] dogs = new Dog[100];
        Cat[] cats = new Cat[100];

        int petCount = 0;
        int dogCount = 0;
        int catCount = 0;

        while (petCount < pets.length) {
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
                pets[petCount++] = dog;
                dogs[dogCount++] = dog;
            }else if(type=='c'){
                System.out.print("Enter colorCoat: ");
                String colorCoat = scanner.nextLine();
                Cat cat = new Cat(name,colorCoat);
                cats[catCount++] = cat;
                pets[petCount++] = cat;
            }else{
                System.out.println("Invalid input!!!!");
            }
        }
        int choice;

        do {
            System.out.println("\n------ MENU ------");
            System.out.println("1. Add Cat");
            System.out.println("2. Add Dog");
            System.out.println("3. Remove Cat");
            System.out.println("4. Remove Dog");
            System.out.println("0. Quit");
            System.out.print("Enter choice: ");

            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter cat name: ");
                    String cname = scanner.nextLine();

                    System.out.print("Enter coat color: ");
                    String ccolor = scanner.nextLine();

                    Cat newCat = new Cat(cname, ccolor);

                    cats[catCount++] = newCat;
                    pets[petCount++] = newCat;
                    break;

                case 2:
                    System.out.print("Enter dog name: ");
                    String dname = scanner.nextLine();

                    System.out.print("Enter weight: ");
                    double weight = Double.parseDouble(scanner.nextLine());

                    Dog newDog = new Dog(dname, weight);

                    dogs[dogCount++] = newDog;
                    pets[petCount++] = newDog;
                    break;

                case 3:
                    System.out.print("Enter cat name to remove: ");
                    String rc = scanner.nextLine();

                    for (int i = 0; i < catCount; i++) {
                        if (cats[i].getName().equalsIgnoreCase(rc)) {
                            for (int j = i; j < catCount - 1; j++) {
                                cats[j] = cats[j + 1];
                            }
                            cats[--catCount] = null;
                            break;
                        }
                    }
                    for (int i = 0; i < petCount; i++) {
                        if (pets[i] instanceof Cat && pets[i].getName().equalsIgnoreCase(rc)) {

                            for (int j = i; j < petCount - 1; j++) {
                                pets[j] = pets[j + 1];
                            }
                            pets[--petCount] = null;
                            break;
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter dog name to remove: ");
                    String rd = scanner.nextLine();

                    for (int i = 0; i < dogCount; i++) {
                        if (dogs[i].getName().equalsIgnoreCase(rd)) {

                            for (int j = i; j < dogCount - 1; j++) {
                                dogs[j] = dogs[j + 1];
                            }
                            dogs[--dogCount] = null;
                            break;
                        }
                    }
                    for (int i = 0; i < petCount; i++) {
                        if (pets[i] instanceof Dog && pets[i].getName().equalsIgnoreCase(rd)) {
                            for (int j = i; j < petCount - 1; j++) {
                                pets[j] = pets[j + 1];
                            }
                            pets[--petCount] = null;
                            break;
                        }
                    }
                    break;
                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);



    }
}
