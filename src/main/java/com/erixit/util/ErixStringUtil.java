package com.erixit.util;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ErixStringUtil {
	private final static Logger logger = LoggerFactory.getLogger(ErixStringUtil.class);

    /**
     * Utility method which builds a comma-separated <code>String</code> from
     * an array of <code>String</code>s.
     * 
     * @param parts An array of <code>String</code>.
     * @return A <code>String</code> in the form: part1, part2, part3.
     */
    public static String toCommaSeperated(String[] parts) {
        StringBuilder result = new StringBuilder();
        for(String part: parts) {
            if(result.length() != 0) {
                result.append(", ");
            }
            result.append(part);
        }
        return result.toString();
    }
    
    /**
     * Utility method which builds a comma-separated <code>String</code> from
     * a collection of <code>String</code>s.
     * 
     * @param parts A collection of <code>String</code>.
     * @return A <code>String</code> in the form: part1, part2, part3.
     */
    public static String toCommaSeperated(Collection<String> parts) {
        return toCommaSeperated(parts.toArray(new String[parts.size()]));
    }
    
    /**
     * Utility method which extracts the part <code>String</code>s from
     * a comma seperated <code>String</code>. 
     * 
     * @param commaSeperatedString Comma seperated list of <code>String</code>s in the form: part1, part2, part3
     * @return An array of <code>String</code> containing all constituent parts (trimmed)
     */
    public static String[] fromCommaSeperated(String commaSeperatedString) {
        return commaSeperatedString.split("\\s*,\\s*");
    }
    
    public static byte[] toUtf8Bytes(String text) {
        try {
            return text.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Should never happen !", e);
        }
    }
    
    public static String fromUtf8Bytes(byte[] utf8Text) {
        try {
            return new String(utf8Text, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Should never happen !", e);
        }
    }
    
    public static String toUpperFirstCharacter(String lowercased) {
		return lowercased.substring(0,1).toUpperCase() + lowercased.substring(1);
	}
	
	public static String toLowerFirstCharacter(String uppercased) {
		return uppercased.substring(0,1).toLowerCase() + uppercased.substring(1);
	}
	
	public static String fromDashedToCamelCased(String dashed) {
		StringBuilder result = new StringBuilder();
		
		for (String splitted : dashed.split("-")) 
			result.append(toUpperFirstCharacter(splitted));		
		
		return result.toString();
	}
	
	public static final int DEFAULT_TRUNCATE_LENGTH = 50;
	
	public static String truncate(String input){
		StringBuffer buffer = new StringBuffer();
		int to = DEFAULT_TRUNCATE_LENGTH;
		if(input.length() < DEFAULT_TRUNCATE_LENGTH){
			to = input.length();
		}
		buffer.append(input.substring(0, to));
		buffer.append(" [...]");
		return buffer.toString();
	}
	
	/* remove leading whitespace */
    public static String ltrim(String source) {
        return source.replaceAll("^\\s+", "");
    }

    /* remove trailing whitespace */
    public static String rtrim(String source) {
        return source.replaceAll("\\s+$", "");
    }

    /* replace multiple whitespaces between words with single blank */
    public static String itrim(String source) {
        return source.replaceAll("\\b\\s{2,}\\b", " ");
    }

    /* remove all superfluous whitespaces in source string */
    public static String trim(String source) {
        return itrim(ltrim(rtrim(source)));
    }

    public static String lrtrim(String source){
        return ltrim(rtrim(source));
    }
    
    public static int compareSoftwareVersions(String v1, String v2) {
        v1 = v1.replaceAll("\\s", "").replace("_", ".").replaceAll("-.*$", "");
        v2 = v2.replaceAll("\\s", "").replace("_", ".").replaceAll("-.*$", "");
        String[] a1 = v1.split("\\.");
        String[] a2 = v2.split("\\.");
        List<String> l1 = Arrays.asList(a1);
        List<String> l2 = Arrays.asList(a2);


        int i=0;
        while(true){
            Double d1 = null;
            Double d2 = null;

            try{
                d1 = Double.parseDouble(l1.get(i));
            }catch(IndexOutOfBoundsException e){
            }

            try{
                d2 = Double.parseDouble(l2.get(i));
            }catch(IndexOutOfBoundsException e){
            }

            if (d1 != null && d2 != null) {
                if (d1.doubleValue() > d2.doubleValue()) {
                    return 1;
                } else if (d1.doubleValue() < d2.doubleValue()) {
                    return -1;
                }
            } else if (d2 == null && d1 != null) {
                if (d1.doubleValue() > 0) {
                    return 1;
                }
            } else if (d1 == null && d2 != null) {
                if (d2.doubleValue() > 0) {
                    return -1;
                }
            } else {
                break;
            }
            i++;
        }
        return 0;
    }  
	
	public static Integer toInteger(String string) {
		return toInteger(string, true);
	}

	
	public static Integer toInteger(String string, boolean clean) {
		if(clean) {
			string = clean(string);
		}
		return Integer.parseInt(string);
	}
	
	public static Long toLong(String string) {
		return toLong(string, true);
	}

	
	public static Long toLong(String string, boolean clean) {
		if(clean) {
			string = clean(string);
		}
		return Long.parseLong(string);
	}
		
	private static String clean(String string) {
		String cleaned = string.replaceAll("[^\\d.]", "");
		if("".equals(cleaned)) {
			cleaned = "0";
		}
		return cleaned;
	}

	/**
	 * 
	 * Test if the given string is empty, i.e. string = null or its length = 0.
	 * 
	 * @param s the string to test
	 * @return true, when the system considers the given String to be empty
	 * 
	 */
	public static boolean isEmpty(String s)
	{
		return s == null || s.length() == 0;
	}

	public static boolean isNotEmpty(String s)
	{
		return !isEmpty(s);
	}

	/**
	 * 
	 * Test if the given string is blank, i.e. string = null, its length = 0 or string contains spaces only.
	 * 
	 * @param s the string to test
	 * @return true, when the system considers the given string to be blank
	 * 
	 */
	public static boolean isBlank(String s)
	{
		return isEmpty(s) || s.trim().length() == 0;
	}

	public static boolean isBlankList(List<String> values)
	{
		for (String value : values)
		{
			if (!isBlank(value))
			{
				return false;
			}
		}
		return true;
	}

	public static boolean isNotBlank(String s)
	{
		return !isBlank(s);
	}

	/**
	 * 
	 * Test if the given string is an integer
	 * 
	 * @param s the string to test
	 * @return true, when the system considers the given string to be an integer value
	 * 
	 */
	public static boolean isInteger(String s)
	{
		try
		{
			Integer.parseInt(s);
		}
		catch (NumberFormatException e)
		{
			return false;
		}
		return true;
	}

	public static boolean isDouble(String s)
	{
		// Double.parseDouble(s) cannot handle s == null;
		if (s == null) return false;
		try
		{
			Double.parseDouble(s);
		}
		catch (NumberFormatException e)
		{
			return false;
		}
		return true;
	}

	/**
	 * 
	 * Test if the given string is a positive integer
	 * 
	 * @param s the string to test
	 * @return true, when the system considers the given string to be a positive integer value
	 * 
	 */
	public static final boolean isPositiveInteger(String s)
	{
		if (isBlank(s)) return false;

		// Get rid of plus sign if present
		if (s.charAt(0) == '+')
		{
			s = s.substring(1);
		}

		for (char c : s.toCharArray())
		{
			if (!Character.isDigit(c)) return false;
		}
		return true;
	}

	/**
	 * 
	 * Test if the given string is numeric
	 * 
	 * @param s the string to test
	 * @return true, when the system considers the given string to be a numeric value
	 * 
	 */
	public static boolean isNumeric(String s)
	{
		// Any integer can be parsed into a double too, so only checking on double is sufficient
		return isDouble(s);
	}

	public static final boolean isPositiveNumeric(String s)
	{
		if (isBlank(s)) return false;
		if (s.startsWith("-")) return false;
		return isNumeric(s);
	}

	/**
	 * Convert the given string to an integer
	 * 
	 * @param s the string to convert
	 * @return Integer value extracted from the string
	 * 
	 */
	public static int toInt(String s)
	{
		try
		{
			return Integer.parseInt(s);
		}
		catch (NumberFormatException e)
		{
			return 0;
		}
	}

	/**
	 * Convert the given string to a boolean
	 * 
	 * @param s the string to convert
	 * @return Boolean value extracted from the string
	 * 
	 */
	public static boolean toBoolean(String s)
	{
		try
		{
			return Boolean.parseBoolean(s);
		}
		catch (NumberFormatException e)
		{
			return false;
		}
	}

	/**
	 * Convert the given string to a double
	 * 
	 * @param s the string to convert
	 * @return Double value extracted from the string
	 * 
	 */
	public static Double toDouble(String doubleString)
	{
		return toDouble(doubleString, true);
	}

	public static Double toDouble(String doubleString, boolean clean)
	{
		Double result = Double.NaN;
		if(clean) {
			doubleString = clean(doubleString); 
		}
		try
		{
			return Double.parseDouble(doubleString);
		}
		catch (NumberFormatException e)
		{
			logger.error(String.format("Could not convert %s to a Double."), doubleString);
		}
		return result;
	}
	
	/**
	 * Capitalise string, i.e. set first character of string to upper case
	 * 
	 * @param s : string to capitalise first character of
	 * @return capitalised string
	 */
	public static String capitalise(String s)
	{
		StringBuilder sBuilder = new StringBuilder();
		sBuilder.append(Character.toUpperCase(s.charAt(0)));
		sBuilder.append(s.substring(1));
		return sBuilder.toString();
	}

	public static String toUpperCase(String s)
	{
		if (isNotEmpty(s))
		{
			return s.toUpperCase();
		}
		else
		{
			return s;
		}
	}

	/**
	 * Capitalise character at given index in string
	 * 
	 * @param s : string to capitalise the character of
	 * @param index : the index of the character to capitalise
	 * @return string with capitalised character at index
	 */
	public static String capitalise(String s, int index)
	{
		StringBuilder sBuilder = new StringBuilder();
		sBuilder.append(s.substring(0, index));
		sBuilder.append(Character.toUpperCase(s.charAt(index)));
		sBuilder.append(s.substring(index + 1));
		return sBuilder.toString();
	}

	/**
	 * Decapitalise string, i.e. set first character of string to lower case
	 * 
	 * @param s : string to decapitalise first character of
	 * @return decapitalised string
	 */
	public static String decapitalise(String s)
	{
		StringBuilder sBuilder = new StringBuilder();
		sBuilder.append(Character.toLowerCase(s.charAt(0)));
		sBuilder.append(s.substring(1));
		return sBuilder.toString();
	}

	/**
	 * Remove the last character of the given string
	 * 
	 * @param s : string to remove the last character from
	 * @return the string without last character
	 */
	public static String removeLastCharacter(String s)
	{
		if (s.isEmpty())
		{
			return s;
		}
		return s.substring(0, s.length() - 1);
	}

	/**
	 * Remove square brackets from string. If a dollar curly brackets open "${" is included between the square brackets remove square brackets including content
	 * else just remove the square brackets.
	 * 
	 * @param stringBuilder : the string builder that holds the string to remove the square brackets from
	 */
	public static void removeSquareBrackets(StringBuilder stringBuilder)
	{
		int indexOpenBracket = stringBuilder.indexOf("[");
		while (indexOpenBracket >= 0)
		{
			int indexCloseBracket = stringBuilder.indexOf("]");
			StringBuilder content = new StringBuilder(stringBuilder.substring(indexOpenBracket, indexCloseBracket));
			if (content.indexOf("${") >= 0)
			{
				stringBuilder.delete(indexOpenBracket, indexCloseBracket + 1);
			}
			else
			{
				stringBuilder.deleteCharAt(indexOpenBracket);
				stringBuilder.deleteCharAt(indexCloseBracket - 1);
			}
			indexOpenBracket = stringBuilder.indexOf("[");
		}
	}

	/**
	 * Remove quotes from string.
	 * 
	 * @param s
	 */
	public static String removeQuotes(String s)
	{
		if (s == null)
		{
			return null;
		}

		return s.replaceAll("\"", "");
	}

	/**
	 * 
	 * get the string representation of the given object
	 * 
	 * @param value : the object
	 * @return the string representation of the object
	 */
	public static String getStringValue(Object value)
	{
		// Get string representation of value
		String valueString = "null";
		if (value != null)
		{
			valueString = value.toString();
		}
		return valueString;
	}

}
