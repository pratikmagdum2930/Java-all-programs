import java.util.*;
public class Factors
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any number:");
		int no=sc.nextInt();
		int i=1;
		
		while(i<=no)
		{
			if(no%i==0)
			{
				System.out.println(i);
			}
			i++;
			
		}
	}
}
