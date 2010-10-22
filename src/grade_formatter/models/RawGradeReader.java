/**
 * 
 */
package grade_formatter.models;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author mark
 * 
 */
public class RawGradeReader implements IAbstractReader
{
	private BufferedReader	m_Reader;

	/**
	 * 
	 */
	public RawGradeReader()
	{
		// TODO Auto-generated constructor stub
	}

	private Boolean acceptLine(final String line)
	{
		final Matcher m = Pattern.compile("^(\\d+) (\\d+)").matcher(line);
		if (m.find())
		{
			return true;
		}
		return false;
	}

	public void open(final String fileName) throws FileNotFoundException
	{
		m_Reader = new BufferedReader(new FileReader(fileName));
	}
	
	public void close()
	{
		try
		{
			m_Reader.close();
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}

	public String readLine() throws IOException
	{
		String line = m_Reader.readLine();
		if (line == null)
		{
			return line;
		}
		else
		{
			while (line != null && !acceptLine(line))
			{
				line = m_Reader.readLine();
			}
			return line;
		}
	}
}
