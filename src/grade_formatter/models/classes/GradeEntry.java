/**
 * 
 */
package grade_formatter.models.classes;

import grade_formatter.models.interfaces.IGrade;
import grade_formatter.models.interfaces.IGradeEntry;
import grade_formatter.models.interfaces.IStudent;

/**
 * @author mark
 * 
 */
public class GradeEntry extends Person implements IGradeEntry
{
	protected Boolean		m_IsSelected;

	protected String		m_Username;

	protected String		m_UsernameLower;

	protected String		m_Grade;

	protected Confidence	m_Confidence;

	public GradeEntry(final IGrade p_FromGrade, final Boolean p_Selected)
	{
		super(p_FromGrade);
		m_Username = "";
		m_UsernameLower = "";
		m_IsSelected = p_Selected;
		m_Grade = p_FromGrade.getGrade();
		m_Confidence = Confidence.IGNORE;
	}

	/**
	 * 
	 */
	public GradeEntry(final IStudent p_FromStudent, final String p_Grade,
			final Boolean p_Selected)
	{
		super(p_FromStudent);
		m_Username = p_FromStudent.getUsername();
		m_UsernameLower = p_FromStudent.getUsernameLower();
		m_IsSelected = p_Selected;
		m_Grade = p_Grade;
		m_Confidence = Confidence.IGNORE;
	}

	@Override
	public Confidence getConfidence()
	{
		return m_Confidence;
	}

	/**
	 * @return the grade
	 */
	@Override
	public String getGrade()
	{
		return m_Grade;
	}

	@Override
	public String getUsername()
	{
		return m_Username;

	}

	@Override
	public String getUsernameLower()
	{
		return m_UsernameLower;
	}

	/*
	 * (non-Javadoc)
	 * @see grade_formatter.models.classes.IGradeEntry#isSelected()
	 */
	@Override
	public Boolean isSelected()
	{
		return m_IsSelected;
	}

	@Override
	public void setConfidence(final Confidence p_Confidence)
	{
		m_Confidence = p_Confidence;
	}

	/**
	 * @param grade
	 *            the grade to set
	 */
	@Override
	public void setGrade(final String grade)
	{
		this.m_Grade = grade;
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.models.classes.IGradeEntry#setSelected(java.lang.Boolean)
	 */
	@Override
	public void setSelected(final Boolean selected)
	{
		this.m_IsSelected = selected;
	}

	@Override
	public void setUsername(final String p_Username)
	{
		m_Username = p_Username.trim();
		m_UsernameLower = m_Username.toLowerCase();
	}

	/*
	 * (non-Javadoc)
	 * @see grade_formatter.models.classes.IGradeEntry#toArray()
	 */
	@Override
	public String[] toArray()
	{
		return new String[] { m_Lastname, m_Firstname, m_Username, m_Grade };
	}
}
