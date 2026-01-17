import java.util.*;
public class Result
{
	
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the marks");
		int a=sc.nextInt();
		{
			if ( a >= 90)
			{
				System.out.println( "Excellent ");
			}
			else if( a >= 75)
			{
				System.out.println("Good");
			}
			else if ( a >= 50)
			{
				System.out.println("Average");
			}
			else
			{
				System.out.println("Poor");
			}
		}
	}
}
