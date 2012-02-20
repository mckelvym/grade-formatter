package grade_formatter.models.classes;

/**
 * Shows the {@link Person#getLastname()} for a {@link TableData}.
 * 
 * @author mckelvym
 * 
 */
public class TableDataLastnameLabelProviderComparator extends
		ColumnLabelProviderAndComparator<TableData>
{

	@Override
	public int compare(final TableData o1, final TableData o2)
	{
		return o1.getPerson().getLastnameLower()
				.compareTo(o2.getPerson().getLastnameLower());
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
			return data.getPerson().getLastname();
		}
		return super.getText(p_Element);
	}

}