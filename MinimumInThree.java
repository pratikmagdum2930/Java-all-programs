import java.util.*;
public class MinimumInThree
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First number:");
		int a=sc.nextInt();
		System.out.println("secand First number:");
		int b=sc.nextInt();
		System.out.println("Third First number:");
		int c=sc.nextInt();
		
		{
			if(a<b && a<c)
			{
				System.out.println("First is minimum");
			}
			else if(b<a && b<c)
			{
				System.out.println("Secand is minimum");
			}
			else
			{
				System.out.println("Third is minimum");
			}
		}
	}
}
