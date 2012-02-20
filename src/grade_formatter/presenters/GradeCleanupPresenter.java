/**
 * 
 */
package grade_formatter.presenters;

import grade_formatter.constants.IConstants;
import grade_formatter.models.classes.Grade;
import grade_formatter.models.classes.GradeEntry;
import grade_formatter.models.classes.PersonCollection;
import grade_formatter.models.classes.Student;
import grade_formatter.models.interfaces.IGrade;
import grade_formatter.models.interfaces.IGradeCleanupModel;
import grade_formatter.models.interfaces.IGradeEntry;
import grade_formatter.models.interfaces.IStudent;
import grade_formatter.views.IGradeCleanupView;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.log4j.Logger;
import org.eclipse.swt.SWT;

import au.com.bytecode.opencsv.CSVReader;
import au.com.bytecode.opencsv.CSVWriter;

/**
 * @author mark
 * 
 */
public class GradeCleanupPresenter implements PropertyChangeListener
{
	private static final Logger		log	= Logger.getLogger(GradeCleanupPresenter.class);
	protected IGradeCleanupView		m_View;
	protected IGradeCleanupModel	m_Model;
	protected PersonCollection		m_Roster;
	protected List<GradeEntry>		m_Data;

	/**
	 * 
	 */
	public GradeCleanupPresenter(
			final Class<? extends IGradeCleanupModel> p_ModelClass,
			final IGradeCleanupView p_View)
	{
		m_View = p_View;
		m_Data = new ArrayList<GradeEntry>();
		m_Roster = new PersonCollection();

		try
		{
			m_Model = p_ModelClass.newInstance();
		}
		catch (final Exception e)
		{
			log.error("Unable to create new model instance.", e);
			throw new RuntimeException(e);
		}
		m_Model.addPropertyChangeListener(this);
		m_View.addPropertyChangeListener(this);
	}

	protected void createGradeEntries()
	{
		final List<IGrade> grades = new ArrayList<IGrade>(m_Model.getGrades());
		final List<IStudent> roster = new ArrayList<IStudent>(
				m_Model.getRoster());
		final List<IGradeEntry> gradeEntries = m_Model.getGradeEntries();

		gradeEntries.clear();
		Collections.sort(grades);
		Collections.sort(roster);

		/**
		 * Regular matches
		 */
		{
			final List<IGrade> removeGrades = new ArrayList<IGrade>();
			for (final IGrade grade : grades)
			{
				final int index = roster.indexOf(grade);
				if (index >= 0)
				{
					gradeEntries.add(new GradeEntry(roster.get(index), grade
							.getGrade(), true));
					roster.remove(index);
					removeGrades.add(grade);
				}
			}
			grades.removeAll(removeGrades);
		}

		/**
		 * Unmatched grades, students
		 */
		{
			final List<IGradeEntry> addFrontGrades = new ArrayList<IGradeEntry>();
			for (final IGrade grade : grades)
			{
				addFrontGrades.add(new GradeEntry(grade, true));
			}
			log.info(addFrontGrades.size() + " unmatched grades.");
			for (final IStudent student : roster)
			{
				addFrontGrades.add(new GradeEntry(student, "", false));
			}
			Collections.sort(addFrontGrades);
			gradeEntries.addAll(0, addFrontGrades);
			log.info(addFrontGrades.size() + " unmatched total.");
		}

		m_Model.setGradeEntries(gradeEntries);
		m_Model.setSearchEnabled(true);
	}

	protected Boolean isValidFile(final String p_FilePath)
	{
		if (p_FilePath.isEmpty())
		{
			return false;
		}
		return new File(p_FilePath).isFile();
	}

	protected void loadData()
	{
		final List<IStudent> roster = new ArrayList<IStudent>();
		final List<IGrade> grades = new ArrayList<IGrade>();
		try
		{
			roster.addAll(loadRoster(m_Model.getRosterFilePath()));
		}
		catch (final Exception e)
		{
			log.error("Unable to open roster file.", e);
			m_View.showErrorDialog("Unable to open roster file: "
					+ e.getMessage());
			return;
		}

		try
		{
			grades.addAll(loadGrades(m_Model.getGradesFilePath()));
		}
		catch (final Exception e)
		{
			log.error("Unable to load grades file.", e);
			m_View.showErrorDialog("Unable to load grades file: "
					+ e.getMessage());
			return;
		}

		m_Model.setRoster(roster);
		m_Model.setGrades(grades);
	}

	protected List<Grade> loadGrades(final String p_GradesFile)
			throws Exception
	{
		final List<Grade> grades = new ArrayList<Grade>();
		final CSVReader reader = new CSVReader(new FileReader(p_GradesFile));

		String[] line;
		try
		{
			int lineNumber = 1;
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
									+ line.length + ". Line " + lineNumber
									+ " reads: " + sb.toString());
				}
				grades.add(new Grade(line));
				lineNumber++;
			}
		}
		finally
		{
			reader.close();
		}
		return grades;
	}

	protected List<Student> loadRoster(final String p_RosterFile)
			throws Exception
	{
		final List<Student> roster = new ArrayList<Student>();
		final CSVReader reader = new CSVReader(new FileReader(p_RosterFile));

		String[] line;
		try
		{
			int lineNumber = 1;
			while ((line = reader.readNext()) != null)
			{
				if (line.length != 3)
				{
					final StringBuilder sb = new StringBuilder();
					for (final String item : line)
					{
						sb.append(item + ", ");
					}

					throw new Exception(
							"Expected 3 items on this line (last name, first name, username), but got "
									+ line.length + ". Line " + lineNumber
									+ " reads: " + sb.toString());
				}

				roster.add(new Student(line));
				lineNumber++;
			}
		}
		finally
		{
			reader.close();
		}
		return roster;
	}

	@Override
	public void propertyChange(final PropertyChangeEvent evt)
	{
		final String name = evt.getPropertyName();

		if (IGradeCleanupView.Events.INPUT_ROSTER_FILE_CLICKED.toString()
				.equals(name))
		{
			final String filePath = m_View.showFilePrompt("Open Roster File",
					SWT.OPEN, IConstants.INPUT_ROSTER_FILE_NAMES,
					IConstants.INPUT_ROSTER_FILE_EXTENSIONS, null);
			if (filePath != null)
			{
				m_Model.setRosterFilePath(filePath);
				tryLoadData(false);
			}

		}
		else if (IGradeCleanupView.Events.INPUT_ROSTER_FILE_EDITED.toString()
				.equals(name))
		{
			m_Model.setRosterFilePath(m_View.getRosterFilePath());
			tryLoadData(false);
		}
		else if (IGradeCleanupView.Events.INPUT_GRADE_FILE_CLICKED.toString()
				.equals(name))
		{
			final String filePath = m_View.showFilePrompt("Open Grade File",
					SWT.OPEN, IConstants.INPUT_GRADE_FILE_NAMES,
					IConstants.INPUT_GRADE_FILE_EXTENSIONS, null);
			if (filePath != null)
			{
				m_Model.setGradesFilePath(filePath);
				tryLoadData(false);
			}
		}
		else if (IGradeCleanupView.Events.INPUT_GRADE_FILE_EDITED.toString()
				.equals(name))
		{
			m_Model.setGradesFilePath(m_View.getGradeFilePath());
			tryLoadData(false);
		}
		else if (IGradeCleanupView.Events.LOAD_CLICKED.toString().equals(name))
		{
			tryLoadData(true);
		}
		else if (IGradeCleanupView.Events.SAVE_CLICKED.toString().equals(name))
		{
			final String filePath = m_View.showFilePrompt("Save as", SWT.SAVE,
					IConstants.OUTPUT_FILE_NAMES, IConstants.OUTPUT_FILE_NAMES,
					"uploadformat.csv"); // TODO
			if (filePath != null)
			{
				try
				{
					saveCSV(m_Data, filePath);
				}
				catch (final Exception e)
				{
					m_View.showErrorDialog("Unable to save file: "
							+ e.getMessage());
				}
			}
		}
	}

	protected void saveCSV(final List<GradeEntry> p_OutputData,
			final String p_Path) throws IOException
	{
		new File(p_Path).getParentFile().getAbsoluteFile().mkdir();
		new File(p_Path).createNewFile();

		final CSVWriter writer = new CSVWriter(new PrintWriter(p_Path));

		for (final IGradeEntry item : p_OutputData)
		{
			if (item.isSelected())
			{
				writer.writeNext(item.toArray());
			}
		}
		writer.close();
	}

	protected void tryLoadData(final Boolean p_NotifyOfErrors)
	{
		try
		{
			m_Model.setSearchEnabled(false);
			if (!isValidFile(m_Model.getGradesFilePath()))
			{
				if (p_NotifyOfErrors)
				{
					m_View.showErrorDialog("Grade file required.");
				}
				return;
			}
			if (!isValidFile(m_Model.getRosterFilePath()))
			{
				if (p_NotifyOfErrors)
				{
					m_View.showErrorDialog("Roster file required.");
				}
				return;
			}

			loadData();
			createGradeEntries();
		}
		finally
		{
			updateView();
		}
	}

	public void updateView()
	{
		m_View.setRosterFilePath(m_Model.getRosterFilePath());
		m_View.setGradeFilePath(m_Model.getGradesFilePath());
		m_View.setSearchEnabled(m_Model.getSearchEnabled());
		m_View.setInput(m_Model.getGradeEntries());
	}

}
