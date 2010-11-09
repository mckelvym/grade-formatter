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
	public static void main(String[] args)
	{
		RawColumnReorderModel test = new RawColumnReorderModel();
		System.out.println(test.formatLine("48 09198 HAWOLO, DEVUMIF U. 004 37.00 37.00 C"));
		System.out.println(test.formatLine("\\"09198\\",\\"DEVUMIF\\",\\"HAWOLOD\\",,\"  5\",28,30"));
	}
	
	
	/**
	 * 
	 */
	public RawColumnReorderModel()
	{
		// TODO Auto-generated constructor stub
	}
	
	public String formatLine(String line)
	{
		Matcher m;
		m = Pattern.compile("^(\\d+) (\\d+) ([A-Z.? ]+), ([A-Z]+) (.+) (\\d+\\.\\d+) (.+)").matcher(line);
		if (m.find())
		{
			return m.group(3) + " " + m.group(4) + " " + m.group(6);
		}
		m = Pattern.compile("^(\\d+) (\\d+) ([A-Z.? ]+) (.+) (\\d+\\.\\d+) (.+)$").matcher(line);
		if (m.find())
		{
			return m.group(3) + " - " + m.group(5);
		}
		m = Pattern.compile("^(\\d+) (\\d+) ([A-Z0-9.? ]+), ([A-Z]+) (.+) (\\d+\\.\\d+) (.+)").matcher(line);
		if (m.find())
		{
			return m.group(3) + " " + m.group(4) + " " + m.group(6);
		}
		return line;
	}
}
