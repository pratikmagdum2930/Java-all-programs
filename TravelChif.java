import java.util.*;
public class TravelChif
{
	public static void main (String x[])
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("First taxi rent");
		int a=sc.nextInt();
		System.out.println("Secand taxi rent");
		int b=sc.nextInt();
		if (a<b)
		{
			System.out.println("First");
		}
		else if(a==b)
		{
			System.out.println("Any");
		}
		else if(a>b)
		{
			System.out.println("Secand");
		}
	}
}
