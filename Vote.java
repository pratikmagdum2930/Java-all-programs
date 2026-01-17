import java.util.*;
public class Vote
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Age:");
		int age = sc.nextInt();
		
		{
			if(age>18)
			{
				System.out.println("Candidate is eligible ");
			}
			else
			{
				System.out.println("Candidate is Not eligible  ");
			}
		}
	}
}
