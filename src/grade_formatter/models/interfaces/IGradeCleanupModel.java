package grade_formatter.models.interfaces;

import grade_formatter.util.IEventThrower;

import java.util.List;

public interface IGradeCleanupModel extends IEventThrower
{

	public abstract List<IGradeEntry> getGradeEntries();

	/**
	 * @return the gradesFilePath
	 */
	public abstract String getGradesFilePath();

	/**
	 * @return the outputFilePath
	 */
	public abstract String getOutputFilePath();

	/**
	 * @return the rosterFilePath
	 */
	public abstract String getRosterFilePath();

	/**
	 * @return the searchEnabled
	 */
	public abstract Boolean getSearchEnabled();

	public abstract void setGradeEntries(List<IGradeEntry> p_GradeEntries);

	/**
	 * @param gradesFilePath
	 *            the gradesFilePath to set
	 */
	public abstract void setGradesFilePath(final String gradesFilePath);

	/**
	 * @param outputFilePath
	 *            the outputFilePath to set
	 */
	public abstract void setOutputFilePath(final String outputFilePath);

	/**
	 * @param rosterFilePath
	 *            the rosterFilePath to set
	 */
	public abstract void setRosterFilePath(final String rosterFilePath);

	/**
	 * @param searchEnabled
	 *            the searchEnabled to set
	 */
	public abstract void setSearchEnabled(Boolean searchEnabled);

}