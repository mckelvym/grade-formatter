package grade_formatter.models.interfaces;

import grade_formatter.models.classes.TableData;

import java.util.Comparator;
import java.util.Hashtable;

import org.eclipse.swt.SWT;

public interface IViewerComparatorDynamic
{

	/**
	 * @return the m_Comparators
	 */
	public abstract Hashtable<String, Comparator<TableData>> getComparators();

	/**
	 * 
	 * @return {@link SWT#UP} or {@link SWT#DOWN}.
	 */
	public abstract int getDirection();

	public abstract void setColumn(String p_ColumnName);

}