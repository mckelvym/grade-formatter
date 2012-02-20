/**
 * 
 */
package grade_formatter.models.classes;

import org.apache.commons.lang.ArrayUtils;

/**
 * @author mark
 * 
 */
public class TableData
{
	protected Boolean	m_IsSelected;

	protected Person	m_Person;

	protected String	m_Grade;

	/**
	 * 
	 */
	public TableData(final Person p_Person, final String p_Grade,
			final Boolean p_Selected)
	{
		m_Person = p_Person;
		m_IsSelected = p_Selected;
		m_Grade = p_Grade;
	}

	/**
	 * @return the grade
	 */
	public String getGrade()
	{
		return m_Grade;
	}

	/**
	 * @return the person
	 */
	public Person getPerson()
	{
		return m_Person;
	}

	/**
	 * @return the selected
	 */
	public Boolean isSelected()
	{
		return m_IsSelected;
	}

	/**
	 * @param grade
	 *            the grade to set
	 */
	public void setGrade(final String grade)
	{
		this.m_Grade = grade;
	}

	/**
	 * @param selected
	 *            the selected to set
	 */
	public void setSelected(final Boolean selected)
	{
		this.m_IsSelected = selected;
	}

	public String[] toArray()
	{

		final String[] person = m_Person.toArray();
		return (String[]) ArrayUtils.add(person, m_Grade);
	}
}
