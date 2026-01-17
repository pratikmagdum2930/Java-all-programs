import java.util.*;
public class MobailePlan
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter minit in month");
		double min=sc.nextInt();
		double rs=199;
		double extra;
		double sum;
		double totalplan;
		{
			if(min<=100)
			{
				System.out.println("Balance is"+rs);
			}
			else if(min>100 && min<300)
			{
				extra=min-100;
				sum=extra*1;
				totalplan=sum+rs;
				
				System.out.println("Balance is "+totalplan);
			}
			else if(min>300 && min<500)
			{
				extra=min-100;
				sum=extra*1.5;
				totalplan=sum+rs;
				
				System.out.println("Balance is "+totalplan);
			}
			else if(min>500)
			{
				extra=min-100;
				sum=extra*2;
				totalplan=sum+rs;
				
				System.out.println("Balance is "+totalplan);
		}}
	}
}
