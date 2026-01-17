import java.util.*;
public class Power
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter a no:");
		int no=sc.nextInt();
		System.out.println("Enter power:");
		int pow=sc.nextInt();
		int mul=1;
		
		while(pow!=0)
		{
			mul=mul*no;
			pow--;
		}
		System.out.println(mul);
	}
}

		