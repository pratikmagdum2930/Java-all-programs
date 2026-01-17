import java.util.*;
public class Vowle
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any value");
		char ch=sc.next().charAt(0);
		{
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')
			{
				System.out.println("This is vowle ");
			}
			else
			{
				System.out.println("this is constant");
			}
		}
	}
}
