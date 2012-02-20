package grade_formatter.models.classes;

import grade_formatter.models.interfaces.IStudent;

public class Student extends Person implements IStudent
{
	protected String	m_Username;

	protected String	m_UsernameLower;

	/**
	 * Line is assumed to be length 3, with Lastname, Firstname, Username.
	 * 
	 * @param line
	 * @throws Exception
	 */
	public Student(final String line[]) throws Exception
	{
		this(line[0], line[1], line[2]);
	}

	public Student(final String p_Lastname, final String p_Firstname,
			final String p_Username)
	{
		super(p_Lastname, p_Firstname);
		m_Username = p_Username.trim();

		m_UsernameLower = m_Username.toLowerCase();
	}

	/*
	 * (non-Javadoc)
	 * @see grade_formatter.models.classes.IStudent#getUsername()
	 */
	@Override
	public String getUsername()
	{
		return m_Username;
	}

	/*
	 * (non-Javadoc)
	 * @see grade_formatter.models.classes.IStudent#getUsernameLower()
	 */
	@Override
	public String getUsernameLower()
	{
		return m_UsernameLower;
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.models.classes.IStudent#setUsername(java.lang.String)
	 */
	@Override
	public void setUsername(final String p_Username)
	{
		m_Username = p_Username.trim();
		m_UsernameLower = m_Username.toLowerCase();
	}

	/**
	 * An array with lastname, firstname, username.
	 * 
	 * @return
	 */
	@Override
	public String[] toArray()
	{
		return new String[] { m_Lastname, m_Firstname, m_Username };
	}
}
