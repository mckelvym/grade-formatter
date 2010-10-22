package grade_formatter.models;

import grade_formatter.filters.CellFormatter;
import grade_formatter.filters.ColumnFilter;
import grade_formatter.filters.RowFilter;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVReader;

public class CSVGradeReader implements IAbstractReader
{
	private String				colNames[];
	private List<Integer>		colsToSkip;
	private int					lineNum;
	private final Logger		log	= Logger.getLogger(CSVGradeReader.class
											.toString());
	private List<CellFormatter>	m_CellFormatters;
	private List<ColumnFilter>	m_ColumnFilters;
	protected String			m_FilePath;
	private CSVReader			m_Reader;
	private List<RowFilter>		m_RowFilters;

	public CSVGradeReader()
	{
	}

	public static List<CellFormatter> createCellFormatters()
	{
		final List<CellFormatter> m_Formatters = new ArrayList<CellFormatter>();
		return m_Formatters;
	}

	public static List<ColumnFilter> createColumnFilters()
	{
		final List<ColumnFilter> m_ColFilters = new ArrayList<ColumnFilter>();

		// Column filters
		m_ColFilters.add(new ColumnFilter()
		{
			@Override
			public Boolean keepColumn(final int p_ColumnID,
					final String p_ColumnName)
			{
				return !(p_ColumnName.equals("courseid") || 
						p_ColumnName.equals("initial") ||
						p_ColumnName.equals("student_id") ||
						p_ColumnName.equals("code"));
			}
		});

		return m_ColFilters;
	}

	public static List<RowFilter> createRowFilters()
	{
		final List<RowFilter> m_RowFilters = new ArrayList<RowFilter>();

		m_RowFilters.add(new RowFilter()
		{
			@Override
			public Boolean keepRow(final int p_RowID,
					final String[] p_ColNames, final String[] p_Cells)
			{
				return true;
			}
		});

		return m_RowFilters;
	}

	
	@Override
	public void close()
	{
		try
		{
			m_Reader.close();
		}
		catch (final IOException e)
		{
			e.printStackTrace();
		}
	}

	private List<Integer> determineExcludedColumns(
			final List<ColumnFilter> p_Filters, final String p_ColumnNames[])
	{
		final List<Integer> colsToSkip = new ArrayList<Integer>();

		for (int i = 0; i < p_ColumnNames.length; i++)
		{

			if (!keepColumn(i, p_ColumnNames[i]))
			{
				colsToSkip.add(i);
			}
		}

		return colsToSkip;
	}

	private String[] excludeColumns(final List<Integer> p_ColumnsToExclude,
			final String p_Row[])
	{
		int newRowIndex = 0;
		final String newRow[] = new String[p_Row.length
				- p_ColumnsToExclude.size()];

		for (Integer i = 0; i < p_Row.length; i++)
		{
			if (!p_ColumnsToExclude.contains(i))
			{
				newRow[newRowIndex++] = p_Row[i];
			}
		}

		return newRow;
	}

	private String[] formatCells(final int p_Row, final String p_ColNames[],
			final String p_Cells[])
	{
		for (final CellFormatter f : m_CellFormatters)
		{
			for (int i = 0; i < p_Cells.length; i++)
			{
				if (f.willFormatCellInColumn(p_Row, i, p_ColNames[i],
						p_Cells[i]))
				{
					final String newText = f.format(p_Row, i, p_ColNames[i],
							p_Cells[i]);
					if (p_Cells[i].equals(newText))
					{
						continue;
					}
					log.debug("[" + p_ColNames[i] + "] '" + p_Cells[i]
							+ "' -> '" + newText + "'");
					p_Cells[i] = newText;
				}
			}
		}
		return p_Cells;
	}

	private Boolean keepColumn(final int p_Col, final String p_ColumnName)
	{
		for (final ColumnFilter f : m_ColumnFilters)
		{
			if (!f.keepColumn(p_Col, p_ColumnName))
			{
				return false;
			}
		}
		return true;
	}

	private Boolean keepRow(final int p_Row, final String p_ColNames[],
			final String p_Cells[])
	{
		for (final RowFilter f : m_RowFilters)
		{
			if (!f.keepRow(p_Row, p_ColNames, p_Cells))
			{
				return false;
			}
		}
		return true;
	}

	@Override
	public void open(final String fileName) throws FileNotFoundException
	{
		m_Reader = new CSVReader(new FileReader(fileName));

		m_CellFormatters = createCellFormatters();
		m_RowFilters = createRowFilters();
		m_ColumnFilters = createColumnFilters();

		lineNum = 0;
		colNames = null;
		colsToSkip = null;
	}

	@Override
	public String readLine() throws IOException
	{
		String str = "";
		String line[] = m_Reader.readNext();

		if (line == null)
		{
			return null;
		}

		// clean up nonprinting characters
		for (int i = 0; i < line.length; i++)
		{
			final char c = 11;
			line[i] = line[i].replace(new String(new char[] { c }), new String(
					"\\r\\n"));
		}

		if (lineNum == 0)
		{
			colNames = line;
			colsToSkip = determineExcludedColumns(m_ColumnFilters, colNames);
			line = m_Reader.readNext();
			lineNum++;
			if (line == null)
			{
				return null;
			}
		}
		
			while (!keepRow(lineNum, colNames, line))
			{
				logLine("Discarding row: ", line);
				line = m_Reader.readNext();
				lineNum++;
				if (line == null)
				{
					return null;
				}
			}
			line = formatCells(lineNum, colNames, line);
		
		lineNum++;
		line = excludeColumns(colsToSkip, line);

		for (final String s : line)
		{
			if (str.isEmpty())
			{
				str = s;
			}
			else
			{
				str += " " + s;
			}
		}
		
//		logLine("Read: ", line);
		
		return str;
	}

	public void setCellFormatters(final List<CellFormatter> p_Formatters)
	{
		m_CellFormatters = p_Formatters;
	}

	public void setColumnFilters(final List<ColumnFilter> p_Filters)
	{
		m_ColumnFilters = p_Filters;
	}

	public void setRowFilters(final List<RowFilter> p_Filters)
	{
		m_RowFilters = p_Filters;
	}
	
	private void logLine(String p_Message, String[] p_Line){
		String line = "";
		for (String s : p_Line)
		{
			if (line.isEmpty())
				line = s;
			else
				line += " " + s;
		}
		log.debug(p_Message + line);
	}
}
