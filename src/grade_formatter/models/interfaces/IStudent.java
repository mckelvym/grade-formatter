package grade_formatter.models.interfaces;

public interface IStudent extends IPerson
{

	/**
	 * @return the username
	 */
	public abstract String getUsername();

	/**
	 * @return the m_UsernameLower
	 */
	public abstract String getUsernameLower();

	/**
	 * @param p_Username
	 *            the username to set
	 */
	public abstract void setUsername(final String p_Username);

}