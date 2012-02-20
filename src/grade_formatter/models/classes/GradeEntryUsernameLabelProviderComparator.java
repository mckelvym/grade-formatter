package grade_formatter.models.classes;

import grade_formatter.models.interfaces.IGradeEntry;

import org.eclipse.swt.graphics.Color;

/**
 * Shows the {@link Student#getUsername()} for a {@link IGradeEntry}.
 * 
 * @author mckelvym
 * 
 */
public class GradeEntryUsernameLabelProviderComparator extends
		ColumnLabelProviderAndComparator<IGradeEntry>
{

	@Override
	public int compare(final IGradeEntry o1, final IGradeEntry o2)
	{
		return o1.getUsernameLower().compareTo(o2.getUsernameLower());
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * org.eclipse.jface.viewers.ColumnLabelProvider#getBackground(java.lang
	 * .Object)
	 */
	@Override
	public Color getBackground(final Object p_Element)
	{
		if (p_Element instanceof IGradeEntry)
		{
		}
		return super.getBackground(p_Element);
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * org.eclipse.jface.viewers.ColumnLabelProvider#getText(java.lang.Object )
	 */
	@Override
	public String getText(final Object p_Element)
	{
		if (p_Element instanceof IGradeEntry)
		{
			final IGradeEntry data = (IGradeEntry) p_Element;
			return data.getUsername();
		}
		return super.getText(p_Element);
	}

}