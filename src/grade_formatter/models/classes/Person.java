package grade_formatter.models.classes;

public class Person
{
	protected String	m_Firstname;
	protected String	m_Lastname;
	protected String	m_Username;

	protected String	m_FirstnameLower;
	protected String	m_LastnameLower;
	protected String	m_UsernameLower;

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

		m_FirstnameLower = m_Firstname.toLowerCase();
		m_LastnameLower = m_Lastname.toLowerCase();
		m_UsernameLower = m_Username.toLowerCase();
	}

	/**
	 * @return the firstname
	 */
	public String getFirstname()
	{
		return m_Firstname;
	}

	/**
	 * @return the m_FirstnameLower
	 */
	public String getFirstnameLower()
	{
		return m_FirstnameLower;
	}

	/**
	 * @return the lastname
	 */
	public String getLastname()
	{
		return m_Lastname;
	}

	/**
	 * @return the m_LastnameLower
	 */
	public String getLastnameLower()
	{
		return m_LastnameLower;
	}

	/**
	 * @return the username
	 */
	public String getUsername()
	{
		return m_Username;
	}

	/**
	 * @return the m_UsernameLower
	 */
	public String getUsernameLower()
	{
		return m_UsernameLower;
	}

	/**
	 * @param p_Firstname
	 *            the firstname to set
	 */
	public void setFirstname(final String p_Firstname)
	{
		m_Firstname = p_Firstname.trim();
		m_FirstnameLower = m_Firstname.toLowerCase();
	}

	/**
	 * @param p_Lastname
	 *            the lastname to set
	 */
	public void setLastname(final String p_Lastname)
	{
		m_Lastname = p_Lastname.trim();
		m_LastnameLower = m_Lastname.toLowerCase();
	}

	/**
	 * @param p_Username
	 *            the username to set
	 */
	public void setUsername(final String p_Username)
	{
		m_Username = p_Username.trim();
		m_UsernameLower = m_Username.toLowerCase();
	}

	public String[] toArray()
	{
		return new String[] { m_Lastname, m_Firstname, m_Username };
	}
}
