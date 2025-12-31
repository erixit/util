package com.erixit.util;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

public class ErixTimeUtil
{
	private static final String DATE_PATTERN = "yyyy-MM-dd";
	private static final String DISPLAY_DATE_PATTERN = "dd-MM-yyyy";
	private static final String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";

	private static final DateFormat DATE_FORMAT = new SimpleDateFormat(DATE_PATTERN);
	private static final DateFormat DISPLAY_DATE_FORMAT = new SimpleDateFormat(DISPLAY_DATE_PATTERN);
	private static final DateFormat DATE_TIME_FORMAT = new SimpleDateFormat(DATE_TIME_PATTERN);

	/**
	 * Calculate difference between dates (date1 - date2) based on time in milliseconds
	 * 
	 * @param date1 : first date
	 * @param date2 : second date
	 * @return difference in milliseconds
	 */
	public static long minus(Calendar date1, Calendar date2)
	{
		return date1.getTimeInMillis() - date2.getTimeInMillis();
	}

	/**
	 * Check whether date1 < date2 based on time in milliseconds
	 * 
	 * @param date1 : first date
	 * @param date2 : second date
	 * @return
	 */
	public static boolean lt(Calendar date1, Calendar date2)
	{
		return date1.getTimeInMillis() < date2.getTimeInMillis();
	}

	/**
	 * Create a Calendar object for the specified year, month and day.
	 * 
	 * @param year : year
	 * @param month : month of year. January = 0.
	 * @param day : day of month.
	 * @return
	 */
	public static Calendar createCalendar(int year, int month, int day)
	{
		Calendar c = Calendar.getInstance();
		c.clear();
		c.set(year, month - 1, day);
		return c;
	}

	public static String toDateString(Calendar calendar)
	{
		return DATE_FORMAT.format(calendar.getTime());
	}

	public static String toDateString(Date date)
	{
		return DATE_FORMAT.format(date.getTime());
	}

	public static String toDateString(LocalDate localDate)
	{
		return toDateString(localDate, DATE_PATTERN);
	}

	public static String toDisplayDateString(LocalDate localDate)
	{
		return toDateString(localDate, DISPLAY_DATE_PATTERN);
	}

	public static String toDisplayDateString(Date date) {
		return DISPLAY_DATE_FORMAT.format(date.getTime());
	}
	
	public static String toDateString(LocalDate localDate, String pattern)
	{
		return localDate.format(DateTimeFormatter.ofPattern(pattern));
	}
	
	public static String toDateTimeString(Calendar calendar)
	{
		return DATE_TIME_FORMAT.format(calendar.getTime());
	}

	public static String toDateTimeString(Date date)
	{
		return DATE_TIME_FORMAT.format(date.getTime());
	}

	public static String toDateTimeString(LocalDate localDate)
	{
		return localDate.format(DateTimeFormatter.ofPattern(DATE_TIME_PATTERN));
	}
	
	/**
	 * Convert a string with the format "yyyy-MM-dd" to date
	 * 
	 * @param string
	 * @return
	 */
	public static Date toDate(String value)
	{
		Date date = null;
		if (!ErixStringUtil.isEmpty(value))
		{
			try
			{
				date = DATE_FORMAT.parse(value);
			}
			catch (ParseException e)
			{
				throw new RuntimeException(e);
			}
		}
		return date;
	}
	
	/**
	 * Convert a string with the format "dd-MM-yyyy" to date
	 * 
	 * @param string
	 * @return
	 */
	public static Date convertDisplayDate(String displayDate)
	{
		Date date = null;
		if (!ErixStringUtil.isEmpty(displayDate))
		{
			try
			{
				date = DISPLAY_DATE_FORMAT.parse(displayDate);
			}
			catch (ParseException e)
			{
				throw new RuntimeException(e);
			}
		}
		return date;
	}

	/**
	 * Convert a string with the format "yyyy-MM-dd HH:mm:ss" to date
	 * 
	 * @param string
	 * @return
	 */
	public static Date toDateTime(String value)
	{
		Date date = null;
		if (!ErixStringUtil.isEmpty(value))
		{
			try
			{
				date = DATE_TIME_FORMAT.parse(value);
			}
			catch (ParseException e)
			{
				throw new RuntimeException(e);
			}
		}
		return date;
	}

	public static boolean equalDate(Date date1, Date date2)
	{
		return DATE_FORMAT.format(date1).equals(DATE_FORMAT.format(date2));
	}

	public static boolean equalDateTime(Date date1, Date date2)
	{
		return DATE_TIME_FORMAT.format(date1).equals(DATE_TIME_FORMAT.format(date2));
	}
	
	public static java.sql.Date toSqlDate(java.util.Date utilDate) {
		java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
		return sqlDate;
	}
		
	public static java.util.Date fromSqlDate(java.sql.Date sqlDate) {
		java.util.Date utilDate = new java.util.Date(sqlDate.getTime());
		return utilDate;
	}
	
	/* LocalDate stuff */

	public static Date convertToDate(LocalDate localDate) {
	    return java.util.Date.from(localDate.atStartOfDay()
	      .atZone(ZoneId.systemDefault())
	      .toInstant());
	}
	
	public static LocalDate convertToLocalDate(Date date) {
	    return date.toInstant()
	      .atZone(ZoneId.systemDefault())
	      .toLocalDate();
	}
	
	/* zie https://mkyong.com/java8/java-8-how-to-convert-string-to-localdate/
	 * verwacht formaat: yyyy-MM-dd
	 */
	public static LocalDate convertToLocalDate(String dateString) {
		return LocalDate.parse(dateString);
	}
	
	public static LocalDate convertDisplayDateToLocalDate(String dateString) {
		return convertToLocalDate(dateString, DISPLAY_DATE_PATTERN);
	}
	
	/* zie https://mkyong.com/java8/java-8-how-to-convert-string-to-localdate/
	 */
	public static LocalDate convertToLocalDate(String dateString, String format) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
		return LocalDate.parse(dateString, formatter);
	}
	
	public static Date today() {
		Date today = Calendar.getInstance().getTime();
		return today;
	}

	public static LocalDate getLastDayOfMonth(Integer month, Integer year) {
		LocalDate initial = LocalDate.of(year, month, 1);
		LocalDate end = initial.withDayOfMonth(initial.getMonth().length(initial.isLeapYear()));
		return end;
	}

	public static boolean sameMonth(Date date1, Date date2) {
		return DATE_FORMAT.format(date1).substring(0, 7).equals(
				DATE_FORMAT.format(date2).substring(0, 7));
	}

}
