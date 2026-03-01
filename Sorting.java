import java.util.Scanner;

/**
 * Program reads three non negative integers and displays them
 * in increasing order using nested if statements.
 *
 * Steps:
 * 1) Ask user for 3 integers
 * 2) Determine which number is smallest.
 * 3) Use nested ifs to determine medium and largest.
 * 4) Output numbers in sorted order.
 *
 * @author Chaz Hoang
 * @version v1.0
 * @since 3/1/2026
 */
public class Sorting
{
    public static void main(String[] args)
    {
        // int vars for each number and ints for low, med, high
        int n1, n2, n3;
        int low, med, high;

        // Create a Scanner object
        Scanner kb = new Scanner(System.in);

        // Input message and collect 3 numbers
        System.out.print("Enter first number: ");
        n1 = kb.nextInt();

        System.out.print("Enter second number: ");
        n2 = kb.nextInt();

        System.out.print("Enter third number: ");
        n3 = kb.nextInt();

        // Look for when n1 is smallest
        if ((n1 <= n2) && (n1 <= n3)) {
            low = n1;

            // Now decide between n2 and n3
            if (n2 <= n3) {
                med = n2;
                high = n3;
            } else {
                med = n3;
                high = n2;
            }
        }

        // n2 is smallest
        else if (n2 <= n1 && n2 <= n3) {
            low = n2;

            // Now decide between n1 and n3
            if (n1 <= n3) {
                med = n1;
                high = n3;
            } else {
                med = n3;
                high = n1;
            }
        }

        // n3 is smallest (default)
        else {
            low = n3;

            // Now decide between n1 and n2
            if (n1 <= n2) {
                med = n1;
                high = n2;
            } else {
                med = n2;
                high = n1;
            }
        }

        // Final output
        System.out.println("The inputs sorted smallest to largest are: "
                           + low + " " + med + " " + high);
    } // end main
} // end class
