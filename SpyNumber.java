import java.util.*;
public class SpyNumber
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any Number");
		int num = sc.nextInt();
		
		int dig1=(num/1000)%10;
		int dig2=(num/100)%10;
		int dig3=(num/10)%10;
		int dig4=(num%10);
		
		int sum=dig1+dig2+dig3+dig4;
		int mul=dig1*dig2*dig3*dig4;
		
		System.out.println("Sum  of digit "+sum);
		System.out.println("Multiplication of digit "+mul);
		{
			if(sum==mul)
			{
				System.out.println("This is spy Number");
			}
			else
			{
				System.out.println("This is Not spy Number");
			}
		}
	}
}
