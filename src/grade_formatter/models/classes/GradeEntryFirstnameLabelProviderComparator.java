package grade_formatter.models.classes;

import grade_formatter.models.interfaces.IGradeEntry;

/**
 * Shows the {@link Student#getFirstname()} for a {@link IGradeEntry}.
 * 
 * @author mckelvym
 * 
 */
public class GradeEntryFirstnameLabelProviderComparator extends
		ColumnLabelProviderAndComparator<IGradeEntry>
{
	@Override
	public int compare(final IGradeEntry o1, final IGradeEntry o2)
	{
		return o1.getFirstnameLower().compareTo(o2.getFirstnameLower());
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
			return data.getFirstname();
		}
		return super.getText(p_Element);
	}

}