//Design a program that takes an integer as input and says whether it is a multiple of 100 or not.

// Import libraries
import java.util.Scanner;

// Define class
public class Exercise {
    public static void main(String []args) {

        // define variable num
        int num;

        // create object of the Scanner class
        Scanner sc = new Scanner(System.in);

        // input number the user
        System.out.print("Enter an integer: ");
        num = sc.nextInt();

        // Check if the number entered is a multiple of 100
        if (num % 100 == 0) {
            System.out.println("multiple of 100");
        } else {
            System.out.println("not multiple of 100");
        }

        // close Scanner
        sc.close();
    }
}