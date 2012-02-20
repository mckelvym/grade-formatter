package grade_formatter.models.interfaces;

public interface IPerson extends Comparable<IPerson>
{

	@Override
	public abstract int compareTo(IPerson p_Person);

	/**
	 * @return the firstname
	 */
	public abstract String getFirstname();

	/**
	 * @return the m_FirstnameLower
	 */
	public abstract String getFirstnameLower();

	/**
	 * @return the lastname
	 */
	public abstract String getLastname();

	/**
	 * @return the m_LastnameLower
	 */
	public abstract String getLastnameLower();

	/**
	 * @param p_Firstname
	 *            the firstname to set
	 */
	public abstract void setFirstname(final String p_Firstname);

	/**
	 * @param p_Lastname
	 *            the lastname to set
	 */
	public abstract void setLastname(final String p_Lastname);

}