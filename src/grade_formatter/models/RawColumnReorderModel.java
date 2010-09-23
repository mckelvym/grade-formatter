/**
 * 
 */
package grade_formatter.models;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author mark
 *
 */
public class RawColumnReorderModel
{

	/**
	 * 
	 */
	public RawColumnReorderModel()
	{
		// TODO Auto-generated constructor stub
	}
	
	public String formatLine(String line)
	{
		final Matcher m = Pattern.compile("^(\\d+) (\\d+) ([A-Z,.? ]+) (.+)").matcher(line);
		if (m.find())
		{
			return m.group(1) + " " + m.group(2) + " " + m.group(4) + m.group(3);
		}
		return line;
	}
}
