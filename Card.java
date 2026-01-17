import java.util.*;
public class Card
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter user card score:");
		int a=sc.nextInt();
		int b=750;
		
		if(a<b)
		{
			System.out.println("No" +a);
		}
		else
		{
			System.out.println("Yes" +a);
		}
	}
}
