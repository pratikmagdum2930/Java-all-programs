import java.util.*;
public class TVVolum
{
	public static void main(String z[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter start volum");
        int x=sc.nextInt();
		System.out.println("Enter end volum");
		int y=sc.nextInt();
	if(x>y)
	{
		System.out.println("Button press:"+(x-y));
	}
	else
	{
		System.out.println("button press:"+(y-x));
	}
	}
}
