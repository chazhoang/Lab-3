import java.util.Scanner;

/**
 * Program reads a date in mm/dd/yyyy format and determines
 * whether it is valid. If invalid, it explains why.
 *
 * Steps:
 * 1) Read month/day/year using Scanner with "/" delimiter.
 * 2) Validate day range (1–31).
 * 3) Use switch on month with intentional bleed-through.
 * 4) Handle 31‑day months, 30‑day months, and February.
 * 5) Apply leap‑year rules.
 * 6) Output whether the date is valid and why.
 *
 * @author Chaz Hoang
 * @version v1.0
 * @since date
 */
public class ValidDate
{
    public static void main(String[] args)
    {
        // int vars for month, day, year
        int month, day, year;

        // String vars for temp, output
        String temp, output;

        // Create a Scanner object
        Scanner keyboard = new Scanner(System.in);

        // Update delimiter to "/"
        keyboard.useDelimiter("/");

        // create a blank output
        output = "";

        // Message to user
        System.out.print("Enter a date (mm/dd/yyyy): ");

        // use Scanner object to assign month
        month = keyboard.nextInt();

        // use Scanner object to assign day
        day = keyboard.nextInt();

        // read the rest of the line, extract year substring
        temp = keyboard.nextLine().substring(1);   // removes leading "/"
        year = Integer.parseInt(temp);

        // create an isValid flag set to false
        boolean isValid = false;

        // Section 1: day < 1
        if (day < 1) {
            output = "Can never have less than 1 day in a month.";
        }

        // Section 2: day > 31
        else if (day > 31) {
            output = "Can never have more than 31 days in a month.";
        }

        // Section 3: day between 1 and 31 → use switch on month
        else {
            switch (month) {

                // 31‑day months: Jan, Mar, May, Jul, Aug, Oct, Dec
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    isValid = true;
                    break;

                // 30‑day months: Apr, Jun, Sep, Nov
                case 4:
                case 6:
                case 9:
                case 11:
                    if (day <= 30)
                        isValid = true;
                    else
                        output = "Cannot have 31 days in this month.";
                    break;

                // February
                case 2:
                    boolean isLeapYear = false;

                    // leap year rule
                    if (year % 400 == 0 || (year % 4 == 0 && !(year % 100 == 0)))
                        isLeapYear = true;

                    if (isLeapYear) {
                        if (day <= 29)
                            isValid = true;
                        else
                            output = "Cannot have 30 or more days in a leap year.";
                    }
                    else { // non‑leap year
                        if (day <= 28)
                            isValid = true;
                        else
                            output = "Cannot have 29 or more days in a non‑leap year.";
                    }
                    break;

                // Default: invalid month
                default:
                    output = "Months must be between 1 and 12.";
            } // end switch
        } // end else (day between 1 and 31)

        // Output section
        if (isValid)
            System.out.println(month + "/" + day + "/" + year + " is a valid date.");
        else
            System.out.println(month + "/" + day + "/" + year + " is not a valid date. " + output);

    } // end main
} // end class
