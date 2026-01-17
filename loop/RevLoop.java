import java.util.*;
public class RevLoop
{
	public static void main(String x[])
	{
		Scanner sc= new Scanner(System.in);
		System.out.println(" enter any number:");
		int n=sc.nextInt();
		int i=10;
		while(i>=n)
		{
			System.out.println(i);
			i--;
		}
		
	}
}
