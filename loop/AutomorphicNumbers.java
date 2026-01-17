import java.util.*;
public class AutomorphicNumbers
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter any np:");
		int n=sc.nextInt();
		int dig;
		int squ;
		
		squ=n*n;
		int last=squ%10;
		if(n==last)
		{
			System.out.println("Automorphic Numbers");
		}
	}
}
