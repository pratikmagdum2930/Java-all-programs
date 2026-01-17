import java.util.*;
public class SumNaturalApp
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a no:");
		int n=sc.nextInt();
		int i=1;
		int sum=0;
		while (i<=n)
		{
			
			
			sum=sum+i;
			i++;
		}
			System.out.println("Sum is:"+sum);
		
				
	}
}
