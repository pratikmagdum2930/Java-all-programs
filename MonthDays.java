import java.util.*;

public class MonthDays
{

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter month number (1-12): ");
        int month = input.nextInt();

        System.out.print("Enter year: ");
        int year = input.nextInt();

        int numberOfDays;

        switch (month) {
            case 1: // January
            case 3: // March
            case 5: // May
            case 7: // July
            case 8: // August
            case 10: // October
            case 12: // December
                numberOfDays = 31;
                break;
            case 4: // April
            case 6: // June
            case 9: // September
            case 11: // November
                numberOfDays = 30;
                break;
            case 2: // February
                if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                    numberOfDays = 29; // Leap year
                } else {
                    numberOfDays = 28; // Non-leap year
                }
                break;
            default:
                System.out.println("Invalid month number entered.");
                numberOfDays = -1; // Indicate an error
                break;
        }

        if (numberOfDays != -1) {
            System.out.println("Number of days in month " + month + " of year " + year + " is: " + numberOfDays);
        }

        input.close();
    }
}