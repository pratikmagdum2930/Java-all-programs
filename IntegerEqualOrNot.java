import java.util.*;
public class IntegerEqualOrNot
{
	public static void main(String x[])
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter First value: ");
		int a=sc.nextInt();
		System.out.println("Enter Secand value: ");
		int b=sc.nextInt();
		
		{
			if(a==b)
			{
				System.out.println("Integer are equal");
			}
			else
			{
				System.out.println("Integer are Not equal");
			}
		}
	}
}
