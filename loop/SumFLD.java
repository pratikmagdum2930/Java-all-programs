import java.util.*;
public class SumFLD
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any no:");
		int no=sc.nextInt();//1234
		int last=no%10;//4
		int first=no;//1234
		int sum=0;//0
		
		while(first>=10)//123>=10=T 12>=10=T 1>=1=F
		{
			first=first/10;//1234/10=123 123/10=12 12/10=1
		}
		System.out.println("first no:"+first);
		System.out.println("last no:"+last);
		
		sum=first+last;
		System.out.println("sum is:"+sum);
	}
}
