import java.util.*;
public class AlphaNumberSpecil
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any ");
		char ch=sc.next().charAt(0);
		{
			if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z'))
			{
				System.out.println("This is Alphabate");
			}
			else if(ch>='0'  && ch<='9')
			{
				System.out.println("This is Number");
			}
			else
			{
				System.out.println("This is Specil ");
			}
		}
	}
}
