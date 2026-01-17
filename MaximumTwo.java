import java.util.*;
public class MaximumTwo
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any two number");
		int a = sc.nextInt();
		int b = sc.nextInt();
		{
			if(a>b)
			{
				System.out.println("a is maximum");
			}
			else
			{
				System.out.println("b is maximum");
			}
		}
	}
}
