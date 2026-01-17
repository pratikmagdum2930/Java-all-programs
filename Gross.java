import java.util.*;
public class Gross
{
	public static void main(String x[])
	{
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter basic salary :");
		int salary=sc.nextInt();
		int HRA;
		int DA;
		int GrossSalary;
		 if (salary <=10000)
		 {
		HRA=20;
		DA=80;
			
		HRA=salary*HRA/100;
		DA=salary*DA/100;
		
		GrossSalary=salary+DA+HRA;
		
		System.out.println("GrossSalary of Empoley" +GrossSalary);
		 }
		 else if (salary <=20000)
		 {
			HRA=25;
			DA=90;
			
		HRA=salary*HRA/100;
		DA=salary*DA/100;
		
		GrossSalary=salary+DA+HRA;
		
		System.out.println("GrossSalary of Empoley" +GrossSalary);
		 }
		 else if(salary >20000)
		 {
			HRA=30;
			DA=95;
			
		HRA=salary*HRA/100;
		DA=salary*DA/100;
		
		GrossSalary=salary+DA+HRA;
		
		System.out.println("GrossSalary of Empoley" +GrossSalary);
		 }
		 else
		 {
		 }
		 
		 
	}
}
