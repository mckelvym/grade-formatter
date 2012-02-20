/**
 * 
 */
package grade_formatter.models.classes;

import grade_formatter.models.interfaces.IGrade;

/**
 * @author mark
 * 
 */
public class Grade extends Person implements IGrade
{
	protected String	m_Grade;

	/**
	 * Line is assumed to be length 3, with Lastname, Firstname, Grade.
	 * 
	 * @param line
	 * @throws Exception
	 */
	public Grade(final String line[]) throws Exception
	{
		this(line[0], line[1], line[2]);
	}

	public Grade(final String p_Lastname, final String p_Firstname,
			final String p_Grade)
	{
		super(p_Lastname, p_Firstname);
		m_Grade = p_Grade.trim();
	}

	/*
	 * (non-Javadoc)
	 * @see grade_formatter.models.classes.IGrade#getGrade()
	 */
	@Override
	public String getGrade()
	{
		return m_Grade;
	}

	/*
	 * (non-Javadoc)
	 * @see grade_formatter.models.classes.IGrade#setGrade(java.lang.String)
	 */
	@Override
	public void setGrade(final String p_Grade)
	{
		m_Grade = p_Grade;
	}

	/**
	 * An array with lastname, firstname, grade.
	 * 
	 * @return
	 */
	@Override
	public String[] toArray()
	{
		return new String[] { m_Lastname, m_Firstname, m_Grade };
	}
}
