package grade_formatter.models.classes;

import grade_formatter.Activator;
import grade_formatter.models.interfaces.IGradeEntry;

import org.eclipse.swt.graphics.Color;
import org.eclipse.swt.graphics.Image;

/**
 * Shows the {@link Student#getUsername()} for a {@link IGradeEntry}.
 * 
 * @author mckelvym
 * 
 */
public class GradeEntryUsernameLabelProviderComparator extends
		ColumnLabelProviderAndComparator<IGradeEntry>
{
	protected Image	m_GoodImage;
	protected Image	m_OkImage;
	protected Image	m_BadImage;

	public GradeEntryUsernameLabelProviderComparator()
	{
		m_GoodImage = Activator.ICON_GOOD.createImage();
		m_OkImage = Activator.ICON_OK.createImage();
		m_BadImage = Activator.ICON_BAD.createImage();
	}

	// TODO Set image based on certainty.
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
	 * org.eclipse.jface.viewers.ColumnLabelProvider#getImage(java.lang.Object)
	 */
	@Override
	public Image getImage(final Object p_Element)
	{
		if (p_Element instanceof IGradeEntry)
		{
			final IGradeEntry data = (IGradeEntry) p_Element;
			switch (data.getConfidence())
			{
				case BAD:
					return m_BadImage;
				case OK:
					return m_OkImage;
				case GOOD:
					return m_GoodImage;
			}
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
			return data.getUsername();
		}
		return super.getText(p_Element);
	}

}