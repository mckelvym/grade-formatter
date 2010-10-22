package grade_formatter.models;

import java.io.FileNotFoundException;
import java.io.IOException;

public interface IAbstractReader 
{
	void open(final String fileName) throws FileNotFoundException;
	
	void close();
	
	String readLine() throws IOException;	
}
