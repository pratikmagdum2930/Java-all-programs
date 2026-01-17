import java.util.*;
public class NStrong
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the number:");
		int n=sc.nextInt();
		int fact=1,sum=0,rem,i;
		for(i=1;i<=n;i++)
		{
			fact=fact*i;
		}
		while(n>0)
		{
			rem=n%10;
			for(i=1;i<=rem;i++)
			{
			fact=fact*i;
			}
			sum=sum*fact;
			fact=1;
			n=n/10;
		}
		System.out.println(n);
		if(sum==n)
		{
			System.out.println("NO is Strong");
		}
		else
		{
			System.out.println("Not Strong");
		}
	}
}
