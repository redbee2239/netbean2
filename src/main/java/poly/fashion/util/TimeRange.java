package poly.fashion.util;

import java.util.Calendar;
import java.util.Date;

public class TimeRange {

    private final Date begin;
    private final Date end;

    public TimeRange(Date begin, Date end) {
        this.begin = begin;
        this.end = end;
    }

    public Date getBegin() {
        return begin;
    }

    public Date getEnd() {
        return end;
    }

    // Hôm nay
    public static TimeRange today() {
        Calendar cal = Calendar.getInstance();
        setStartOfDay(cal);
        Date begin = cal.getTime();

        setEndOfDay(cal);
        Date end = cal.getTime();

        return new TimeRange(begin, end);
    }

    // Tuần này
    public static TimeRange thisWeek() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek());
        setStartOfDay(cal);
        Date begin = cal.getTime();

        cal.add(Calendar.DAY_OF_WEEK, 6);
        setEndOfDay(cal);
        Date end = cal.getTime();

        return new TimeRange(begin, end);
    }

    // Tháng này
    public static TimeRange thisMonth() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        setStartOfDay(cal);
        Date begin = cal.getTime();

        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        setEndOfDay(cal);
        Date end = cal.getTime();

        return new TimeRange(begin, end);
    }

    // Quý này
    public static TimeRange thisQuarter() {
        Calendar cal = Calendar.getInstance();
        int month = cal.get(Calendar.MONTH);
        int startMonth = (month / 3) * 3;
        int endMonth = startMonth + 2;

        cal.set(Calendar.MONTH, startMonth);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        setStartOfDay(cal);
        Date begin = cal.getTime();

        cal.set(Calendar.MONTH, endMonth);
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        setEndOfDay(cal);
        Date end = cal.getTime();

        return new TimeRange(begin, end);
    }

    // Năm nay
    public static TimeRange thisYear() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.MONTH, Calendar.JANUARY);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        setStartOfDay(cal);
        Date begin = cal.getTime();

        cal.set(Calendar.MONTH, Calendar.DECEMBER);
        cal.set(Calendar.DAY_OF_MONTH, 31);
        setEndOfDay(cal);
        Date end = cal.getTime();

        return new TimeRange(begin, end);
    }

    // ====== SUPPORT METHODS =======
    private static void setStartOfDay(Calendar cal) {
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
    }

    private static void setEndOfDay(Calendar cal) {
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        cal.set(Calendar.MILLISECOND, 999);
    }
}
