package com.demandplatform.common.utils;

import java.lang.management.ManagementFactory;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

import org.apache.commons.lang3.time.DateFormatUtils;

/**
 * 时间工具类
 *
 * @author ruoyi
 */
public class DateUtils extends org.apache.commons.lang3.time.DateUtils {
    public static String YYYY = "yyyy";

    public static String YYYY_MM = "yyyy-MM";

    public static String YYYY_MM_DD = "yyyy-MM-dd";

    public static String YYYYMMDDHHMMSS = "yyyyMMddHHmmss";

    public static String YYYY_MM_DD_HH_MM_SS = "yyyy-MM-dd HH:mm:ss";

    public static String HH_MM = "HH:mm";

    public static String[] parsePatterns =
            {"yyyy-MM-dd", "yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH","yyyy-MM-dd HH:mm", "yyyy-MM", "yyyy/MM/dd", "yyyy/MM/dd HH:mm:ss",
                    "yyyy/MM/dd HH:mm", "yyyy/MM", "yyyy.MM.dd", "yyyy.MM.dd HH:mm:ss", "yyyy.MM.dd HH:mm", "yyyy.MM", "yyyy-MM-dd HH:mm:ss.SSS"};

    private static SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /**
     * 获取当前Date型日期
     *
     * @return Date() 当前日期
     */
    public static Date getNowDate() {
        return new Date();
    }

    public static String getLastOneDate() {
        Calendar ca = Calendar.getInstance();
        ca.setTime(getNowDate());
        ca.add(Calendar.DATE, -1);
        return parseDateToStr(YYYY_MM_DD, ca.getTime());
    }

    public static String getMonth() {
        return dateTimeNow(YYYY_MM);
    }

    /**
     * 获取当前日期, 默认格式为yyyy-MM-dd
     *
     * @return String
     */
    public static String getDate() {
        return dateTimeNow(YYYY_MM_DD);
    }

    public static final String getTime() {
        return dateTimeNow(YYYY_MM_DD_HH_MM_SS);
    }

    public static final String dateTimeNow() {
        return dateTimeNow(YYYYMMDDHHMMSS);
    }

    public static final String dateTimeNow(final String format) {
        return parseDateToStr(format, new Date());
    }

    public static final String dateTime(final Date date) {
        return parseDateToStr(YYYY_MM_DD, date);
    }

    public static final String parseDateToStr(final String format, final Date date) {
        return new SimpleDateFormat(format).format(date);
    }

    public static final Date dateTime(final String format, final String ts) {
        try {
            return new SimpleDateFormat(format).parse(ts);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 日期路径 即年/月/日 如2018/08/08
     */
    public static final String datePath() {
        Date now = new Date();
        return DateFormatUtils.format(now, "yyyy/MM/dd");
    }

    /**
     * 日期路径 即年/月/日 如20180808
     */
    public static final String dateTime() {
        Date now = new Date();
        return DateFormatUtils.format(now, "yyyyMMdd");
    }

    /**
     * 日期型字符串转化为日期 格式
     */
    public static Date parseDate(Object str) {
        if (str == null) {
            return null;
        }
        try {
            return parseDate(str.toString(), parsePatterns);
        } catch (ParseException e) {
            return null;
        }
    }

    /**
     * 获取服务器启动时间
     */
    public static Date getServerStartDate() {
        long time = ManagementFactory.getRuntimeMXBean().getStartTime();
        return new Date(time);
    }

    /**
     * 计算两个时间差
     */
    public static String getDatePoor(Date endDate, Date nowDate) {
        long nd = 1000 * 24 * 60 * 60;
        long nh = 1000 * 60 * 60;
        long nm = 1000 * 60;
        // long ns = 1000;
        // 获得两个时间的毫秒时间差异
        long diff = endDate.getTime() - nowDate.getTime();
        // 计算差多少天
        long day = diff / nd;
        // 计算差多少小时
        long hour = diff % nd / nh;
        // 计算差多少分钟
        long min = diff % nd % nh / nm;
        // 计算差多少秒//输出结果
        // long sec = diff % nd % nh % nm / ns;
        return day + "天" + hour + "小时" + min + "分钟";
    }

    public static int caculatorTwoDayDelay(Date endDate, Date nowDate) {
        long nd = 1000 * 24 * 60 * 60;
        long diff =  nowDate.getTime() - endDate.getTime();
        // 计算差多少天
        int ceil = (int) Math.ceil(diff * 1.0 / nd);
        return ceil;
    }

    public static String getTwelveHoursAgoTime() {
        Date now = new Date();
        long l = now.getTime() - 60 * 60 * 1000 * 12;
        String format = dateFormat.format(l);
        return format;
    }

    public static Date getClassTime() {
        int currentHour = getNowDate().getHours();
        if (currentHour >= 8 && currentHour < 20) {
            return parseDate(getDate() + " 08:00:00");
        } else if (currentHour < 8) {
            return parseDate(getLastOneDate() + " 20:00:00");
        } else {
            return parseDate(getDate() + " 20:00:00");
        }
    }

    public static Integer getMontClassNumber(Date date){
        int currentHour = date.getHours();
        int dateNumberOfMonth = getDateNumberOfMonth(parseDateToStr(YYYY_MM_DD, date))-1;
        if (currentHour >= 8 && currentHour < 20) {
            return dateNumberOfMonth *2 +1;
        } else if (currentHour < 8) {
            return dateNumberOfMonth;
        } else {
            return (dateNumberOfMonth+1)*2;
        }
    }

    public static Date getLastClassTime() {
        Date classTime = getClassTime();
        long l = classTime.getTime() - 60 * 60 * 1000 * 12;
        Date date = new Date(l);
        return date;
    }

    public static Date getLastClassTime(Date currentDate) {
        Date classTime = getClassTime(currentDate);
        long l = classTime.getTime() - 60 * 60 * 1000 * 12;
        Date date = new Date(l);
        return date;
    }

    public static Date getNextClassTime(Date currentDate) {
        Date classTime = getClassTime(currentDate);
        long l = classTime.getTime() + 60 * 60 * 1000 * 12;
        Date date = new Date(l);
        return date;
    }

    public static Date getCurrentTime() {
        return new Date();
    }

    public static Date getTodayStartTime() {
        return parseDate(getDate() + " 00:00:00");
    }

    public static Date getYesterdayStartTime() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, -1);
        Date date = calendar.getTime();
        return parseDate(DateFormatUtils.format(date, "yyyy-MM-dd") + " 00:00:00");
    }

    public static List<String> getMonthAllDate() {
        ArrayList<String> dates = new ArrayList<>();
        Calendar ca = Calendar.getInstance();
        int count = ca.get(Calendar.DAY_OF_MONTH);
        for (int i = count - 1; i >= 0; i--) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.DATE, -i);
            dates.add(DateFormatUtils.format(calendar.getTime(), "yyyy-MM-dd"));
        }
        return dates;
    }

    public static List<String> getMonthAllDate(String dateString) {
        ArrayList<String> dates = new ArrayList<>();
        Date date = parseDate(dateString + " 00:00:00");
        Calendar ca = Calendar.getInstance();
        ca.setTime(date);
        int count = ca.get(Calendar.DAY_OF_MONTH);
        for (int i = count - 1; i >= 0; i--) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.add(Calendar.DATE, -i);
            dates.add(DateFormatUtils.format(calendar.getTime(), "yyyy-MM-dd"));
        }
        return dates;
    }

    public static List<String> getLastNMonthAllDate(String dateString,int count){
        //count是前几个月
        List<String> dates = new ArrayList<>();
        Date date = parseDate(dateString + " 00:00:00");
        Calendar ca = Calendar.getInstance();
        ca.setTime(date);
        int curCount = ca.get(Calendar.DAY_OF_MONTH);
        Calendar calendar = Calendar.getInstance();
        for(int i=count-1;i>=0;i--){
            if(i == count-1){
                for(int j = curCount-1;j>=0;j--){
                    calendar.setTime(date);
                    calendar.add(Calendar.DATE,-j);
                    dates.add(DateFormatUtils.format(calendar.getTime(), "yyyy-MM-dd"));
                }
                calendar.setTime(date);
            }
            else
            {
                calendar.add(Calendar.MONTH,0);
                calendar.set(Calendar.DAY_OF_MONTH,0);
                Calendar curca = Calendar.getInstance();
                curca.setTime(calendar.getTime());
                int monthSum = calendar.get(Calendar.DAY_OF_MONTH);
                for(int j = monthSum-1;j>=0;j--){
                    curca.setTime(calendar.getTime());
                    curca.add(Calendar.DATE,-j);
                    dates.add(DateFormatUtils.format(curca.getTime(), "yyyy-MM-dd"));
                }
            }
        }
        dates = dates.stream().sorted().collect(Collectors.toList());
        return dates;
    }
    public static int getDateNumberOfMonth(String dateString) {
        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.DAY_OF_MONTH);
    }

    public static long getDateSecondPoor(Date endDate, Date nowDate) {
        long nd = 1000 * 24 * 60 * 60;
        long nh = 1000 * 60 * 60;
        long nm = 1000 * 60;
        long ns = 1000;
        // 获得两个时间的毫秒时间差异
        long diff = (endDate.getTime() - nowDate.getTime()) / ns;
        return diff;
    }

    public static String getMonthString(String dateString) {
        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        int i = cal.get(Calendar.MONTH);
        return String.valueOf(i + 1);
    }

    public static List<String> getCurrSixMonthList(String dateString) {
        List<String> monthList = new ArrayList<>();

        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.setTime(date);

        int currYear = cal.get(Calendar.YEAR);
        int currMonth = cal.get(Calendar.MONTH) + 1;

        for (int i = 5; i >= 0; i--) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.DAY_OF_MONTH, 1);
            calendar.set(currYear, currMonth - i, 0);
            monthList.add(parseDateToStr(YYYY_MM, calendar.getTime()));
        }
        return monthList;
    }

    public static Date getCurrentMonthFirstDay() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MONTH, 0);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        return cal.getTime();
    }

    public static String getMonthFirstDay(String dateString) {
        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        return parseDateToStr(YYYY_MM_DD, cal.getTime());
    }

    public static String getNextMonthFirstDay(String dateString) {
        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.MONTH, cal.get(Calendar.MONTH) + 1);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        return parseDateToStr(YYYY_MM_DD, cal.getTime());
    }

    public static String getCurrentMonthFirstDay(String dateString) {
        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.MONTH, 0);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        return parseDateToStr(YYYY_MM_DD, cal.getTime());
    }

    public static String getLastMonthFirstDay(String dateString) {
        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.MONTH, cal.get(Calendar.MONTH) - 1);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        return parseDateToStr(YYYY_MM_DD, cal.getTime());
    }

    public static String getLastNMonthLastDay(String monthString, int i){
        Date date = parseDate(monthString +" 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.MONTH, cal.get(Calendar.MONTH) - i);
        cal.set(Calendar.DAY_OF_MONTH, -1);
        return parseDateToStr("dd", cal.getTime());
    }

    public static String getCurrentWeekFirstDay(String dateString) {
        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.setFirstDayOfWeek(Calendar.MONDAY);
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        return parseDateToStr(YYYY_MM_DD, cal.getTime());
    }

    public static Date getCurrentWeekFirstDay() {
        Calendar cal = Calendar.getInstance();
        cal.setFirstDayOfWeek(Calendar.MONDAY);
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        return cal.getTime();
    }

    public static int getDayOfWeek(String dateString) {
        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        int dayNum = cal.get(Calendar.DAY_OF_WEEK);
        return dayNum == 1 ? 7 : --dayNum;
    }

    public static String getWeekString(String dateString) {
        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setFirstDayOfWeek(Calendar.MONDAY);
        cal.setTime(date);
        int i = cal.get(Calendar.WEEK_OF_YEAR);
        return String.valueOf(i);
    }

    public static List<String> getLastFourWeekList(String dateString) {
        List<String> weekList = new ArrayList<>();

        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setFirstDayOfWeek(Calendar.MONDAY);
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        cal.setTime(date);

        int currYear = cal.get(Calendar.YEAR);
        int currWeek = cal.get(Calendar.WEEK_OF_YEAR);

        for (int i = 4; i >= 1; i--) {
            Calendar calendar = Calendar.getInstance();
            calendar.setFirstDayOfWeek(Calendar.MONDAY);
            calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
            int weekOfYear = currWeek - i;
            calendar.setWeekDate(currYear, weekOfYear, 1);

            weekList.add((weekOfYear <= 0 ? currYear - 1 : currYear) + "W" + calendar.get(Calendar.WEEK_OF_YEAR));
        }
        return weekList;
    }
    public static List<String> getLastNWeekList(String dateString,int count) {
        List<String> weekList = new ArrayList<>();

        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setFirstDayOfWeek(Calendar.MONDAY);
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        cal.setTime(date);

        int currYear = cal.get(Calendar.YEAR);
        int currWeek = cal.get(Calendar.WEEK_OF_YEAR);

        for (int i = count; i >= 1; i--) {
            Calendar calendar = Calendar.getInstance();
            calendar.setFirstDayOfWeek(Calendar.MONDAY);
            calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
            int weekOfYear = currWeek - i+1;
            calendar.setWeekDate(currYear, weekOfYear, 1);

            weekList.add((weekOfYear <= 0 ? currYear - 1 : currYear) + "W" + calendar.get(Calendar.WEEK_OF_YEAR));
        }
        return weekList;
    }
    public static Map<String,List<String>> getLastNWeek(String dateString,int count){
        Map<String,List<String>> weekMap = new HashMap<>();
        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setFirstDayOfWeek(Calendar.MONDAY);
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        cal.setTime(date);
        int currYear = cal.get(Calendar.YEAR);
        int currWeek = cal.get(Calendar.WEEK_OF_YEAR);
        int currWeekDay = cal.get(Calendar.DAY_OF_WEEK)-1;
        for(int i=count;i>=1;i--){
            Calendar calendar = Calendar.getInstance();
            calendar.setFirstDayOfWeek(Calendar.MONDAY);
            calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
            int weekOfYear = currWeek - i+1 ;
            if(i!=1){
                List<String> dayList = new ArrayList<>();
                for(int j=1;j<=7;j++){
                    if(j==7)
                        calendar.setWeekDate((weekOfYear <= 0 ? currYear - 1 : currYear),weekOfYear,1);
                    else
                       calendar.setWeekDate((weekOfYear <= 0 ? currYear - 1 : currYear),weekOfYear,j+1);
                    dayList.add(DateFormatUtils.format(calendar.getTime(),"yyyy-MM-dd"));
                }
                weekMap.put((weekOfYear <= 0 ? currYear - 1 : currYear) + "W" + calendar.get(Calendar.WEEK_OF_YEAR),
                        dayList);
            }
            else {
                List<String> dayList = new ArrayList<>();
                for (int j=1;j<=currWeekDay;j++){
                    if(j==7)
                        calendar.setWeekDate((weekOfYear <= 0 ? currYear - 1 : currYear),weekOfYear,1);
                    else
                       calendar.setWeekDate((weekOfYear <= 0 ? currYear - 1 : currYear),weekOfYear,j+1);
                    dayList.add(DateFormatUtils.format(calendar.getTime(),"yyyy-MM-dd"));
                }
                weekMap.put((weekOfYear <= 0 ? currYear - 1 : currYear) + "W" + calendar.get(Calendar.WEEK_OF_YEAR),
                        dayList);
            }
        }
        return weekMap;
    }
    public static Date getMeterTime() {
        Date currentTime = getCurrentTime();
        Calendar cal = Calendar.getInstance();
        cal.setTime(currentTime);
        switch (cal.get(Calendar.HOUR_OF_DAY) / 4) {
            case 0:
                return parseDate(getDate() + " 00:00:00");
            case 1:
                return parseDate(getDate() + " 04:00:00");
            case 2:
                return parseDate(getDate() + " 08:00:00");
            case 3:
                return parseDate(getDate() + " 12:00:00");
            case 4:
                return parseDate(getDate() + " 16:00:00");
            case 5:
                return parseDate(getDate() + " 20:00:00");
            default:
                return currentTime;
        }
    }

    public static String getMeterType(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        switch (cal.get(Calendar.HOUR_OF_DAY) / 4) {
            case 0:
                return "0-4";
            case 1:
                return "4-8";
            case 2:
                return "8-12";
            case 3:
                return "12-16";
            case 4:
                return "16-20";
            case 5:
                return "20-24";
            default:
                return "0-4";
        }
    }


    public static Date getClassTime(Date date){
        int currentHour = date.getHours();
        if (currentHour >= 8 && currentHour < 20) {
            return parseDate(parseDateToStr(YYYY_MM_DD, date) + " 08:00:00");
        } else if (currentHour < 8) {
            return parseDate(parseDateToStr(YYYY_MM_DD, getLastOneDate(date)) + " 20:00:00");
        } else {
            return parseDate(parseDateToStr(YYYY_MM_DD, date) + " 20:00:00");
        }
    }

    public static int getCurrentMonthDay() {
        Calendar a = Calendar.getInstance();
        a.set(Calendar.DATE, 1);
        a.roll(Calendar.DATE, -1);
        int maxDate = a.get(Calendar.DATE);
        return maxDate;
    }

    public static String judgeClassType(Date classTime){
        int hour = classTime.getHours();
        if(hour >= 20 || hour < 8){
            return "pm";
        }else{
            return "am";
        }
    }

    public static Date getLastOneDate(Date caDate) {
        Calendar ca = Calendar.getInstance();
        ca.setTime(caDate);
        ca.add(Calendar.DATE, -1);
        return ca.getTime();
    }

    public static Date getLastNDate(Date caDate, Integer n) {
        Calendar ca = Calendar.getInstance();
        ca.setTime(caDate);
        ca.add(Calendar.DATE, -n);
        return ca.getTime();
    }

    public static List<String> getLastSixDayTime() {
        return getLastNDayTime(6);
    }

    public static List<String> getLastNDayTime(int i) {
        try {
            return getLastNDayTime(i, getDate());
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }
    public static List<String> getLastNDayTime(int i, String dateTime) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date simpleDate = sdf.parse(dateTime);
        Calendar calendar = Calendar.getInstance();

        ArrayList<String> list = new ArrayList<>();
        for(; i>=1; i--){
//            Calendar calendar = Calendar.getInstance();
            calendar.setTime(simpleDate);
            calendar.add(Calendar.DATE, -i);
            Date date = calendar.getTime();
            list.add(DateFormatUtils.format(date, "yyyy-MM-dd"));
        }
        return list;
    }

    public static String getLastNMonth(String dateString, int n) {
        Date date = parseDate(dateString +" 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.setTime(date);
        cal.add(Calendar.MONTH, -n);
        return DateFormatUtils.format(cal.getTime(), "yyyy-MM");
    }

    public static String getLastNMonthString(String dateString, int n) {
        Date date = parseDate(dateString+" 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.setTime(date);
        cal.add(Calendar.MONTH, -n);
        int i = cal.get(Calendar.MONTH);
        return String.valueOf(i+1);
    }

    public static String getLastNHourTime(String dateTimeString, int n) {
        Date dateTime = parseDate(dateTimeString);
        Calendar cal = Calendar.getInstance();
        cal.setTime(dateTime);
        cal.add(Calendar.HOUR, n);
        return DateFormatUtils.format(cal.getTime(), YYYY_MM_DD_HH_MM_SS);
    }

    public static String getNextOneDate(Date caDate) {
        Calendar ca = Calendar.getInstance();
        ca.setTime(caDate);
        ca.add(Calendar.DATE, 1);
        return parseDateToStr(YYYY_MM_DD, ca.getTime());
    }

    public static Date getNextOneDay(Date caDate) {
        Calendar ca = Calendar.getInstance();
        ca.setTime(caDate);
        ca.add(Calendar.DATE, 1);
        return ca.getTime();
    }

    public static String getNextDay(String dateString) {
        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.DATE, cal.get(Calendar.DATE) + 1);
        return parseDateToStr(YYYY_MM_DD, cal.getTime());
    }

    public static String getNextNDay(String dateString, int n) {
        Date date = parseDate(dateString + " 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.DATE, cal.get(Calendar.DATE) + n);
        return parseDateToStr(YYYY_MM_DD, cal.getTime());
    }

    public static String getNextMonth(String dateString) {
        Date date = parseDate(dateString + "-01 00:00:00");
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.MONTH, 1);
        return DateFormatUtils.format(cal.getTime(), "yyyy-MM");
    }

    public static Date getLastOneDayTime(Date date) {
        return new Date(date.getTime() - 60 * 60 * 1000 * 24);
    }

}
