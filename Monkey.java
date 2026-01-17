import java.util.*;
public class Monkey
{
	public static void main(String x[])
  {
	  Scanner xyz  = new Scanner(System.in);
	  System.out.println("Enter monkeys on tree:");
	  int n=xyz.nextInt();
	  System.out.println("Enter total bananas");
	  int m=xyz.nextInt();
	  System.out.println("Enter total penuts:");
	  int p=xyz.nextInt();
	  System.out.println(" bananas per monkey");
	  int k=xyz.nextInt();
	  System.out.println("penuts per monkeys");
	  int j=xyz.nextInt();
	  
	  int monkeyFed  = 0;
	  
	  while((m >= k || p >= j) && monkeyFed < n)
	  {
		  if (m >= k)
		  {
			  m -=k;
		  }
		  else if(p >= j)
		  {
			  p -= j;
		  }
		  else
		  {
			  break;
		  }
		  monkeyFed++;
	  }
	  int monkeysLeft = n - monkeyFed;
	  System.out.println("Number of Monkey left on tree: "+monkeysLeft);
  }
}
