package grade_formatter.models.interfaces;

public interface IGradeEntry extends IStudent, IGrade
{

	/**
	 * @return the selected
	 */
	public abstract Boolean isSelected();

	/**
	 * @param selected
	 *            the selected to set
	 */
	public abstract void setSelected(final Boolean selected);

	public abstract String[] toArray();

}