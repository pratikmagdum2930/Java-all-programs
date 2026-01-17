import java.util.*;
public class SumDigit
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int no=sc.nextInt();
		int sum=0;
		
		while(no!=0)
		{
			
			sum=sum+no%10;
			no=no/10;
		}
		System.out.println(sum);
	}
}
