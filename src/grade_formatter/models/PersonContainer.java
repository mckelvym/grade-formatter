package grade_formatter.models;

import grade_formatter.util.Message;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import au.com.bytecode.opencsv.CSVReader;

public class PersonContainer
{
	private Integer								m_ID;
	private final Hashtable<String, Integer>	m_LastnameFirstnameToPerson;
	private final List<String>					m_LastnameFlagList;
	private final Hashtable<String, Integer>	m_LastnameToPerson;
	private final Hashtable<Integer, Person>	m_People;
	private CSVReader							m_Reader;
	private final Hashtable<String, Integer>	m_UsernameToPerson;

	public PersonContainer()
	{
		m_LastnameToPerson = new Hashtable<String, Integer>();
		m_LastnameFirstnameToPerson = new Hashtable<String, Integer>();
		m_UsernameToPerson = new Hashtable<String, Integer>();
		m_People = new Hashtable<Integer, Person>();
		m_LastnameFlagList = new ArrayList<String>();
		m_ID = 0;
	}

	private void addPerson(final Person person, final int id)
	{
		m_People.put(id, person);
		if (m_LastnameToPerson.containsKey(person.getLastname()))
		{
			m_LastnameFlagList.add(person.getLastname());
			m_LastnameToPerson.remove(person.getLastname());
		}
		else if (!m_LastnameFlagList.contains(person.getLastname()))
		{
			m_LastnameToPerson.put(person.getLastname(), id);
		}
		m_LastnameFirstnameToPerson.put(
				person.getLastname() + person.getFirstname(), id);
		m_UsernameToPerson.put(person.getUsername(), id);
	}

	public boolean containsPerson(final String lastName)
	{
		return m_LastnameToPerson.containsKey(lastName);
	}

	public boolean containsPerson(final String lastName, final String firstName)
	{
		return m_LastnameFirstnameToPerson.containsKey(lastName + firstName);
	}

	public Person getPerson(final String lastName)
	{
		return m_People.get(m_LastnameToPerson.get(lastName));
	}

	public Person getPerson(final String lastName, final String firstName)
	{
		return m_People.get(m_LastnameFirstnameToPerson.get(lastName
				+ firstName));
	}

	public List<Person> getRemaining()
	{
		final List<Person> list = new ArrayList<Person>();

		for (final Person p : m_People.values())
		{
			list.add(p);
		}

		return list;
	}

	public void open(final String fileName) throws IOException
	{
		m_Reader = new CSVReader(new FileReader(fileName));
		String line[];

		while ((line = m_Reader.readNext()) != null)
		{
			if (line.length != 3)
			{
				Message.setError("Error reading file. Some lines do not contain correct amount of columns.");
				return;
			}

			addPerson(new Person(line), m_ID);
			m_ID++;
		}
	}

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
			final Person person = m_People.get(id);
			m_UsernameToPerson.remove(person.getUsername());
			m_LastnameFirstnameToPerson.remove(person.getLastname()
					+ person.getFirstname());
			m_LastnameToPerson.remove(person.getLastname());
			m_People.remove(id);
		}
	}
}
