import java.util.*;
public class SwitchGread
{
	public static void main(String a[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any Gread (a,b,c,d,f)");
		int choice=sc.nextLine().charAt(0);
		{
			switch(choice)
			{
				
			case 'a':
			System.out.println("Excellent");
			break;
			case 'b':
			System.out.println("Good");
			break;
			case 'c':
			System.out.println("Average");
			break;
			case 'd':
			System.out.println("Poor");
			break;
			case 'f':
			System.out.println("Fail");
			break;
			default:
			System.out.println("Invalid input");
			}
			
		}
	}
}
