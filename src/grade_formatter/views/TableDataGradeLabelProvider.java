package grade_formatter.views;

import grade_formatter.models.TableData;

import org.eclipse.jface.viewers.ColumnLabelProvider;

/**
 * Shows the {@link TableData#getGrade()} for a {@link TableData}.
 * 
 * @author mckelvym
 * 
 */
public class TableDataGradeLabelProvider extends ColumnLabelProvider
{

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