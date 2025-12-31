package com.erixit.util;

public class ErixNumberUtil {
	public static boolean hasValue(Float number) {
		// see https://stackoverflow.com/questions/19397760/in-java-when-is-a-float-equal-to-zero
		boolean result = (Math.signum(number) != 0);
		return result;
	}

	public static boolean doubleEquals(double d1, int d2) {
		// see https://stackoverflow.com/questions/18260213/how-to-test-if-a-double-is-zero/18260267
		boolean result = (Math.abs(d1-d2) < 2 * Double.MIN_VALUE);
		return result;
	}
}
