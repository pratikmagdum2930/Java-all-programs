import java.util.*;
public class OddLoop
{
	public static void main(String x[])
	{
		int i,no;
		i=1;
		no=100;
		
		while(i<=100)
		{
			if(i % 2 !=0)
				System.out.print("\t"+i);
				i++;
		}
	}
}
