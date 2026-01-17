import java.util.*;
public class Triangle
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter angle of triangle");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int total=a+b+c;
		{
			if(total==180)
			{
				System.out.println("Triangle is valid");
			}
			else
			{
				System.out.println("Triangle is Not valid");
			}
		}
	}
}
