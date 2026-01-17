import java.util.*;
public class PrimNumber
{
	
	public static void main(String x[])
	{
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number");
		int n=sc.nextInt();
		int i=2;
		while(i<=n)
		{
			
			boolean flag=true;
			int j=2;
			while(j<=i/2)
			{
				if(i%j==0)
				{
					flag=false;
					break;
				}
				j++;
			}
			if(flag)
			{
				System.out.println(i);
			}
			i++;
		}
	}
	
}