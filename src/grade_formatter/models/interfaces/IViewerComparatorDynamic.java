package grade_formatter.models.interfaces;

import java.util.Comparator;
import java.util.Hashtable;

import org.eclipse.swt.SWT;

public interface IViewerComparatorDynamic
{

	/**
	 * @return the m_Comparators
	 */
	public abstract Hashtable<String, Comparator<IGradeEntry>> getComparators();

	/**
	 * 
	 * @return {@link SWT#UP} or {@link SWT#DOWN}.
	 */
	public abstract int getDirection();

	public abstract void setColumn(String p_ColumnName);

}