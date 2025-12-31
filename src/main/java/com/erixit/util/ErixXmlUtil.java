package com.erixit.util;

import java.math.BigInteger;
import java.sql.Date;
import java.util.GregorianCalendar;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ErixXmlUtil {
	private static Logger logger = LoggerFactory.getLogger(ErixXmlUtil.class);
	
	/*
	 * Converts java.sql.Date to javax.xml.datatype.XMLGregorianCalendar
	 */
	public static XMLGregorianCalendar toXMLGregorianCalendar(Date date) {
		GregorianCalendar gCalendar = new GregorianCalendar();
		gCalendar.setTime(date);
		XMLGregorianCalendar xmlCalendar = null;
		try {
			xmlCalendar = DatatypeFactory.newInstance()
					.newXMLGregorianCalendar(gCalendar);
		} catch (DatatypeConfigurationException ex) {
			logger.error("Error during conversion of date " + date + " to a XMLGregorianCalendar");
		}
		return xmlCalendar;
	}

	/*
	 * Converts XMLGregorianCalendar to java.util.Date in Java
	 */
	public static Date fromXMLGregorianCalendar(XMLGregorianCalendar calendar) {
		if (calendar == null) {
			return null;
		}
		return new Date(calendar.toGregorianCalendar().getTime().getTime());
	}

	public static BigInteger toBigInteger(int integer) {
		return BigInteger.valueOf(integer);
	}
	
	public static int fromBigInteger(BigInteger bigInteger) {
		return bigInteger.intValue();
	}	
}