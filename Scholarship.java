import java.util.*;
public class Scholarship
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Attendance : ");
		int Attendance=sc.nextInt();
		System.out.println("marks : ");
		int marks=sc.nextInt();
		{
			if	(Attendance >= 75 && marks >= 80)
			{
				System.out.println("a student is eligible for scholarship");
			}
			else
			{
				System.out.println("a student is not eligible for scholarship");
			}
		}
	}
}
	