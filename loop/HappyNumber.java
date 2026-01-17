import java.util.*;
public class HappyNumber
{
	public static void main(String x[])
 {
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the Number");
  int n=sc.nextInt();
  int rem,sum;
  do
  {
   sum=0;
  while(n!=0)//19!=0  82 8
  {
  rem=n%10;  //19=9=1  2  08  81 60
  n=n/10;  //1 0 8 0 6 01010
  sum=sum+rem*rem; //81+1=82 4+64=68  64+36=100 
  }
  n=sum;
  }
  while(sum>9);
  if(sum==1)
  System.out.println("happy number:"+sum);
  }
  else
  {
  System.out.println("not happy number:");
  }
}
}
