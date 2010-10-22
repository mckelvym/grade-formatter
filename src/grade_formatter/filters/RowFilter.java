package grade_formatter.filters;

/**
 * Used to determine if rows in a CSV/MER file should be kept or discarded.
 * @author mckelvym *
 */
public abstract class RowFilter 
{
	/**
	 * Send the column name information and the cell contents for a given row
	 * and decide to keep or throw away.
	 * @param p_RowID
	 * @param p_ColNames
	 * @param p_Cells
	 * @return True if the row should be kept in the output file.
	 */
	public abstract Boolean keepRow(
			int p_RowID, String p_ColNames[], String p_Cells[]);
}
