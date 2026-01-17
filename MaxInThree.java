import java.util.*;
public class MaxInThree
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Three No:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		
		{
			if(a>b && b>c)
			{
				System.out.println("First is grater");
			}
			else if(b>c && c>a)
			{
				System.out.println("Secand is grater");
			}
			else
			{
				System.out.println("Third is grater");
			}
		}
	}
}
