import java.util.*;
public class Age
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter age");
		int age=sc.nextInt();
		{
			if(age<=12)
			{
				System.out.println("Child");
			}
			else if(age>12 && age<18)
			{
				System.out.println("teenager");
			}
			else if(age>18 && age<60)
			{
				System.out.println("adult");
			}
			else if(age>60)
			{
				System.out.println("senior");
			}
			else
			{
			}
		}
	}
}
