package grade_formatter.presenters;

import grade_formatter.models.classes.Student;
import grade_formatter.models.interfaces.IGradeEntry;

import org.eclipse.jface.viewers.CellEditor;
import org.eclipse.jface.viewers.EditingSupport;
import org.eclipse.jface.viewers.TableViewer;
import org.eclipse.jface.viewers.TextCellEditor;

/**
 * Allows the user to edit/set the field {@link Student#setLastname(String)} for
 * a {@link IGradeEntry}.
 * 
 * @author mckelvym
 * 
 */
public class GradeEntryLastnameEditor extends EditingSupport
{
	protected TableViewer	m_Viewer;

	/**
	 * @param p_Viewer
	 */
	public GradeEntryLastnameEditor(final TableViewer p_Viewer)
	{
		super(p_Viewer);
		m_Viewer = p_Viewer;
	}

	/*
	 * (non-Javadoc)
	 * @see org.eclipse.jface.viewers.EditingSupport#canEdit(java.lang.Object)
	 */
	@Override
	protected boolean canEdit(final Object p_Element)
	{
		return true;
	}

	/*
	 * (non-Javadoc)
	 * @see org.eclipse.jface.viewers.EditingSupport#getCellEditor(java.lang.
	 * Object)
	 */
	@Override
	protected CellEditor getCellEditor(final Object p_Element)
	{
		return new TextCellEditor(m_Viewer.getTable());
	}

	/*
	 * (non-Javadoc)
	 * @see org.eclipse.jface.viewers.EditingSupport#getValue(java.lang.Object)
	 */
	@Override
	protected Object getValue(final Object p_Element)
	{
		if (p_Element instanceof IGradeEntry)
		{
			final IGradeEntry data = (IGradeEntry) p_Element;
			return data.getLastname();
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * @see org.eclipse.jface.viewers.EditingSupport#setValue(java.lang.Object,
	 * java.lang.Object)
	 */
	@Override
	protected void setValue(final Object p_Element, final Object p_Value)
	{
		final String value = p_Value.toString();
		if (p_Element instanceof IGradeEntry)
		{
			final IGradeEntry data = (IGradeEntry) p_Element;
			data.setLastname(value);
		}
		m_Viewer.refresh();
	}

}