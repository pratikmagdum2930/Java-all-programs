import java.util.*;
public class Positive
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any no : ");
		int a=sc.nextInt();
		
		{
			if(a>0)
			{
				System.out.println("Number is Positive");
			}
			else if(a<0)
			{
				System.out.println("Number is nigative");
			}
			else
			{
				System.out.println("Number is zero");
			}
		}
	}
}
