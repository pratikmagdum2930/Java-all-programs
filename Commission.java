import java.util.*;
public class Commission
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter sales amount");
		int salesamount=sc.nextInt();
		int commission;
		{
			if (salesamount < 5000)
			{
				commission=salesamount*2/100;
				System.out.println("commission of salesamount is :"+commission);
			}
			else if (salesamount > 5000 && salesamount < 10000)
			{
				commission=salesamount*5/100;
				System.out.println("commission of salesamount is :"+commission);
			}
			else if (salesamount > 10000)
			{
				commission=salesamount*10/100;
				System.out.println("commission of salesamount is :"+commission);
			}
		}
	}
}
