package grade_formatter.models.interfaces;

public interface IGrade extends IPerson
{

	/**
	 * @return the m_Grade
	 */
	public abstract String getGrade();

	/**
	 * @param p_Grade
	 *            the m_Grade to set
	 */
	public abstract void setGrade(String p_Grade);

}