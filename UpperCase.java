import java.util.*;
public class UpperCase
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any character");
		char ch=sc.next().charAt(0);
		
		{
			if(ch>='a' && ch<='z')
			{
				System.out.println("Character is lowercase");
			}
			else
			{
				System.out.println("Character is uppercase");
			}
		}
	}
}
