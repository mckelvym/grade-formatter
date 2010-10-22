package grade_formatter.filters;

/**
 * Used to determine if columns in a CSV/MER file should be kept or discarded.
 * @author mckelvym *
 */
public abstract class ColumnFilter 
{
	/**
	 * Decide to keep or discard given column
	 * @param p_ColumnID
	 * @param p_ColumnName
	 * @return
	 */
	public abstract Boolean keepColumn(int p_ColumnID, String p_ColumnName);
}
