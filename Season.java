import java.util.*;
public class Season
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any month of 1 to 12 : ");
		int a=sc.nextInt();
		{
			if(a==12 || a==1 || a==2)
			{
				System.out.println("Season is Winter");
			}
			else if(a==3 || a==4 || a==5)
			{
				System.out.println("Season is Summer");
			}
			else if(a==6 || a==7 || a==8)
			{
				System.out.println("Season is Spring");
			}
			else if(a==9 || a==10 || a==11)
			{
				System.out.println("Season is Autumn");
			}
			else
			{}
		}
	}
}
