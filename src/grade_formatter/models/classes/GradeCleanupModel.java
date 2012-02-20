package grade_formatter.models.classes;

import grade_formatter.models.interfaces.IGrade;
import grade_formatter.models.interfaces.IGradeCleanupModel;
import grade_formatter.models.interfaces.IGradeEntry;
import grade_formatter.models.interfaces.IStudent;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;

public class GradeCleanupModel implements IGradeCleanupModel
{
	protected final PropertyChangeSupport	m_PropertyChangeSupport;
	protected String						m_RosterFilePath;
	protected String						m_GradesFilePath;
	protected String						m_OutputFilePath;
	protected Boolean						m_SearchEnabled;
	protected List<IGrade>					m_Grades;
	protected List<IStudent>				m_Roster;
	protected List<IGradeEntry>				m_GradeEntries;

	public GradeCleanupModel()
	{
		m_PropertyChangeSupport = new PropertyChangeSupport(this);
		m_RosterFilePath = "";
		m_GradesFilePath = "";
		m_OutputFilePath = "";
		m_SearchEnabled = false;
		m_Grades = new ArrayList<IGrade>();
		m_Roster = new ArrayList<IStudent>();
		m_GradeEntries = new ArrayList<IGradeEntry>();
	}

	@Override
	public void addPropertyChangeListener(final PropertyChangeListener listener)
	{
		m_PropertyChangeSupport.addPropertyChangeListener(listener);
	}

	@Override
	public List<IGradeEntry> getGradeEntries()
	{
		return m_GradeEntries;
	}

	/**
	 * @return the grades
	 */
	@Override
	public List<IGrade> getGrades()
	{
		return m_Grades;
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.models.classes.IGradeCleanupModel#getGradesFilePath()
	 */
	@Override
	public String getGradesFilePath()
	{
		return m_GradesFilePath;
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.models.classes.IGradeCleanupModel#getOutputFilePath()
	 */
	@Override
	public String getOutputFilePath()
	{
		return m_OutputFilePath;
	}

	/**
	 * @return the people
	 */
	@Override
	public List<IStudent> getRoster()
	{
		return m_Roster;
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.models.classes.IGradeCleanupModel#getRosterFilePath()
	 */
	@Override
	public String getRosterFilePath()
	{
		return m_RosterFilePath;
	}

	@Override
	public Boolean getSearchEnabled()
	{
		return m_SearchEnabled;
	}

	@Override
	public void removePropertyChangeListener(
			final PropertyChangeListener listener)
	{
		m_PropertyChangeSupport.removePropertyChangeListener(listener);
	}

	/**
	 * Clears grades, roster, grade entries, and resets search enabled to false.
	 */
	public void reset()
	{
		m_Grades.clear();
		m_Roster.clear();
		m_GradeEntries.clear();
		m_SearchEnabled = false;
	}

	@Override
	public void setGradeEntries(final List<IGradeEntry> p_GradeEntries)
	{
		m_GradeEntries = p_GradeEntries;
	}

	/**
	 * @param p_Grades
	 *            the grades to set
	 */
	@Override
	public void setGrades(final List<IGrade> p_Grades)
	{
		m_Grades = p_Grades;
		m_GradeEntries.clear();
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.models.classes.IGradeCleanupModel#setGradesFilePath(java
	 * .lang.String)
	 */
	@Override
	public void setGradesFilePath(final String p_GradesFilePath)
	{
		m_GradesFilePath = p_GradesFilePath;
		reset();
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.models.classes.IGradeCleanupModel#setOutputFilePath(java
	 * .lang.String)
	 */
	@Override
	public void setOutputFilePath(final String p_OutputFilePath)
	{
		m_OutputFilePath = p_OutputFilePath;
	}

	/**
	 * @param p_Roster
	 *            the people to set
	 */
	@Override
	public void setRoster(final List<IStudent> p_Roster)
	{
		m_Roster = p_Roster;
		m_GradeEntries.clear();
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.models.classes.IGradeCleanupModel#setRosterFilePath(java
	 * .lang.String)
	 */
	@Override
	public void setRosterFilePath(final String p_RosterFilePath)
	{
		m_RosterFilePath = p_RosterFilePath;
		reset();
	}

	@Override
	public void setSearchEnabled(final Boolean p_SearchEnabled)
	{
		m_SearchEnabled = p_SearchEnabled;
	}

}