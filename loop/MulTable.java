import java.util.*;
public class MulTable
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no:");
		int no=sc.nextInt();
		int i=1;
		int tab=0;
		while(i<=10)
		{
			tab=no*i;
			System.out.println(tab);
			i++;
		}
	
	}
}
