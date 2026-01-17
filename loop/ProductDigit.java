import java.util.*;
public class ProductDigit
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the digits:");
		int no=sc.nextInt();
		int mul=1;
		
		while(no!=0)
		{
			mul=mul*(no%10);
			no=no/10;
		}
		System.out.println(mul);
	}
}
