package grade_formatter.filters;

/**
 * Abstract class to format cell data from a CSV/MER file.
 * @author mckelvym
 */
public abstract class CellFormatter 
{
	/**
	 * This should be called before "format" to determine if the formatter
	 * will act on the given cell.
	 * @param p_RowID Current cell row
	 * @param p_ColID Current cell column
	 * @param p_ColName Current cell column name derived from first row in file.
	 * @param p_CellText Text contained in current cell
	 * @return True if the formatter might edit the contents of the cell, false otherwise.
	 */
	public abstract Boolean willFormatCellInColumn(
			int p_RowID, int p_ColID, String p_ColName, String p_CellText);
	/**
	 * Cell formatter may change the contents of the current cell, or return 
	 * current contents.
	 * @param p_RowID Current cell row
	 * @param p_ColID Current cell column
	 * @param p_ColName Current cell column name derived from first row in file.
	 * @param p_CellText Text contained in current cell
	 * @return New contents if changed, otherwise p_CellText
	 */
	public abstract String format(int p_RowID, int p_ColID, 
			String p_ColName, String p_CellText);	
}
