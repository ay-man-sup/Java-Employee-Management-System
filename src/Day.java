import java.lang.String;
public class Day implements Cloneable,Comparable<Day>{

    private int year;
    private int month;
    private int day;
    private static final String MonthNames="JanFebMarAprMayJunJulAugSepOctNovDec";

    //Constructor
    public Day(int y, int m, int d) {
        this.year=y;
        this.month=m;
        this.day=d;
    }
    public Day(String sday) {
        set(sday);
    }

    // check if a given year is a leap year
    static public boolean isLeapYear(int y)
    {
        if (y%400==0)
            return true;
        else if (y%100==0)
            return false;
        else if (y%4==0)
            return true;
        else
            return false;
    }

    // check if y,m,d valid
    static public boolean valid(int y, int m, int d)
    {
        if (m<1 || m>12 || d<1) return false;
        switch(m){
            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                return d<=31;
            case 4: case 6: case 9: case 11:
                return d<=30;
            case 2:
                if (isLeapYear(y))
                    return d<=29;
                else
                    return d<=28;
        }
        return false;
    }
    public Day clone() throws CloneNotSupportedException{

        Day copy=null;
        copy = (Day) super.clone();
        return copy;
    }

    // Return a string for the day like dd MMM yyyy
    public String toString() {

        final String[] MonthNames = {
                "Jan", "Feb", "Mar", "Apr",
                "May", "Jun", "Jul", "Aug",
                "Sep", "Oct", "Nov", "Dec"};

        return day+"-"+ Day.MonthNames.substring((month-1)*3,(month)*3 ) + "-"+ year;
    }

    public void set(String sDay) { //Set year,month,day based on a string like 01-Mar-2025
         String[] sDayParts = sDay.split("-");
        this.day = Integer.parseInt(sDayParts[0]); //Apply Integer.parseInt for sDayParts[0];
        this.year = Integer.parseInt(sDayParts[2]);
        this.month = MonthNames.indexOf(sDayParts[1])/3+1;
    }
    public int compareYear(Day day) {
        if(this.year<day.year)
            return -1;
        else if(this.year>day.year)
            return 1;
        else
            return 0;
    }
    public int compareMonth(Day day) {
        if(this.month<day.month)
            return -1;
        else if(this.month>day.month)
            return 1;
        else
            return 0;
    }
    public int compareDay(Day day) {
        if(this.day<day.day)
            return -1;
        else if(this.day>day.day)
            return 1;
        else
            return 0;
    }
    public int compareTo(Day other) {
        if (this.year != other.year) {
            return this.year-other.year;
        }
        if (this.month!=other.month) {
            return this.month-other.month;
        }
        return this.day-other.day;
    }
}