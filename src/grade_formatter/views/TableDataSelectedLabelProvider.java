package grade_formatter.views;

import grade_formatter.Activator;
import grade_formatter.models.TableData;

import org.eclipse.jface.viewers.ColumnLabelProvider;
import org.eclipse.swt.graphics.Color;
import org.eclipse.swt.graphics.Image;

/**
 * Shows the {@link TableData#isSelected()} state via an image for a
 * {@link TableData}.
 * 
 * @author mckelvym
 * 
 */
public class TableDataSelectedLabelProvider extends ColumnLabelProvider
{
	protected Image	m_CheckedImage;
	protected Image	m_UncheckedImage;

	public TableDataSelectedLabelProvider()
	{
		m_CheckedImage = Activator.ICON_CHECKED.createImage();
		m_UncheckedImage = Activator.ICON_UNCHECKED.createImage();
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