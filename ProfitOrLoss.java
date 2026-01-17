import java.util.*;
public class ProfitOrLoss
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter cost price: ");
		int a = sc.nextInt();
		System.out.println("Enter saling price: ");
		int b = sc.nextInt();
		{
			if(a<b)
			{
				System.out.println("Profit");
			}
			else
			{
				System.out.println("Loss");
			}
		}
	}
}
