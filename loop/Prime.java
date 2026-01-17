import java.util.*;
public class Prime
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a no:");
		int n=sc.nextInt();
		int i=1;
		int count=0;
		
		while(i<=n)
		{
			if(n%i==0)
			{
				count++;
			}
		}
		if(count==2)
		{
			System.out.println("It is Prime");
		}
		else
		{
			System.out.println("Not prime");
		}
	}
}
