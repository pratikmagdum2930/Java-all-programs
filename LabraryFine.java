import java.util.*;
public class LabraryFine
{
	public static void main (String x[])
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("late days");
		int day=sc.nextInt();
		int total;
		int fine;
		
		{
			if(day<=5)
			{
				total=day*2;
				System.out.println("Total fine is :"+total+" +Membership Avalable");
			}
			else if(day>5 && day<=10)
			{
				total=day*3;
				System.out.println("Total fine is :"+total+" +Membership Avalable");
			}
			else if(day>10 && day<=30)
			{
				total=day*5;
				System.out.println("Total fine is :"+total+" +Membership Avalable");
			}
			else 
			{
				System.out.println("Membership cancle + 500Rs");
			}
		}
	}
}
