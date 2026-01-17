import java.util.*;
public class Neon
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		int no,sum=0,sqr;
		System.out.println("Enter any no:");
		no=sc.nextInt();
		sqr=no*no;
		while(sqr!=0)
		{
			int digit=sqr%10;
			sum+=digit;
			sqr=sqr/10;
		}
		if (sum==no)
		{
			System.out.println("neon nummber");
		}
		else
		{
			System.out.println("Not neon nummber");
		}
	}
}
