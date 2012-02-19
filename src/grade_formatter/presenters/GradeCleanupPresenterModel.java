/**
 * 
 */
package grade_formatter.presenters;

import grade_formatter.models.Person;
import grade_formatter.models.PersonCollection;
import grade_formatter.models.TableData;
import grade_formatter.util.ViewUtil;
import grade_formatter.views.GradeCleanupView;
import grade_formatter.views.IGradeCleanupView;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.log4j.Logger;
import org.eclipse.swt.SWT;
import org.eclipse.swt.widgets.FileDialog;

import au.com.bytecode.opencsv.CSVReader;
import au.com.bytecode.opencsv.CSVWriter;

/**
 * @author mark
 * 
 */
public class GradeCleanupPresenterModel implements PropertyChangeListener
{
	private static final Logger		log								= Logger.getLogger(GradeCleanupPresenterModel.class);

	protected GradeCleanupView		m_View;
	public static final String[]	OUTPUT_FILE_NAMES				= new String[] { "CSV File (*.csv)" };
	public static final String[]	OUTPUT_FILE_EXTENSIONS			= new String[] { "*.csv" };
	public static final String[]	INPUT_ROSTER_FILE_NAMES			= new String[] { "CSV File (*.csv)" };
	public static final String[]	INPUT_ROSTER_FILE_EXTENSIONS	= new String[] { "*.csv" };
	public static final String[]	INPUT_GRADE_FILE_NAMES			= new String[] {
			"CSV File (*.csv)", "Text File (*.txt)"				};

	public static final String[]	INPUT_GRADE_FILE_EXTENSIONS		= new String[] {
			"*.csv", "*.txt"										};														;

	protected PersonCollection		m_Users;
	protected List<TableData>		m_Data;

	/**
	 * 
	 */
	public GradeCleanupPresenterModel(final GradeCleanupView p_View)
	{
		m_View = p_View;
		m_Data = new ArrayList<TableData>();
		m_Users = new PersonCollection();
		m_View.addPropertyChangeListener(this);
	}

	protected void loadGrades(final String p_GradesFile) throws Exception
	{
		m_View.setInput(null);

		final CSVReader reader = new CSVReader(new FileReader(p_GradesFile));

		String[] line;
		try
		{
			while ((line = reader.readNext()) != null)
			{

				// TODO
				if (line.length != 3)
				{
					final StringBuilder sb = new StringBuilder();
					for (final String item : line)
					{
						sb.append(item + ", ");
					}

					throw new Exception(
							"Expected 3 items on this line (last name, first name, grade), but got "
									+ line.length + ". Line reads: "
									+ sb.toString());
				}

				final String username = m_Users
						.getUsername(Arrays.asList(line));

				if (!username.isEmpty())
				{
					m_Users.remove(username);

					m_Data.add(new TableData(new Person(line[0], line[1],
							username), line[2], true));
				}
			}
			for (final Person p : m_Users.getContents())
			{
				m_Data.add(new TableData(p, "", false));
			}
		}
		finally
		{
			reader.close();
		}
	}

	// public Boolean match(final String[] line, final String p_Chars)
	// {
	//
	// for (final String col : line)
	// {
	// if (col.toLowerCase().indexOf(p_Chars.toLowerCase()) != -1)
	// {
	// return true;
	// }
	// }
	// return false;
	// }

	public Boolean match(final String[] line, final String p_Chars)
	{

		for (final String col : line)
		{
			if (col.toLowerCase().indexOf(p_Chars.toLowerCase()) != -1)
			{
				return true;
			}
		}
		return false;
	}

	@Override
	public void propertyChange(final PropertyChangeEvent evt)
	{
		final String name = evt.getPropertyName();

		if (IGradeCleanupView.Events.INPUT_ROSTER_FILE_CLICKED.toString()
				.equals(name))
		{
			final String filePath = m_View.showFilePrompt("Open Roster File",
					SWT.OPEN, INPUT_ROSTER_FILE_NAMES,
					INPUT_ROSTER_FILE_EXTENSIONS, null);
			if (filePath != null)
			{
				m_View.setRosterFile(filePath);
			}

		}
		else if (IGradeCleanupView.Events.INPUT_GRADE_FILE_CLICKED.toString()
				.equals(name))
		{
			final String filePath = m_View.showFilePrompt("Open Grade File",
					SWT.OPEN, INPUT_GRADE_FILE_NAMES,
					INPUT_GRADE_FILE_EXTENSIONS, null);
			if (filePath != null)
			{
				m_View.setGradeFile(filePath);
			}
		}
		else if (IGradeCleanupView.Events.LOAD_CLICKED.toString().equals(name))
		{
			final String gradeFile = m_View.getGradeFile();
			final String rosterFile = m_View.getRosterFile();

			if (gradeFile.isEmpty())
			{
				m_View.showErrorDialog("Grade file required.");
				return;
			}
			if (rosterFile.isEmpty())
			{
				m_View.showErrorDialog("Roster file required.");
				return;
			}

			m_Users = new PersonCollection();
			m_Data = new ArrayList<TableData>();

			try
			{
				m_Users.open(rosterFile);
			}
			catch (final Exception e)
			{
				log.error("Unable to open users file.", e);
				m_View.showErrorDialog("Unable to open users file: "
						+ e.getMessage());
				return;
			}

			m_View.setSearchEnabled(true);

			try
			{
				loadGrades(gradeFile);
			}
			catch (final Exception e)
			{
				log.error("Unable to load grades file.", e);
				m_View.showErrorDialog("Unable to load grades file: "
						+ e.getMessage());
				return;
			}
			m_View.setInput(m_Data);
		}
		else if (IGradeCleanupView.Events.SEARCH_TYPED.toString().equals(name))
		{
			// TODO
		}
		else if (IGradeCleanupView.Events.OUTPUT_FILE_CLICKED.toString()
				.equals(name))
		{
			final String filePath = m_View.showFilePrompt("Save as", SWT.SAVE,
					OUTPUT_FILE_NAMES, OUTPUT_FILE_NAMES, null);
			if (filePath != null)
			{
				try
				{
					saveCSV(filePath);
				}
				catch (final Exception e)
				{
					m_View.showErrorDialog("Unable to save file: "
							+ e.getMessage());
				}
			}
		}
	}

	// public void grepOutput(final List<String[]> p_Data,
	// final List<Boolean> p_Selections, final String p_Chars)
	// {
	// final UIJob job = new UIJob("Append output")
	// {
	// @Override
	// public IStatus runInUIThread(final IProgressMonitor monitor)
	// {
	// for (final GridItem item : m_OutputGrid.getItems())
	// {
	// item.dispose();
	// }
	// m_OutputGrid.layout(true, true);
	//
	// Integer y = 0;
	// for (final String[] line : p_Data)
	// {
	// if (match(line, p_Chars))
	// {
	// gridItem = new GridItem(m_OutputGrid, SWT.NONE);
	//
	// Integer x = 0;
	// // TODO CHECK line.length >= m_CheckColumn
	// for (Integer i = 0; i <= line.length; i++)
	// {
	// if (m_CheckColumn == i)
	// {
	// gridItem.setChecked(m_CheckColumn,
	// m_GridSelections.get(y));
	// gridItem.setData("check", y);
	// }
	// else
	// {
	// gridItem.setText(i, line[x]);
	// gridItem.setData(i.toString(), new Point(x, y));
	// x++;
	// }
	// }
	// }
	// y++;
	// }
	// return Status.OK_STATUS;
	// }
	// };
	// job.setPriority(Job.INTERACTIVE);
	// job.schedule();
	// }

	protected void saveCSV(final String p_Path) throws IOException
	{
		new File(p_Path).getParentFile().getAbsoluteFile().mkdir();
		new File(p_Path).createNewFile();

		final CSVWriter writer = new CSVWriter(new PrintWriter(p_Path));

		for (final TableData item : m_Data)
		{
			if (item.isSelected())
			{
				writer.writeNext(item.toArray());
			}
		}
		writer.close();
	}
}
