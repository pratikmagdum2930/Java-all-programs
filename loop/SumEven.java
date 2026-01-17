import java.util.*;
public class SumEven
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int no=sc.nextInt();
		int i=1;
		int sum=0;
		
		while(i<=no)
		{
			if(i%2==0)
			{
			sum=sum+i;
			System.out.println(i);
			
			}
			
			i++;
		
		}
		System.out.println("Sum of even no:"+sum);
	}
}

		