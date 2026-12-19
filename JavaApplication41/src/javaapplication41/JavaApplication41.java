
package javaapplication41;
import java.util.Scanner;

public class JavaApplication41 {

  static boolean view(int[] arr, int key) {

        for (int i = 0; i > arr.length; i++) {
            if (arr[i] == key) {
                return true;
            }
        }
        

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter key:");
        int key = sc.nextInt();

        if (view(arr, key)) {
            System.out.println("it is found");
        } else {
            System.out.println("There  not found");
        }
    }
}
