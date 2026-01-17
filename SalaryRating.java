import java.util.*;
public class SalaryRating
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter  basic salary:");
		int basicsalary=sc.nextInt();
		System.out.println("Enter year of service:");
		int year=sc.nextInt();
		System.out.println("Enter rating year:");
		int rating=sc.nextInt();
		int extra;
		int newsalary;
		{
			if(rating >= 4 && year > 5 )
			{
				extra=basicsalary*20/100;
				newsalary=extra+basicsalary;
				System.out.println("The New salary="+newsalary);
			}
			else if(rating >= 3)
			{
				extra=basicsalary*10/100;
				newsalary=extra+basicsalary;
				System.out.println("The New salary="+newsalary);
			}
			else
			{
				extra=basicsalary*5/100;
				newsalary=extra+basicsalary;
				System.out.println("The New salary="+newsalary);
			}
		}
	}
}

				