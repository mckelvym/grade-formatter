package grade_formatter.models;

public class Person
{
	public String	Firstname;
	public String	Lastname;
	public String	Username;

	public Person()
	{
	}

	/**
	 * Line is assumed to be length 3, with Lastname, Firstname, Username.
	 * 
	 * @param line
	 * @throws Exception
	 */
	public Person(final String line[]) throws Exception
	{
		if (line.length != 3)
		{
			throw new Exception("Line does not have exactly 3 columns.");
		}
		Lastname = line[0];
		Firstname = line[1];
		Username = line[2];
	}

	/**
	 * @return the firstname
	 */
	public String getFirstname()
	{
		return Firstname;
	}

	/**
	 * @return the lastname
	 */
	public String getLastname()
	{
		return Lastname;
	}

	/**
	 * @return the username
	 */
	public String getUsername()
	{
		return Username;
	}

	/**
	 * @param firstname
	 *            the firstname to set
	 */
	public void setFirstname(final String firstname)
	{
		Firstname = firstname;
	}

	/**
	 * @param lastname
	 *            the lastname to set
	 */
	public void setLastname(final String lastname)
	{
		Lastname = lastname;
	}

	/**
	 * @param username
	 *            the username to set
	 */
	public void setUsername(final String username)
	{
		Username = username;
	}

	public String[] toArray()
	{
		return new String[] { Lastname, Firstname, Username };
	}
}
