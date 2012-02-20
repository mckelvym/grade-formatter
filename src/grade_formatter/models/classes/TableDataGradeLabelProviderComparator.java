package grade_formatter.models.classes;

/**
 * Shows the {@link TableData#getGrade()} for a {@link TableData}.
 * 
 * @author mckelvym
 * 
 */
public class TableDataGradeLabelProviderComparator extends
		ColumnLabelProviderAndComparator<TableData>
{
	@Override
	public int compare(final TableData o1, final TableData o2)
	{
		return o1.getGrade().compareTo(o2.getGrade());
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * org.eclipse.jface.viewers.ColumnLabelProvider#getText(java.lang.Object )
	 */
	@Override
	public String getText(final Object p_Element)
	{
		if (p_Element instanceof TableData)
		{
			final TableData data = (TableData) p_Element;
			return data.getGrade();
		}
		return super.getText(p_Element);
	}

}