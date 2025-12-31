package com.erixit.util;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.Predicate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.apache.commons.io.IOUtils;

public class ErixIOUtil {
    
    private static final int READ_BUFFER_SIZE = 512;

	private static final Logger logger = LoggerFactory.getLogger(Files.class);

	private static final String COULD_NOT_READ_FILE = "Could not read file %s";
	
	private static final Charset ENCODING = StandardCharsets.UTF_8;
	
	public static String read(Class<?> clazz, String fileName)
	{
		String result = null;
		InputStream resourceAsStream = clazz.getResourceAsStream(fileName);
		if (resourceAsStream == null)
		{
			logger.error("IOException while reading file " + fileName, ", reason: Could not read file");
			throw new ErixRuntimeException(COULD_NOT_READ_FILE, fileName);
		}
		else
		{
			try
			{
				result = IOUtils.toString(resourceAsStream, ENCODING);
			}
			catch (IOException e)
			{
				logger.error("IOException while reading file " + fileName, ", reason: " + e.getMessage());
				throw new ErixRuntimeException(COULD_NOT_READ_FILE, fileName);
			}
		}
		return result;
	}

	public static List<String> readLines(Class<?> clazz, String fileName)
	{
		ArrayList<String> list = new ArrayList<String>();
		try (InputStream resourceAsStream = clazz.getResourceAsStream(fileName); Scanner s = new Scanner(resourceAsStream))
		{
			while (s.hasNextLine())
			{
				list.add(s.nextLine());
			}
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
		return list;
	}


	public static List<String> readLines(InputStream inputStream)
	{
		ArrayList<String> list = new ArrayList<String>();
		try (Scanner s = new Scanner(inputStream))
		{
			while (s.hasNextLine())
			{
				list.add(s.nextLine());
			}
		}
		catch (RuntimeException e)
		{
			e.printStackTrace();
		}
		return list;
	}
	
	public static InputStream getInputStream(Class<?> clazz, String fileName)
	{
		InputStream resourceAsStream = clazz.getResourceAsStream(fileName);
		if (resourceAsStream == null)
		{
			throw new ErixRuntimeException(COULD_NOT_READ_FILE, fileName);
		}
		return resourceAsStream;
	}

	/**
	 * 
	 * looks in the class path for the specified property file name, and loads the properties from that file
	 * 
	 * @param propertyFileName name of the property file to find on the class path
	 * @return the associated properties object
	 * 
	 */
	public static Properties loadProperties(String propertyFileName)
	{
		Properties result = new Properties();
		ClassLoader classLoader = Files.class.getClassLoader();
		if (classLoader != null)
		{
			URL url = classLoader.getResource(propertyFileName);
			if (url == null)
			{
				url = classLoader.getResource("META-INF/" + propertyFileName);
			}
			if (url != null)
			{
				try
				{
					InputStream in = url.openStream();
					result.load(in);
				}
				catch (IOException e)
				{
					result = null;
					logger.error("Could not load properties file {}, reason: {}", propertyFileName, e.getMessage());
				}
			}
			else
			{
				result = null;
				logger.error("Could not find properties file {}", propertyFileName);
			}
		}
		return result;
	}

	public static List<URL> getUrls(String path, String[] fileNames)
	{
		List<URL> urls = new ArrayList<>();
		for (String fileName : fileNames)
		{
			urls.add(getUrl(path, fileName));
		}
		return urls;
	}

	public static URL getUrl(String path, String fileName)
	{
		try
		{
			return new File(path + "/" + fileName).toURI().toURL();
		}
		catch (MalformedURLException e)
		{
			throw new RuntimeException(e);
		}
	}

	public static File[] findFiles(String directory, final String suffix)
	{
		File[] matchingFiles = null;
		File dir = new File(directory);
		matchingFiles = dir.listFiles(new FilenameFilter()
		{
			@Override
			public boolean accept(File dir, String name)
			{
				return name.endsWith(suffix);
			}
		});
		return matchingFiles;
	}

	public static boolean generateFile(String fileName, String content)
	{
		boolean result = true;

		try
		{
			java.nio.file.Files.write(Paths.get(fileName), content.getBytes());
		}
		catch (IOException e)
		{
			System.out.println("Cannot create file " + fileName);
			System.out.println("Is the file already opened?\n\n\n");
			result = false;
		}

		return result;
	}

	/**
	 * 
	 * @param fileName
	 * @return The file content
	 */
	public static String readFile(String fileName)
	{
		try
		{
			return new String(java.nio.file.Files.readAllBytes(Paths.get(fileName)));
		}
		catch (IOException e)
		{
			System.out.println("Cannot open/read file " + fileName);
		}

		return null;
	}

	public static boolean exists(String fileOrFolderName)
	{
		return java.nio.file.Files.exists(Paths.get(fileOrFolderName));
	}

	/**
	 * Delete folder and all its contents
	 * 
	 * @param folderName
	 */
	public static void deleteFolder(String folderName)
	{
		Path dir = Paths.get(folderName);
		try
		{
			java.nio.file.Files.walkFileTree(dir, new SimpleFileVisitor<Path>()
			{
				@Override
				public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException
				{
					System.out.println("Deleting file: " + file);
					java.nio.file.Files.delete(file);
					return FileVisitResult.CONTINUE;
				}

				@Override
				public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException
				{
					System.out.println("Deleting dir: " + dir);
					if (exc == null)
					{
						java.nio.file.Files.delete(dir);
						return FileVisitResult.CONTINUE;
					}
					else
					{
						throw exc;
					}
				}
			});
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	/**
	 * 
	 * @param fileName to be deleted
	 */
	public static boolean deleteFile(String fileName)
	{
		boolean result = true;

		try
		{
			java.nio.file.Files.delete(Paths.get(fileName));
		}
		catch (NoSuchFileException x)
		{
			System.err.format("%s: no such" + " file or directory%n", fileName);
			result = false;
		}
		catch (DirectoryNotEmptyException x)
		{
			System.err.format("%s not empty%n", fileName);
			result = false;
		}
		catch (IOException x)
		{
			// File permission problems are caught here.
			System.err.println(x);
			result = false;
		}

		return result;
	}

	public static File getOrCreateFolder(String folderName)
	{
		File dir = new File(folderName);
		if (!dir.exists())
		{
			if (!dir.mkdir())
			{
				throw new RuntimeException("Directory (" + folderName + ") could not be created");
			}
		}
		// tmp_dir += "\\";
		return dir;
	}

	public static void copyToFolder(File file, String destinationFolder)
	{
		try
		{
			java.nio.file.Files.copy(file.toPath(), (new File(destinationFolder + file.getName())).toPath(), StandardCopyOption.REPLACE_EXISTING);
		}
		catch (IOException e)
		{
			logger.error(String.format("Could not copy file %s, reason: %s", file, e.getMessage()));
		}
	}

	public static File getFile(String fileName, InputStream inputStream)
	{
		File file = null;
		try
		{
			byte[] buffer = new byte[inputStream.available()];
			inputStream.read(buffer);

			file = getFileCreatingDirectories(fileName);
			FileOutputStream outStream = new FileOutputStream(file);
			outStream.write(buffer);
			outStream.close();
		}
		catch (IOException e)
		{
			logger.error(String.format("File %s could not be created.", fileName));
		}
		return file;
	}

	public static File getFileCreatingDirectories(String fileName)
	{
		File file = new File(fileName);
		// if the parent directories don't exist yet, create them ...
		file.getParentFile().mkdirs();
		return file;
	}

	public static <T> List<T> processLines(Class<?> clazz, String textFile, Predicate<String> lineSelector, Function<String, T> lineOperator)
	{
		List<T> result = new ArrayList<>();
		InputStream inputStream = null;
		if (clazz == null)
		{
			try
			{
				inputStream = new FileInputStream(textFile);
				result = doProcess(textFile, lineSelector, lineOperator, result, inputStream);
			}
			catch (FileNotFoundException e)
			{
				logger.error(String.format("File %s could not be found.", textFile));
			}
		}
		else
		{
			inputStream = clazz.getResourceAsStream(textFile);
			result = doProcess(textFile, lineSelector, lineOperator, result, inputStream);
		}
		return result;
	}

	private static <T> List<T> doProcess(String textFile, Predicate<String> lineSelector, Function<String, T> lineOperator, List<T> result,
			InputStream inputStream)
	{
		try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream)))
		{
			String line = null;
			while ((line = reader.readLine()) != null)
			{
				if (lineSelector.test(line))
				{
					T addLine = lineOperator.apply(line);
					if (addLine != null)
					{
						result.add(addLine);
					}
				}
			}
		}
		catch (IOException e)
		{
			logger.error(String.format("Could not read file %s, reason: %s", textFile, e.getMessage()));
		}
		return result;
	}

    public static byte[] readInputStream(InputStream inputStream) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        byte[] buffer = new byte[READ_BUFFER_SIZE];
        int readBytes = 0;
        
        try {
            readBytes = inputStream.read(buffer);
            while (readBytes != -1) {
                output.write(buffer, 0, readBytes);
                readBytes = inputStream.read(buffer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return output.toByteArray();
    }
    
    /**
     * Unconditionally close an <code>InputStream</code>.
     * <p>
     * Equivalent to {@link InputStream#close()}, except any exceptions will be ignored.
     * This is typically used in finally blocks.
     *
     * @param input  the InputStream to close, may be null or already closed
     */
    public static void closeQuietly(InputStream input) {
        try {
            if (input != null) {
                input.close();
            }
        } catch (IOException ioe) {
            // ignore
        }
    }
    
    public static String readTextFile(String textFile) throws FileNotFoundException {
        return readTextFile(new File(textFile));
    }
    
    public static String readTextFile(File textFile) throws FileNotFoundException {
        return readTextFile(new FileInputStream(textFile));
    }

	public static String readTextFile(InputStream input) {
        try {
            byte[] output = readInputStream(input);
            return ErixStringUtil.fromUtf8Bytes(output);
        } finally {
            closeQuietly(input);
        }
	}
    
}
