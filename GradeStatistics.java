import java.util.Scanner;

public class GradeStatistics {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double grade;
        double total = 0;
        double average;
        double maximum = 0;
        double minimum = 100;

        for (int counter = 1; counter <= 10; counter++) {

            System.out.print("Enter grade " + counter + ": ");
            grade = input.nextDouble();

            while (grade < 0 || grade > 100) {
                System.out.print("Invalid grade. Enter a grade between 0 and 100: ");
                grade = input.nextDouble();
            }

            total = total + grade;

            if (grade > maximum) {
                maximum = grade;
            }

            if (grade < minimum) {
                minimum = grade;
            }
        }

        average = total / 10;

        System.out.println();
        System.out.printf("Average Grade: %.2f%n", average);
        System.out.printf("Maximum Grade: %.2f%n", maximum);
        System.out.printf("Minimum Grade: %.2f%n", minimum);

        input.close();
    }
}