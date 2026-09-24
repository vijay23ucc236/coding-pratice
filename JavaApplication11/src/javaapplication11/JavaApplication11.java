
package javaapplication11;

import java.util.Scanner;

class Box<T> {
    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

public class GenericStorageBox {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Box<Integer> intBox = new Box<>();
        Box<String> stringBox = new Box<>();

        int choice;

        do {
            System.out.println("\n--- Generic Storage Box ---");
            System.out.println("1. Store Integer");
            System.out.println("2. Store String");
            System.out.println("3. Display Value");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Integer: ");
                    int num = sc.nextInt();
                    intBox.setValue(num);
                    System.out.println("Integer stored successfully.");
                    break;

                case 2:
                    System.out.print("Enter String: ");
                    String str = sc.nextLine();
                    stringBox.setValue(str);
                    System.out.println("String stored successfully.");
                    break;

                case 3:
                    System.out.println("Integer Value: " + intBox.getValue());
                    System.out.println("String Value: " + stringBox.getValue());
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}
