
package javaapplication40;


public class JavaApplication40 {

    static char getLastChar(String str) {

        if (str.length() == 0) {
            return '-';
        }

        return str.charAt(str.length() - 1);
    }

    public static void main(String[] args) {

        String str = "Vijay";

        char result = getLastChar(str);

        System.out.println(result);
    }
}