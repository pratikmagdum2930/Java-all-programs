import java.util.*;
public class SumNatural
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int no=sc.nextInt();
		int i=1;
		int sum=0;
		
		while(i<=no)
		{
			sum=sum+i;
			System.out.println(i);
			i++;
		}
		System.out.println("Sum of the natural number:"+sum);
	}
}
