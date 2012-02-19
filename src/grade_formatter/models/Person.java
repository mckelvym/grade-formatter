package grade_formatter.models;

public class Person
{
	public String	m_Firstname;
	public String	m_Lastname;
	public String	m_Username;

	public Person()
	{
		this("", "", "");
	}

	/**
	 * Line is assumed to be length 3, with Lastname, Firstname, Username.
	 * 
	 * @param line
	 * @throws Exception
	 */
	public Person(final String line[]) throws Exception
	{
		this(line[0], line[1], line[2]);
	}

	public Person(final String p_Lastname, final String p_Firstname,
			final String p_Username)
	{
		m_Firstname = p_Firstname.trim();
		m_Lastname = p_Lastname.trim();
		m_Username = p_Username.trim();
	}

	/**
	 * @return the firstname
	 */
	public String getFirstname()
	{
		return m_Firstname;
	}

	/**
	 * @return the lastname
	 */
	public String getLastname()
	{
		return m_Lastname;
	}

	/**
	 * @return the username
	 */
	public String getUsername()
	{
		return m_Username;
	}

	/**
	 * @param firstname
	 *            the firstname to set
	 */
	public void setFirstname(final String firstname)
	{
		m_Firstname = firstname;
	}

	/**
	 * @param lastname
	 *            the lastname to set
	 */
	public void setLastname(final String lastname)
	{
		m_Lastname = lastname;
	}

	/**
	 * @param username
	 *            the username to set
	 */
	public void setUsername(final String username)
	{
		m_Username = username;
	}

	public String[] toArray()
	{
		return new String[] { m_Lastname, m_Firstname, m_Username };
	}
}
