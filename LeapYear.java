import java.util.*;
public class LeapYear
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Year: ");
		int a = sc.nextInt();
		{
			if(a%4==0 && a%100!=0 || (a%400==0))
			{
				System.out.println("LeapYear");
			}
			else
			{
				System.out.println("Not LeapYear");
			}
		}
	}
}
