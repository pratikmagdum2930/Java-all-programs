import java.util.*;
public class Bonus
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter service:");
		int service=sc.nextInt();
		System.out.println("Enter salary of emp:");
		int salary=sc.nextInt();
		int bonus;
		{
			if(service>5)
			{
				bonus=5*salary/100;
				
				System.out.println(" employee is eligible for bonus:");
				System.out.println("bonus="+bonus);
			}
			else
			{
				System.out.println("employee is not eligible for bonus:");
			}
		}
	}
}


