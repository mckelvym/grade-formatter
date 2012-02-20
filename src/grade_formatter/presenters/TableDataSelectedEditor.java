package grade_formatter.presenters;

import grade_formatter.models.classes.TableData;

import org.eclipse.jface.viewers.CellEditor;
import org.eclipse.jface.viewers.CheckboxCellEditor;
import org.eclipse.jface.viewers.EditingSupport;
import org.eclipse.jface.viewers.TableViewer;

/**
 * Allows the user to edit/set the field {@link TableData#setSelected(Boolean)}
 * for a {@link TableData}.
 * 
 * @author mckelvym
 * 
 */
public class TableDataSelectedEditor extends EditingSupport
{
	protected TableViewer	m_Viewer;

	/**
	 * @param p_Viewer
	 * @param p_Counter
	 */
	public TableDataSelectedEditor(final TableViewer p_Viewer)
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
		return new CheckboxCellEditor(m_Viewer.getTable());
	}

	/*
	 * (non-Javadoc)
	 * @see org.eclipse.jface.viewers.EditingSupport#getValue(java.lang.Object)
	 */
	@Override
	protected Object getValue(final Object p_Element)
	{
		if (p_Element instanceof TableData)
		{
			final TableData data = (TableData) p_Element;
			return data.isSelected();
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
		final Boolean selected = Boolean.parseBoolean(p_Value.toString());
		if (p_Element instanceof TableData)
		{
			final TableData data = (TableData) p_Element;
			data.setSelected(selected);
		}
		m_Viewer.refresh();
	}
}