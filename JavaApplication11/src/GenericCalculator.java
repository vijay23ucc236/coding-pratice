
import java.util.Scanner;

class Calculator<T extends Number> {

    public double add(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }

    public double subtract(T a, T b) {
        return a.doubleValue() - b.doubleValue();
    }
}

public class GenericCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n--- Generic Calculator ---");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("1. Integer");
                    System.out.println("2. Double");
                    System.out.print("Choose type: ");
                    int type = sc.nextInt();

                    if (type == 1) {
                        System.out.print("Enter first Integer: ");
                        Integer a = sc.nextInt();

                        System.out.print("Enter second Integer: ");
                        Integer b = sc.nextInt();

                        Calculator<Integer> intCalc = new Calculator<>();
                        System.out.println("Result = " + intCalc.add(a, b));

                    } else if (type == 2) {
                        System.out.print("Enter first Double: ");
                        Double a = sc.nextDouble();

                        System.out.print("Enter second Double: ");
                        Double b = sc.nextDouble();

                        Calculator<Double> doubleCalc = new Calculator<>();
                        System.out.println("Result = " + doubleCalc.add(a, b));
                    }
                    break;

                case 2:
                    System.out.println("1. Integer");
                    System.out.println("2. Double");
                    System.out.print("Choose type: ");
                    type = sc.nextInt();

                    if (type == 1) {
                        System.out.print("Enter first Integer: ");
                        Integer a = sc.nextInt();

                        System.out.print("Enter second Integer: ");
                        Integer b = sc.nextInt();

                        Calculator<Integer> intCalc = new Calculator<>();
                        System.out.println("Result = " + intCalc.subtract(a, b));

                    } else if (type == 2) {
                        System.out.print("Enter first Double: ");
                        Double a = sc.nextDouble();

                        System.out.print("Enter second Double: ");
                        Double b = sc.nextDouble();

                        Calculator<Double> doubleCalc = new Calculator<>();
                        System.out.println("Result = " + doubleCalc.subtract(a, b));
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}