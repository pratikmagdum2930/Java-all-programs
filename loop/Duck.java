import java.util.*;
public class Duck
{   public static void main(String x[])
   { Scanner xyz  = new Scanner(System.in);
      int no,rem;
	  System.out.println("Enter the number");
	  no=xyz.nextInt();
	  boolean flag=false;
	  while(no!=0)
	  {    rem  = no % 10; 
		  no  = no /10;
		  if(rem==0)
		  { flag=true;
	         break;
		  }
	  }
	              if(flag)
		  { System.out.println("Number is duck");
		  } 
		  else{
		   System.out.println("Number is not duck");
		  }
   }
}
