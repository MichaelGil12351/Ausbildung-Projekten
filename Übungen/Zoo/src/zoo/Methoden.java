package zoo;

import java.util.Scanner;

public class Methoden {

    private static Scanner sc;

    public static void startScanner() {
        sc = new Scanner(System.in);
    }

    public static void methodeAnimal() {
        System.out.println("How many Animals?");
        int count_Animal = sc.nextInt();
        Animal[] array_animal = new Animal[count_Animal];

        for (int i = 0; i < array_animal.length; i++) {
            System.out.println("Introduce the characteristics");
            sc.nextLine();
            System.out.print((i + 1) + " Color: ");
            String color = sc.next();
            System.out.print(i + 1 + " Mortal? yes or not?: ");
            String mortal = sc.next();
            System.out.print(i + 1 + " Name: ");
            String name = sc.next();
            /*try {
                System.out.println(i + 1 + " Code of the animal: ");
                int number = sc.nextInt();
            } catch (InputMismatchException x) {
                System.out.println("Falscher Wert");
            }
             */
            System.out.print(i + 1 + " Code of the animal: ");
            int number = sc.nextInt();
            System.out.print(i + 1 + " month of birth: ");
            String DateofBirth = sc.next();

            array_animal[i] = new Animal(color, mortal, name, number, DateofBirth);

        }
//        sc.nextLine();
//        for (int i = 0; i < array_animal.length; i++) {
//            System.out.println(array_animal[i]);
//        }
//        System.out.println("----------------------------------------------------------------");
//        for (Animal for_animal : array_animal) {
//            for_animal.showDetails();
//
//        }

    }

    public static void methodeEmployee() {
        System.out.println("How many Employee?");
        int countEmployee = sc.nextInt();
        Employee[] arrayEmployee = new Employee[countEmployee];

        Employee[] employee1 = new Employee[countEmployee];
        for (int i = 0; i < employee1.length; i++) {
            System.out.println("Introduce the characteristics");
            System.out.print((i + 1) + " The name is: ");
            String name = sc.next();
            System.out.print((i + 1) + " The code of Employee is: ");
            int number = sc.nextInt();
            System.out.print((i + 1) + " The years of experiencs are: ");
            int ExpYears = sc.nextInt();
            System.out.print("The month of birth is: ");
            String DateofBirth = sc.next();
            System.out.print("family members in the Family: ");
            int FamilyMembers = sc.nextInt();
            arrayEmployee[i] = new Employee(name, number, DateofBirth, ExpYears, FamilyMembers);
            System.out.println("---------------------------------------------");
        }

//        for (Employee forEmployee : arrayEmployee) {
//            forEmployee.showDetails();
//            System.out.println("----------------------------------------------------------------");
//        }
    }

    public static void methodeVisitant() {

        System.out.println("How many Visitants?");
        int countVisitant = sc.nextInt();
        Visitant[] arrayVisitant = new Visitant[countVisitant];

        Visitant[] visitant1 = new Visitant[countVisitant];
        for (int i = 0; i < visitant1.length; i++) {
            System.out.println((i + 1) + " Introduce the characteristics");
            System.out.print((i + 1) + " Introduce the name: ");
            String name = sc.next();
            System.out.print((i + 1) + " Code of visitant: ");
            int number = sc.nextInt();
            System.out.print((i + 1) + " month of birth: ");
            String DateofBirth = sc.next();
            System.out.print((i + 1) + " Socio (Yes/No): ");
            String socio = sc.next();

            arrayVisitant[i] = new Visitant(name, number, DateofBirth, socio);
            System.out.println("---------------------------------------------");
        }

//        for (Visitant forVisitant : arrayVisitant) {
//            forVisitant.showDetails();
//            System.out.println("----------------------------------------------------------------");
//        }
    }
}
