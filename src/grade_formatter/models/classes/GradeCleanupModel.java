package grade_formatter.models.classes;

import grade_formatter.models.interfaces.IGradeCleanupModel;

public class GradeCleanupModel implements IGradeCleanupModel
{
	protected String	m_RosterFilePath;
	protected String	m_GradesFilePath;
	protected String	m_OutputFilePath;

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

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.models.classes.IGradeCleanupModel#setGradesFilePath(java
	 * .lang.String)
	 */
	@Override
	public void setGradesFilePath(final String gradesFilePath)
	{
		this.m_GradesFilePath = gradesFilePath;
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.models.classes.IGradeCleanupModel#setOutputFilePath(java
	 * .lang.String)
	 */
	@Override
	public void setOutputFilePath(final String outputFilePath)
	{
		this.m_OutputFilePath = outputFilePath;
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.models.classes.IGradeCleanupModel#setRosterFilePath(java
	 * .lang.String)
	 */
	@Override
	public void setRosterFilePath(final String rosterFilePath)
	{
		this.m_RosterFilePath = rosterFilePath;
	}

}