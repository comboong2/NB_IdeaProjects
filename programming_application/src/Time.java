import java.util.Calendar;

public class Time {
    private int year;
    private int month;
    private int day;
    private int week;
    private int hour;
    private int minute;
    private int second;

    public int getYear() {
        return year=Calendar.YEAR;
    }

    public int getMonth() {
        return month=Calendar.MONTH;
    }

    public int getDay() {
        return day=Calendar.DATE;
    }

    public int getWeek() {
        return week=Calendar.DAY_OF_WEEK;
    }

    public int getHour() {
        return hour=Calendar.HOUR_OF_DAY;
    }

    public int getMinute() {
        return minute=Calendar.MINUTE;
    }

    public int getSecond() {
        return second=Calendar.SECOND;
    }

    public Time() {
        System.out.println(getYear()+"년 "+getMonth()+"월 "+ getDay()+"일 "+getWeek()+"요일 ");
        System.out.println(getHour()+"시 "+getMinute()+"분 "+getSecond()+"초");
    }

    public static void main(String[] args) {
        Time t = new Time();
    }
}
