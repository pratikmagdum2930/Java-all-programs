import java.util.*;
public class FoodSwitch
{
	public static void main(String x[])
	{
		Scanner xyz  = new Scanner(System.in);
	    int choice;
		System.out.println("1: Burger");
		System.out.println("2: Pizza");
		System.out.println("3: Pasta");
		System.out.println("4: Sandwich");
		System.out.println("Enter your choice");
		choice=xyz.nextInt();
		{
			switch(choice)
			{
				
			case 1:
			System.out.println("Burger = 90Rs");
			break;
			case 2:
			System.out.println("Pizza = 140Rs");
			break;
			case 3:
			System.out.println("Pasta = 70Rs");
			break;
			case 4:
			System.out.println("Sandwich = 100Rs");
			break;
			default:
			System.out.println("Invalid input");
			}
			
		}
	}
}