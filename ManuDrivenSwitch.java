import java.util.*;
public class ManuDrivenSwitch
{  
 public static void main(String x[])
	{
		Scanner xyz  = new Scanner(System.in);
	    int a,b,choice;
		System.out.println("1: Check Number is positive , negative or zero.");
		System.out.println("2: Check Number is even or odd.");
		System.out.println("3: max number");

		System.out.println("Enter number");
		b=xyz.nextInt();
		System.out.println("Enter your choice");
		choice=xyz.nextInt();
		switch(choice)
		{
			case 1:{
				
				if(b<0)
				{
					System.out.println("NUmber is nigative");
				}
				else if(b==0)
				{
					System.out.println("NUmber is zero");
				}
				else
				{
					System.out.println("NUmber is positive");
				}		
			}
			break;
			case 2:
			{
				if(b%2==0)
				{
					System.out.println("Number is even");
				}
				else
				{
					System.out.println("Number is odd");
				}
			}
			break;
			case 3: 
			{
				System.out.println("Enter a number");
				a=xyz.nextInt();
				if(a>b)
				{
					System.out.println("Max number is:"+a);
				}
				else
				{
					System.out.println("Max number is:"+b);
				}
			}
			break;
			default:
				System.out.println("Invalid input");
				
		}
	}
}
