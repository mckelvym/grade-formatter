package grade_formatter.models.classes;

import grade_formatter.models.interfaces.IPerson;

public class Person implements IPerson
{
	protected String	m_Firstname;
	protected String	m_Lastname;

	protected String	m_FirstnameLower;
	protected String	m_LastnameLower;

	protected Person(final IPerson p_Person)
	{
		this(p_Person.getLastname(), p_Person.getFirstname());
	}

	/**
	 * Line is assumed to be length 2, with Lastname, Firstname
	 * 
	 * @param line
	 * @throws Exception
	 */
	public Person(final String line[]) throws Exception
	{
		this(line[0], line[1]);
	}

	public Person(final String p_Lastname, final String p_Firstname)
	{
		m_Firstname = p_Firstname.trim();
		m_Lastname = p_Lastname.trim();

		m_FirstnameLower = m_Firstname.toLowerCase();
		m_LastnameLower = m_Lastname.toLowerCase();
	}

	@Override
	public int compareTo(final IPerson p_Person)
	{
		int c = m_LastnameLower.compareTo(p_Person.getLastnameLower());
		if (c == 0)
		{
			c = m_FirstnameLower.compareTo(p_Person.getFirstnameLower());
		}
		return c;
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(final Object obj)
	{
		if (obj instanceof Person)
		{
			return compareTo((Person) obj) == 0;
		}
		return super.equals(obj);
	}

	/*
	 * (non-Javadoc)
	 * @see grade_formatter.models.classes.IPerson#getFirstname()
	 */
	@Override
	public String getFirstname()
	{
		return m_Firstname;
	}

	/*
	 * (non-Javadoc)
	 * @see grade_formatter.models.classes.IPerson#getFirstnameLower()
	 */
	@Override
	public String getFirstnameLower()
	{
		return m_FirstnameLower;
	}

	/*
	 * (non-Javadoc)
	 * @see grade_formatter.models.classes.IPerson#getLastname()
	 */
	@Override
	public String getLastname()
	{
		return m_Lastname;
	}

	/*
	 * (non-Javadoc)
	 * @see grade_formatter.models.classes.IPerson#getLastnameLower()
	 */
	@Override
	public String getLastnameLower()
	{
		return m_LastnameLower;
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.models.classes.IPerson#setFirstname(java.lang.String)
	 */
	@Override
	public void setFirstname(final String p_Firstname)
	{
		m_Firstname = p_Firstname.trim();
		m_FirstnameLower = m_Firstname.toLowerCase();
	}

	/*
	 * (non-Javadoc)
	 * @see grade_formatter.models.classes.IPerson#setLastname(java.lang.String)
	 */
	@Override
	public void setLastname(final String p_Lastname)
	{
		m_Lastname = p_Lastname.trim();
		m_LastnameLower = m_Lastname.toLowerCase();
	}

	/**
	 * An array with lastname, firstname.
	 * 
	 * @return
	 */
	public String[] toArray()
	{
		return new String[] { m_Lastname, m_Firstname };
	}
}