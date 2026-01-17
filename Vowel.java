import java.util.*;
public class Vowel
{ 
public static void main(String x[])
   
   {  Scanner xyz  = new Scanner(System.in);
	  char ch;
	  System.out.println("Enter character from keyboard");
	  ch=xyz.nextLine().charAt(0);
	  if(ch>=65 && ch<=90)
	  {
	  ch=(char)(ch+32);
	  }
	  switch(ch)
	  {
	     case 'a','i','o','u','e','A','E','I','O','U':
		 
		 System.out.println("Vowel");
		 break;
		 default:
		  System.out.println("Consonent");
	  }
   }
}
