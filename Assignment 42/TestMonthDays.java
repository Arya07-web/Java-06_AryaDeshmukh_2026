/*- Write a class "MonthDays" with final static array "days_in_month"
	  which represents the number of days in each month.
	
	- Implement getDayInMonth(int month) which returns days in specified month. 
	
	- Note: Try to modify array elements using another method. 

*/

class MonthDays {
    public static final int[] days_in_month = {
        31,
        28, 
        31, 
        30, 
        31, 
        30, 
        31, 
        31, 
        30, 
        31, 
        30, 
        31  
    };

    public static int getDayInMonth(int month) {
        if (month < 1 || month > 12) {
            System.out.println("Month must be between 1 and 12");
        }
        return days_in_month[month - 1];
    }

   
    public static void tryToModifyArray() {
        days_in_month[1] = 29; 
    }
}

public class TestMonthDays {
    public static void main(String[] args) {
        System.out.println("Days in February before modification: " + MonthDays.getDayInMonth(2));

        MonthDays.tryToModifyArray();

        System.out.println("Days in February after modification: " + MonthDays.getDayInMonth(2));
    }
}
