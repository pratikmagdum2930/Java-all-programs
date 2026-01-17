import java.util.*;
public class Digit
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num,count=0;
		num=sc.nextInt();
		
		if (num==0)
		{
			count = 1;
		}
		else
			if(num<0)
				num=-num;
			
			while (num != 0)
			{
				num=num/10;
				count++;
			}
			System.out.println("Number of digits : %d\n"+count);
	}
	
}
