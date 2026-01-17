import java.util.*;
public class Perfect1ToN
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any number:");
		int no=sc.nextInt();
		int sum=0;
		int i=1;
		int fact=0;
		while(i<no)
		{
			if(no%i==0)
			{
				fact=i;
				sum=sum+fact;
			}
			i++;
		}
		System.out.println(sum);
		String str=(no==sum)?"perfect number":"Not perfect";
		System.out.println(str);

	}
}
