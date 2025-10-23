
package Enum;


public class princ
{
 public static void main(String[] args)
	{
		for (DaysOfWeek days : DaysOfWeek.values())
		{
			System.out.println(days);
		}

		DaysOfWeek domingo = DaysOfWeek.DOMINGO;

		System.out.println(domingo.ordinal());
		System.out.println(domingo.name());
		System.out.println(domingo.toString());
	}
}
