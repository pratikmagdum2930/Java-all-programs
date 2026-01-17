import java.util.*;
public class Alphabate
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any value");
		char ch=sc.next().charAt(0);
		{
			if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')) 
			{
				System.out.println("Character is Alphabate");
			}
			else
			{
				System.out.println("Character is integer");
			}
		}
	}
}
