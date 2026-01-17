import java.util.*;
public class PerfectSqu
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any number");
		int no=sc.nextInt();
		
		double sqrt=Math.sqrt(no);
		
		if(sqrt==Math.floor(sqrt))
		{
			System.out.println("Perfect squre");
		}
		else
		{
			System.out.println("not perfect squre");
		}
	}
}

		