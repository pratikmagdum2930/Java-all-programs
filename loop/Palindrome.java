import java.util.*;
public class Palindrome
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter any no:");
		int no=sc.nextInt();
		int rev=0;
		int rem;
		int temp=no;
		while(no!=0)
		{
			rem=no%10;
			rev=rev*10+rem;
			no=no/10;
		}
		System.out.println(rev);
		
		String str=(temp==rev)?"Palindrome number":"not Palindrome number";
		System.out.println(str);
		
	}
}
