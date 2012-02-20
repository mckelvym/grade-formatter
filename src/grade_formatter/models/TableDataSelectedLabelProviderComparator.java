package grade_formatter.models;

import grade_formatter.Activator;

import org.eclipse.swt.graphics.Color;
import org.eclipse.swt.graphics.Image;

/**
 * Shows the {@link TableData#isSelected()} state via an image for a
 * {@link TableData}.
 * 
 * @author mckelvym
 * 
 */
public class TableDataSelectedLabelProviderComparator extends
		ColumnLabelProviderAndComparator<TableData>
{
	protected Image	m_CheckedImage;
	protected Image	m_UncheckedImage;

	public TableDataSelectedLabelProviderComparator()
	{
		m_CheckedImage = Activator.ICON_CHECKED.createImage();
		m_UncheckedImage = Activator.ICON_UNCHECKED.createImage();
	}

	@Override
	public int compare(final TableData o1, final TableData o2)
	{
		return o1.isSelected().compareTo(o2.isSelected());
	}

	/*
	 * (non-Javadoc)
	 * @see org.eclipse.jface.viewers.ColumnLabelProvider#getBackground(java.
	 * lang.Object)
	 */
	@Override
	public Color getBackground(final Object p_Element)
	{
		// TODO Auto-generated method stub
		return super.getBackground(p_Element);
	}

	/*
	 * (non-Javadoc)
	 * @see org.eclipse.jface.viewers.ColumnLabelProvider#getImage(java.lang.
	 * Object)
	 */
	@Override
	public Image getImage(final Object p_Element)
	{
		if (p_Element instanceof TableData)
		{
			final TableData data = (TableData) p_Element;
			if (data.isSelected())
			{
				return m_CheckedImage;
			}
			return m_UncheckedImage;
		}
		return super.getImage(p_Element);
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
			return data.isSelected().toString();
		}
		return super.getText(p_Element);
	}

}