import java.util.*;
public class SumEvenNo
{
	public static void main(String x[])
	{
		int i=1;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number"); 
		int a=sc.nextInt();
		int sum=0;
	
		while(i<=a)
		{
		if (i % 2 != 0)
		{
			System.out.println(i);
			sum=sum+i;
		}
		i++;
		}
				System.out.println("Sum of even no:"+sum);

	}
}