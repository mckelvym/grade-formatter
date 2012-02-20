package grade_formatter.models.interfaces;

public interface IGradeCleanupModel
{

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

}