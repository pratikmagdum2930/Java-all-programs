import java.util.*;
public class WeekDays
{

    public static void main(String[] args)
	{
        Scanner input = new Scanner(System.in);

        System.out.println("Enter day number (1-7): ");
        int week = input.nextInt();
		int weekday,weekend;
		
		switch(week)
		{
			case 1://monday
			case 2://tuesday
			case 3://wednesday
			case 4://thersday
			case 5://friday
			System.out.println("weekday");
			break;
			case 6://sunday
			case 7://saturday
			System.out.println("weekend");
		break;
		}
	}
}
