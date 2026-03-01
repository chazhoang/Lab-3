import java.util.Scanner;

/**
 * ProbChall_4 asks the user to input 3 exam scores,
 * calculates the average to one decimal place,
 * and then determines the correct letter grade.
 *
 * Steps:
 * 1) Ask user for 3 exam scores.
 * 2) Compute the average as a double.
 * 3) Use multi-branch if/else-if to assign a letter grade.
 * 4) Output the average and grade.
 *
 * @author Chaz Hoang
 * @version v1.0
 * @since 3/1/2026
 */
public class ProbChall4
{
    public static void main(String[] args)
    {
        // int vars for 3 exams
        int exam1, exam2, exam3;

        // double var for avg
        double avg;

        // char var for grade
        char grade;

        // Scanner for user input
        Scanner kb = new Scanner(System.in);

        // get user input for each exam
        System.out.print("Enter Exam 1 score: ");
        exam1 = kb.nextInt();

        System.out.print("Enter Exam 2 score: ");
        exam2 = kb.nextInt();

        System.out.print("Enter Exam 3 score: ");
        exam3 = kb.nextInt();

        // compute average (ensure double division)
        avg = (exam1 + exam2 + exam3) / 3.0;

        // multi-branch if-else-if to assign letter grade
        if (avg >= 90)
            grade = 'A';
        else if (avg >= 80)
            grade = 'B';
        else if (avg >= 70)
            grade = 'C';
        else if (avg >= 60)
            grade = 'D';
        else
            grade = 'F';

        // console output using printf
        System.out.printf("With an avg score of %.1f%n", avg);
        System.out.printf("Your grade is: %c%n", grade);
    } // end main
} // end class
