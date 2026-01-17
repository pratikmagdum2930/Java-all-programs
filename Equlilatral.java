import java.util.*;
public class Equlilatral
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter sides of triangle");
		int a =sc.nextInt();
		int b =sc.nextInt();
		int c =sc.nextInt();
		
		{
			if(a==b && b==c)
			{
				System.out.println("Triangle is Equlilatral");
			}
			else if(a==b || b==c || a==c)
			{
				System.out.println("Triangle is isoscale");
			}
			else
			{
				System.out.println("Triangle is calene");
			}
		}
	}
}
