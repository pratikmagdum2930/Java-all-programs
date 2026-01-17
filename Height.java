import java.util.*;
public class Height
{
	public static void main(String x[])
	{
		Scanner sc=new  Scanner(System.in);
		System.out.println("Enter height ");
		double height=sc.nextDouble();
		
		{
			if (height<150.0)
			{
				  System.out.println(" The person is Dwarf.");
			}
			else if( height >= 150.0 && height < 165.0)
			{
				System.out.println("The person is  average heighted.");
			}
			else if (height >= 165.0 && height <= 195.0)
			{
				System.out.println("The person is taller.");
			}
			else
			{
			}
			
		}
	}
}









				