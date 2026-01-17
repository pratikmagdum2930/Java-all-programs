import java.util.*;
public class TWFW
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter vechical");
		int v = sc.nextInt();
		System.out.println("Enter wheels");
		int w = sc.nextInt();
		int tw,fw;
		
		{
		fw=(w-2*v)/2;
		tw=v-fw;
			System.out.println("total four wheeler:"+fw);
			System.out.println("total two wheeler:"+tw);
			
		}
		
	}
}
