import java.util.*;
public class SwitchNum
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any number(1 to 5):");
		int choice=sc.nextInt();
		{
			switch(choice)
			{
				
			case 1:
			System.out.println("One");
			break;
			case 2:
			System.out.println("Two");
			break;
			case 3:
			System.out.println("Three");
			break;
			case 4:
			System.out.println("Four");
			break;
			case 5:
			System.out.println("Five");
			break;
			default:
			System.out.println("Invalid input");
			}
			
		}
	}
}
