import java.util.*;
public class NenoNumber
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int a=sc.nextInt();
		
		int b=a*a;
		System.out.println("Squre of a number is"+b);
		
		int dig1=(b/100)%10;
		int dig2=(b/10)%10;
		int dig3=(b%10);
		int sum=dig1+dig2+dig3;
		
		{
			if (sum==a)
			{
				System.out.println("Number is neon");
			}
			else
			{
				System.out.println("Number is Not neon");
			}
		}
	}
}
