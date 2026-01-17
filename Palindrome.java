import java.util.*;
public class Palindrome
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any Number");
		int num = sc.nextInt();
		int temp=num;
		int id=num%10;
		int rev;
		
		rev=id*100;
		num=num/10;
		id=num%10;
		
		rev=rev+id*10;
		num=num/10;
		id=num%10;
		
		rev=rev+id*1;
		System.out.println("revers number is "+rev);
		
		{
			if(rev==temp)
			{
				System.out.println("This is Palindrome number");
			}
			else
			{
				System.out.println("This is Not Palindrome number");
			}
		}
	}
}

		