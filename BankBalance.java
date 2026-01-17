import java.util.Scanner;
import java.text.DecimalFormat;

public class BankBalance
 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.50");

        int withdrawalAmount = scanner.nextInt();
        double initialBalance = scanner.nextDouble();

        if (withdrawalAmount % 5 == 0 && initialBalance >= (withdrawalAmount + 0.50)) {
            double finalBalance = initialBalance - withdrawalAmount - 0.50;
            System.out.println(df.format(finalBalance));
        } else {
            System.out.println(df.format(initialBalance));
        }
    }
}