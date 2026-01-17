import java.util.*;
public class ManuDriven
{  
 public static void main(String x[])
	{
		Scanner xyz  = new Scanner(System.in);
	    int a,b,choice;
		System.out.println("1: Addition");
		System.out.println("2: Substraction");
		System.out.println("3: Multiplecation");
		System.out.println("4: division");
		System.out.println("Enter number");
		a=xyz.nextInt();
		System.out.println("Enter number");
		b=xyz.nextInt();
		System.out.println("Enter your choice");
		choice=xyz.nextInt();
		switch(choice)
		{  
		case 1:
			  System.out.printf("Addition is %d\n",a+b);
			break;
			case 2:
			  System.out.printf("Substraction is  %d\n",a-b);
			break;
			case 3:
			  System.out.printf("Multiplecation is  %d\n",a*b);
			break;
			case 4:
			  System.out.printf("division is  %d\n",a/b);
			break;
			default:
			 System.out.println("Wrong choice");
		}
	}
}
