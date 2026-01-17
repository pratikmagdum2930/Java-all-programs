import java.util.*;
public class TotalNotes
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any number");
		int num = sc.nextInt();
		
		int a500=num/500;   
		      num=num%500;
		
		int a100=num/100;
		     num=num%100;
		int a50=num/50;
			num=num%50;
		int a20=num/20;
			num=num%20;
		int a10=num/10;
			num=num%10;
		int a5=num/5;
			num=num%5;
		int a2=num/2;
			num=num%2;
		int a1=num/1;
			num=num%1;
			
			
			System.out.println("500="+a500);
			System.out.println("100="+a100);
			System.out.println("50="+a50);
			System.out.println("20="+a20);
			System.out.println("10="+a10);
			System.out.println("5="+a5);
			System.out.println("2="+a2);
			System.out.println("1="+a1);
	}
}
		
		
		