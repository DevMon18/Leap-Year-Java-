
package app.leap;

import java.util.Scanner;

/*
 *
 */
public class LeapYear {

    /**
     *
     */
    private final int year;
    /**
     *
     */
    private static final int CUTOFF_YEAR = 1582;

    /**
     * Create a LeapYear for the given year.
     *
     * @param years
     */
    public LeapYear(final int years) {
        this.year = years;
    }

    /**
     * @return true if the stored year is a leap year, false otherwise
     */
    public boolean isLeapYear() {
        final int four = 4;
        final int hundred = 100;
        final int fHundred = 400;

        if (this.year % four != 0) {
            return false;
        }
        if (this.year % hundred != 0) {
            return true;
        }
        return (this.year % fHundred == 0);
    }

    /**
     *
     * @param args
     */
    public static void main(final String[] args) {
        System.out.print("Please Enter a year after " + CUTOFF_YEAR + ": ");
        try (Scanner scanner = new Scanner(System.in)) {
            final int inputYear = scanner.nextInt();
            if (inputYear > CUTOFF_YEAR) {
                final LeapYear ly = new LeapYear(inputYear);
                if (ly.isLeapYear()) {
                    System.out.println("That year was a leap year (TRUE)");
                } else {
                    System.out.println("That year was not a leap year (FALSE)");
                }
            } else {
                System.out.println("Please enter a year after " + CUTOFF_YEAR);
            }
        }
    }
}