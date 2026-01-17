import java.util.*;
public class FLDSApp
{
	public static void main(String x[])
	{
		Scanner sc =new Scanner (System.in);
		System.out.println("Enter 4 digit no:");
		int n=sc.nextInt();
		int first,last,mid,sum=0;
		last=n%10;
		first=n/1000;
		mid=(n%1000)/10;
		System.out.println("mid is ="+mid);
		
		sum=last*1000+mid*10+first;
		
		
		System.out.println(sum);
		
	}
}
