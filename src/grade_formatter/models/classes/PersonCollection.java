package grade_formatter.models.classes;

import grade_formatter.models.interfaces.IStudent;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import au.com.bytecode.opencsv.CSVReader;

public class PersonCollection
{
	/**
	 * Current person count
	 */
	private Integer								m_ID;
	/**
	 * Mapping from LastnameFirstname key to a person ID
	 */
	private final Hashtable<String, Integer>	m_LastnameFirstnameToPerson;
	/**
	 * Mapping from person ID key to a person
	 */
	private final Hashtable<Integer, Student>	m_People;
	/**
	 * Reader for CSV input
	 */
	private CSVReader							m_Reader;
	/**
	 * Mapping from username to person ID
	 */
	private final Hashtable<String, Integer>	m_UsernameToPerson;

	public PersonCollection()
	{
		m_LastnameFirstnameToPerson = new Hashtable<String, Integer>();
		m_UsernameToPerson = new Hashtable<String, Integer>();
		m_People = new Hashtable<Integer, Student>();
		m_ID = 0;
	}

	public void addPerson(final Student person)
	{
		addPerson(person, m_ID++);
	}

	/**
	 * Add a new person to various hashtables with the given ID
	 * 
	 * @param person
	 * @param id
	 */
	private void addPerson(final Student person, final int id)
	{
		if (person.getLastname().equals("Last Name")
				&& person.getFirstname().equals("First Name")
				&& person.getUsername().equals("Username"))
		{
			return;
		}

		m_People.put(id, person);
		m_LastnameFirstnameToPerson.put(
				person.getLastname() + person.getFirstname(), id);
		m_UsernameToPerson.put(person.getUsername(), id);
	}

	/**
	 * Check if a person matches in the hashtable for LastnameFirstname key.
	 * 
	 * @param lastName
	 * @param firstName
	 * @return
	 */
	public boolean containsPerson(final String lastName, final String firstName)
	{
		return m_LastnameFirstnameToPerson.containsKey(lastName + firstName);
	}

	/**
	 * Get the current contents of the container
	 * 
	 * @return
	 */
	public List<Student> getContents()
	{
		final List<Student> list = new ArrayList<Student>();

		for (final Student p : m_People.values())
		{
			list.add(p);
		}

		return list;
	}

	/**
	 * Fetch a person from the hashtable matching LastnameFirstname key.
	 * 
	 * @param lastName
	 * @param firstName
	 * @return
	 */
	public IStudent getPerson(final String lastName, final String firstName)
	{
		return m_People.get(m_LastnameFirstnameToPerson.get(lastName
				+ firstName));
	}

	/**
	 * Attempt to match a line containing lastname firstname to a username.
	 * Returns empty string if no match.
	 * 
	 * @param line
	 * @return
	 */
	public String getUsername(final List<String> line)
	{
		String prevColumn = "";

		for (String col : line)
		{
			col = col.split(",")[0];
			if (containsPerson(prevColumn, col))
			{
				return getPerson(prevColumn, col).getUsername();
			}

			prevColumn = col;
		}

		return "";
	}

	// /**
	// * Open a csv file containing rows of Lastname, Firstname, Username
	// *
	// * @param fileName
	// * @throws Exception
	// */
	// public void open(final String fileName) throws Exception
	// {
	// m_Reader = new CSVReader(new FileReader(fileName));
	// String line[];
	//
	// while ((line = m_Reader.readNext()) != null)
	// {
	// if (line.length != 3)
	// {
	// String tmp = "";
	// for (final String s : line)
	// {
	// if (tmp.isEmpty())
	// {
	// tmp = s;
	// }
	// else
	// {
	// tmp += " " + s;
	// }
	// }
	// throw new IOException(
	// "Number of columns in line is not 3. Line is: " + tmp);
	// }
	//
	// addPerson(new Person(line), m_ID);
	// m_ID++;
	// }
	// }

	public void remove(final String username)
	{
		if (m_UsernameToPerson.containsKey(username))
		{
			removePerson(m_UsernameToPerson.get(username));
		}
	}

	private void removePerson(final Integer id)
	{
		if (m_People.containsKey(id))
		{
			final Student person = m_People.get(id);
			m_UsernameToPerson.remove(person.getUsername());
			m_LastnameFirstnameToPerson.remove(person.getLastname()
					+ person.getFirstname());
			m_People.remove(id);
		}
	}
}
