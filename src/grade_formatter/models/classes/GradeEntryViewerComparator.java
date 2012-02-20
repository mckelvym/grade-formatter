package grade_formatter.models.classes;

import grade_formatter.models.interfaces.IGradeEntry;
import grade_formatter.models.interfaces.IViewerComparatorDynamic;

import java.util.Comparator;
import java.util.Hashtable;

import org.eclipse.jface.viewers.Viewer;
import org.eclipse.jface.viewers.ViewerComparator;
import org.eclipse.swt.SWT;

public class GradeEntryViewerComparator extends ViewerComparator implements
		IViewerComparatorDynamic
{
	protected String											m_PropertyIndex;
	protected static final int									DESCENDING	= 1;
	protected int												m_Direction	= DESCENDING;

	protected final Hashtable<String, Comparator<IGradeEntry>>	m_Comparators;

	public GradeEntryViewerComparator()
	{
		m_PropertyIndex = null;
		m_Direction = DESCENDING;
		m_Comparators = new Hashtable<String, Comparator<IGradeEntry>>();
	}

	@Override
	public int compare(final Viewer p_Viewer, final Object e1, final Object e2)
	{
		final IGradeEntry t1 = (IGradeEntry) e1;
		final IGradeEntry t2 = (IGradeEntry) e2;

		int rc = 0;

		if (m_PropertyIndex != null
				&& m_Comparators.containsKey(m_PropertyIndex))
		{
			rc = m_Comparators.get(m_PropertyIndex).compare(t1, t2);
		}

		// If descending order, flip the direction
		if (m_Direction == DESCENDING)
		{
			rc = -rc;
		}
		return rc;
	}

	/*
	 * (non-Javadoc)
	 * @see grade_formatter.models.IViewerComparatorSettable#getComparators()
	 */
	@Override
	public Hashtable<String, Comparator<IGradeEntry>> getComparators()
	{
		return m_Comparators;
	}

	@Override
	public int getDirection()
	{
		return m_Direction == 1 ? SWT.DOWN : SWT.UP;
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.models.IViewerComparatorSettable#setColumn(java.lang.
	 * String)
	 */
	@Override
	public void setColumn(final String p_ColumnName)
	{
		if (p_ColumnName.equals(m_PropertyIndex))
		{
			// Same column as last sort; toggle the direction
			m_Direction = 1 - m_Direction;
		}
		else
		{
			// New column; do an ascending sort
			m_PropertyIndex = p_ColumnName;
			m_Direction = DESCENDING;
		}
	}

}