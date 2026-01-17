import java.util.*;
public class Divisible
{
	public static void main(String m[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any number: ");
		int a = sc.nextInt();
		
		{
			if(a % 5 ==0 && a % 11 ==0)
			{
				System.out.println("No is divisibal by 5 and 11");
			}
			else
			{
				System.out.println("No is not divisibal by 5 and 11");
			}
		}
	}
}
