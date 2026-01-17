import java.util.*;
public class AlphabateLoop
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("print charater a to z");
		char ch=sc.nextLine().charAt(0);
		while(ch>='a' && ch<='z' || ch>='A' && ch<='Z')
		{
			System.out.println(ch);
			ch++;
		}
	}
}
