import java.util.*;
public class Electricity
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter ele unit charge");
		double unit = sc.nextDouble();
		double total;
		
		if(unit <=50)
		{
			total=unit*0.50;
		}
		else if (unit>50 && unit<100)
		{
			total=unit*0.75;
		}
		else if (unit>100 && unit<150)
		{
			total=unit*1.20;
		}
		else
		{
			total=unit*1.50;
		}
		double chr = total*20/100;
		double totalbill = chr+total;
		
		System.out.println("TotalBill is :"+totalbill);
	}
}

		