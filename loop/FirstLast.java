import java.util.*;
public class FirstLast
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any no:");
		int n=sc.nextInt();
		int last=n%10;
		int first=n;
		
		while(first>=10)
		{
			first=first/10;
		}
		System.out.println("First no is:"+first);
		System.out.println("Last no is:"+last);
	}
}
