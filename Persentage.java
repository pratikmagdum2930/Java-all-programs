import java.util.*;
public class Persentage
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter marks of 5 subject");
		int Physics= sc.nextInt();
		int Chemistry=sc.nextInt();
		int Biology=sc.nextInt();
		int Mathematics=sc.nextInt();
		int Computer=sc.nextInt();
		int total=Physics+Chemistry+Biology+Mathematics+Computer;
		System.out.println("Total is "+total);
		int percentage=(total*100)/500;
		
		System.out.println("The persentage is " +percentage);
		{
			if(percentage >= 90)
			{
				System.out.println("Gread A");
			}
			else
				if(percentage >= 80)
			{
				System.out.println("Gread B");
			}
			else
				if(percentage >= 70)
			{
				System.out.println("Gread C");
			}
			else
				if(percentage >= 60)
			{
				System.out.println("Gread D");
				
			}
			else
				if(percentage >= 40)
			{
				System.out.println("Gread E");
			}
			else
				if(percentage < 40)
			{
				System.out.println("Gread F");
			}
			else{}
		}
	}
}
