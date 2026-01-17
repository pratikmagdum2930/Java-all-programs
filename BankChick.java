import java.util.*;
public class BankChick
{
	public static void main(String x[])
	{
		Scanner xyz  = new Scanner(System.in);
	    int choice;
		System.out.println("1: Deposite");
		System.out.println("2: Withdrawl");
		System.out.println("3: Check Balance");
		System.out.println("4: Exit");
		System.out.println("Enter your choice");
		choice=xyz.nextInt();
		{
			switch(choice)
			{
				
			case 1:
			System.out.println("Deposite");
			break;
			case 2:
			System.out.println("Withdrawl");
			break;
			case 3:
			System.out.println("Check Balance");
			break;
			case 4:
			System.out.println("Exit");
			break;
			default:
			System.out.println("Invalid input");
			}
			
		}
	}
}