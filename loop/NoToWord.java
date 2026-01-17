import java.util.*;
public class NoToWord
{
	public static void main (String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any no:");
		int n=sc.nextInt();
		int rev=0;
		int temp=n;
		int dig;
		
		while(temp>0)
		{
			dig=temp%10;
			rev=rev*10+dig;
			temp=temp/10;
		}
		System.out.println("rev="+rev);
		System.out.println(temp);
		while(rev>0)
		{
			dig=rev%10;
			switch(dig)
			{
				case 0: System.out.println("zero");break;
				case 1: System.out.println("one");break;
				case 2: System.out.println("two");break;
				case 3: System.out.println("three");break;
				case 4: System.out.println("four");break;
				case 5: System.out.println("five");break;
				case 6: System.out.println("six");break;
				case 7: System.out.println("seven");break;
				case 8: System.out.println("eight");break;
				case 9: System.out.println("nine");break;
			}
			rev=rev/10;
		}
	}
}
