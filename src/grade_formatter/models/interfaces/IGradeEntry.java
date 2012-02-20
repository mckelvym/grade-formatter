package grade_formatter.models.interfaces;

import grade_formatter.models.classes.Confidence;

public interface IGradeEntry extends IStudent, IGrade
{

	public abstract Confidence getConfidence();

	/**
	 * @return the selected
	 */
	public abstract Boolean isSelected();

	public abstract void setConfidence(Confidence p_Confidence);

	/**
	 * @param selected
	 *            the selected to set
	 */
	public abstract void setSelected(final Boolean selected);

	public abstract String[] toArray();

}