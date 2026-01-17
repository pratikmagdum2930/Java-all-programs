import java.util.*;
public class SeasonSwitch
{
	public static void main(String x[])
	{
		Scanner xyz  = new Scanner(System.in);
	    int choice;
		System.out.println("1: Spring");
		System.out.println("2: Summer");
		System.out.println("3: Autumn");
		System.out.println("4: Winter");
		System.out.println("Enter your choice");
		choice=xyz.nextInt();
		{
			switch(choice)
			{
				
			case 1:
			System.out.println("Spring");
			break;
			case 2:
			System.out.println("Summer");
			break;
			case 3:
			System.out.println("Autumn");
			break;
			case 4:
			System.out.println("Winter");
			break;
			default:
			System.out.println("Invalid input");
			}
			
		}
	}
}