import java.util.*;
public class SpyNumber
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any number");
		int no,sum=0,dig,mul=1;
		no=sc.nextInt();
		int temp=no;
		
		
		while(no!=0)
		{
			dig=no%10;
			sum+=dig;
			mul=mul*dig;
			no=no/10;
		}
		System.out.println(mul);
		System.out.println(sum);
		if(sum==mul)
		{
			System.out.println("Spy number");
		}
		else
		{
			System.out.println("Not Spy number");
		}
	}
}
