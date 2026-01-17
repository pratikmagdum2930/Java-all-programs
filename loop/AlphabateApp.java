import java.util.*;
public class AlphabateApp
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("print a to z");
		char ch=sc.nextLine().charAt(0);
		while(ch>='A' && ch<='Z' || ch>='a' && ch<='z')
		{
			System.out.println(ch);
			ch++;
		}
	}
}
