package grade_formatter.models.classes;

import grade_formatter.Activator;
import grade_formatter.models.interfaces.IGradeEntry;

import org.eclipse.swt.graphics.Image;

/**
 * Shows the {@link GradeEntry#isSelected()} state via an image for a
 * {@link GradeEntry}.
 * 
 * @author mckelvym
 * 
 */
public class GradeEntrySelectedLabelProviderComparator extends
		ColumnLabelProviderAndComparator<IGradeEntry>
{
	protected Image	m_CheckedImage;
	protected Image	m_UncheckedImage;

	public GradeEntrySelectedLabelProviderComparator()
	{
		m_CheckedImage = Activator.ICON_CHECKED.createImage();
		m_UncheckedImage = Activator.ICON_UNCHECKED.createImage();
	}

	@Override
	public int compare(final IGradeEntry o1, final IGradeEntry o2)
	{
		return o1.isSelected().compareTo(o2.isSelected());
	}

	/*
	 * (non-Javadoc)
	 * @see org.eclipse.jface.viewers.ColumnLabelProvider#getImage(java.lang.
	 * Object)
	 */
	@Override
	public Image getImage(final Object p_Element)
	{
		if (p_Element instanceof IGradeEntry)
		{
			final IGradeEntry data = (IGradeEntry) p_Element;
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
		if (p_Element instanceof IGradeEntry)
		{
			final IGradeEntry data = (IGradeEntry) p_Element;
			return data.isSelected().toString();
		}
		return super.getText(p_Element);
	}

}