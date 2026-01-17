import java.util.*;
public class DuckNumber
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no from keybord:");
		int num=sc.nextInt();
		boolean flag=false;
		int temp=num;
		int i=1;
		
		while(num!=0)
		{
			int dig=num%10;
			num=num/10;
			
			if (dig==0)
			{
				flag=true;
				break;
			}
		
		}
		num=temp;
		if(flag)
		{
			System.out.println("Number is Duck"+num);
		}
		else
		{
			System.out.println("Number is not Duck"+num);
		}	
	}
}
