import java.util.Scanner;

/**
 * asks the user for a number between 1 and 3
 * and converts it to a Roman numeral
 *
 * @author Chaz Hoang
 * @version v1.0
 * @since 3/1/2026
 */
public class ProbChall_1 {
    public static void main(String[] args) {

        // create an int to be used for the switch
        int number;

        // Create a Scanner object tied to the keyboard
        Scanner keyboard = new Scanner(System.in);

        // Message to the user
        System.out.print("Enter a number between 1 and 3: ");

        // Assign value to number
        number = keyboard.nextInt();

        // Switch statement for Roman numeral conversion
        switch (number) {

            case 1:
                System.out.println("1 converted to a Roman numeral is I");
                break;

            case 2:
                System.out.println("2 converted to a Roman numeral is II");
                break;

            case 3:
                System.out.println("3 converted to a Roman numeral is III");
                break;

            default:
                System.out.println(number + " was not a valid number. Must be between 1 and 3.");
                break;
        }
    }
}
