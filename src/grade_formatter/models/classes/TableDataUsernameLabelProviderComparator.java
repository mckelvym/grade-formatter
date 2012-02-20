package grade_formatter.models.classes;

import org.eclipse.swt.SWT;
import org.eclipse.swt.graphics.Color;

import com.swtdesigner.SWTResourceManager;

/**
 * Shows the {@link Person#getUsername()} for a {@link TableData}.
 * 
 * @author mckelvym
 * 
 */
public class TableDataUsernameLabelProviderComparator extends
		ColumnLabelProviderAndComparator<TableData>
{

	@Override
	public int compare(final TableData o1, final TableData o2)
	{
		return o1.getPerson().getUsernameLower()
				.compareTo(o2.getPerson().getUsernameLower());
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
		if (p_Element instanceof TableData)
		{
			final TableData data = (TableData) p_Element;
			if (data.getPerson().getUsername().isEmpty())
			{
				return SWTResourceManager
						.getColor(SWT.COLOR_TITLE_INACTIVE_BACKGROUND_GRADIENT);
			}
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
		if (p_Element instanceof TableData)
		{
			final TableData data = (TableData) p_Element;
			return data.getPerson().getUsername();
		}
		return super.getText(p_Element);
	}

}