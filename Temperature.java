import java.util.*;
public class Temperature
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Temperature in celsius");
		int celsius=sc.nextInt();
		{
			if(celsius < 0 )
			{
				System.out.println("Freezing");
			}
			else if(celsius >= 0 && celsius <= 20)
			{
				System.out.println("Cold");
			}
			else if( celsius >=21 && celsius <=35)
			{
				System.out.println("Warm");
			}
			else 
			{
			System.out.println("hot");
			}
		}
	}
}
