package com.erixit.util;

public class ErixRuntimeException extends RuntimeException
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -6390257033995043882L;

	public ErixRuntimeException(String format, Object... arguments)
	{
		super(String.format(format, arguments));
	}

}
