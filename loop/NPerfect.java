import java.util.*;
public class NPerfect
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n no:");
		int n=sc.nextInt();
		int cno=1;
		
		while(cno<=n)
		{
			
			int sum=0;
			int div=1;
			
			while(div<cno)
			{
				if (cno%div==0)
				{
					sum+=div;
				}
				div++;
			}
			if(sum==cno&&cno>0)
			{
				System.out.println(cno);
			}
			cno++;
		}
	}
}
