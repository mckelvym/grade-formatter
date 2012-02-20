/**
 * 
 */
package grade_formatter.presenters;

import grade_formatter.constants.IConstants;
import grade_formatter.models.classes.Confidence;
import grade_formatter.models.classes.Grade;
import grade_formatter.models.classes.GradeEntry;
import grade_formatter.models.classes.Student;
import grade_formatter.models.interfaces.IGrade;
import grade_formatter.models.interfaces.IGradeCleanupModel;
import grade_formatter.models.interfaces.IGradeEntry;
import grade_formatter.models.interfaces.IPerson;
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
import java.util.Hashtable;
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

	/**
	 * 
	 */
	public GradeCleanupPresenter(
			final Class<? extends IGradeCleanupModel> p_ModelClass,
			final IGradeCleanupView p_View)
	{
		m_View = p_View;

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

	protected String cleanupName(final String p_UncleanName)
	{
		return p_UncleanName.replace("-", "").replace(" ", "").replace("'", "");
	}

	protected void cleanupNames(final List<? extends IPerson> p_People)
	{
		for (final IPerson person : p_People)
		{
			person.setFirstname(cleanupName(person.getFirstname()));
			person.setLastname(cleanupName(person.getLastname()));
		}
	}

	protected List<IGradeEntry> createGradeEntries(
			final List<IGrade> p_InputGrades, final List<IStudent> p_InputRoster)
	{
		final List<IGrade> grades = new ArrayList<IGrade>(p_InputGrades);
		final List<IStudent> roster = new ArrayList<IStudent>(p_InputRoster);
		final List<IGradeEntry> gradeEntries = new ArrayList<IGradeEntry>();

		Collections.sort(grades);
		Collections.sort(roster);

		m_View.appendLog(grades.size() + " grades, " + roster.size()
				+ " students.");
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
					final IGradeEntry entry = new GradeEntry(roster.get(index),
							grade.getGrade(), true);
					entry.setConfidence(Confidence.GOOD);
					gradeEntries.add(entry);
					roster.remove(index);
					removeGrades.add(grade);
				}
			}
			grades.removeAll(removeGrades);
			final String message = gradeEntries.size() + " initial matches.";
			log.info(message);
			m_View.appendLog(message);
		}

		/**
		 * Clean up names and try regular matches again
		 */
		if (!grades.isEmpty())
		{
			final List<IGradeEntry> addFrontGrades = new ArrayList<IGradeEntry>();
			final List<IGrade> removeGrades = new ArrayList<IGrade>();

			cleanupNames(grades);
			cleanupNames(roster);
			for (final IGrade grade : grades)
			{
				final int index = roster.indexOf(grade);
				if (index >= 0)
				{
					final IGradeEntry entry = new GradeEntry(roster.get(index),
							grade.getGrade(), true);
					entry.setConfidence(Confidence.GOOD);
					addFrontGrades.add(entry);
					roster.remove(index);
					removeGrades.add(grade);
				}
			}
			grades.removeAll(removeGrades);

			Collections.sort(addFrontGrades);
			gradeEntries.addAll(0, addFrontGrades);

			final String message = addFrontGrades.size()
					+ " matches after name cleanup.";
			log.info(message);
			m_View.appendLog(message);
		}

		/**
		 * Try comparing on a lastname basis
		 */
		if (!grades.isEmpty())
		{
			final List<IGradeEntry> addFrontGrades = new ArrayList<IGradeEntry>();

			final Hashtable<String, List<IPerson>> matchByLastname = new Hashtable<String, List<IPerson>>();

			final List<IPerson> tmp = new ArrayList<IPerson>();
			tmp.addAll(grades);
			tmp.addAll(roster);
			for (final IPerson entry : tmp)
			{
				if (!matchByLastname.containsKey(entry.getLastnameLower()))
				{
					matchByLastname.put(entry.getLastnameLower(),
							new ArrayList<IPerson>());
				}
				matchByLastname.get(entry.getLastnameLower()).add(entry);
			}

			for (final String lastname : matchByLastname.keySet())
			{
				IGrade grade = null;
				IStudent student = null;
				final int size = matchByLastname.get(lastname).size();

				for (final IPerson entry : matchByLastname.get(lastname))
				{
					if (entry instanceof IGrade)
					{
						grade = (IGrade) entry;
					}
					else if (entry instanceof IStudent)
					{
						student = (IStudent) entry;
					}
				}

				if (size == 2 && grade != null && student != null)
				{
					final IGradeEntry entry = new GradeEntry(student,
							grade.getGrade(), true);
					entry.setConfidence(Confidence.OK);
					addFrontGrades.add(entry);
					grades.remove(grade);
					roster.remove(student);
				}

			}

			Collections.sort(addFrontGrades);
			gradeEntries.addAll(0, addFrontGrades);

			final String message = addFrontGrades.size()
					+ " matches after comparing lastnames only.";
			log.info(message);
			m_View.appendLog(message);
		}

		/**
		 * Try comparing on a firstname basis
		 */
		if (!grades.isEmpty())
		{
			final List<IGradeEntry> addFrontGrades = new ArrayList<IGradeEntry>();

			final Hashtable<String, List<IPerson>> matchByFirstname = new Hashtable<String, List<IPerson>>();

			final List<IPerson> tmp = new ArrayList<IPerson>();
			tmp.addAll(grades);
			tmp.addAll(roster);
			for (final IPerson entry : tmp)
			{
				if (!matchByFirstname.containsKey(entry.getFirstnameLower()))
				{
					matchByFirstname.put(entry.getFirstnameLower(),
							new ArrayList<IPerson>());
				}
				matchByFirstname.get(entry.getFirstnameLower()).add(entry);
			}

			for (final String firstname : matchByFirstname.keySet())
			{
				IGrade grade = null;
				IStudent student = null;
				final int size = matchByFirstname.get(firstname).size();

				for (final IPerson entry : matchByFirstname.get(firstname))
				{
					if (entry instanceof IGrade)
					{
						grade = (IGrade) entry;
					}
					else if (entry instanceof IStudent)
					{
						student = (IStudent) entry;
					}
				}

				if (size == 2 && grade != null && student != null)
				{
					final IGradeEntry entry = new GradeEntry(student,
							grade.getGrade(), true);
					entry.setConfidence(Confidence.OK);
					addFrontGrades.add(entry);
					grades.remove(grade);
					roster.remove(student);
				}

			}

			Collections.sort(addFrontGrades);
			gradeEntries.addAll(0, addFrontGrades);

			final String message = addFrontGrades.size()
					+ " matches after comparing firstnames only.";
			log.info(message);
			m_View.appendLog(message);
		}

		/**
		 * Unmatched grades, students
		 */
		if (!grades.isEmpty())
		{
			final List<IGradeEntry> addFrontGrades = new ArrayList<IGradeEntry>();
			for (final IGrade grade : grades)
			{
				final IGradeEntry entry = new GradeEntry(grade, true);
				entry.setConfidence(Confidence.BAD);
				addFrontGrades.add(entry);
			}

			String message = addFrontGrades.size() + " unmatched grades.";
			log.info(message);
			m_View.appendLog(message);

			for (final IStudent student : roster)
			{
				final IGradeEntry entry = new GradeEntry(student, "", false);
				entry.setConfidence(Confidence.BAD);
				addFrontGrades.add(entry);
			}
			Collections.sort(addFrontGrades);
			gradeEntries.addAll(0, addFrontGrades);

			message = addFrontGrades.size() + " unmatched total.";
			log.info(message);
			m_View.appendLog(message);
		}

		return gradeEntries;
	}

	protected Boolean isValidFile(final String p_FilePath)
	{
		if (p_FilePath.isEmpty())
		{
			return false;
		}
		return new File(p_FilePath).isFile();
	}

	protected List<IGrade> loadGrades(final String p_GradesFile)
			throws Exception
	{
		final List<IGrade> grades = new ArrayList<IGrade>();
		final CSVReader reader = new CSVReader(new FileReader(p_GradesFile));

		final IGrade head = new Grade("last_name", "first_name", "");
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
							"Expected 3 items on this line (last name, first name, grade), but got "
									+ line.length + ". Line " + lineNumber
									+ " reads: " + sb.toString());
				}
				final IGrade grade = new Grade(line);
				if (!grade.equals(head))
				{
					grades.add(grade);
				}
				lineNumber++;
			}
		}
		finally
		{
			reader.close();
		}
		return grades;
	}

	protected List<IStudent> loadRoster(final String p_RosterFile)
			throws Exception
	{
		final List<IStudent> roster = new ArrayList<IStudent>();
		final CSVReader reader = new CSVReader(new FileReader(p_RosterFile));

		String[] line;
		final IStudent head = new Student("Last Name", "First Name", "Username");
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

				final IStudent student = new Student(line);
				if (!student.equals(head))
				{
					roster.add(student);
				}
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
				tryLoadData(m_Model, m_View, false);
			}

		}
		else if (IGradeCleanupView.Events.INPUT_ROSTER_FILE_EDITED.toString()
				.equals(name))
		{
			m_Model.setRosterFilePath(m_View.getRosterFilePath());
			tryLoadData(m_Model, m_View, false);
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
				tryLoadData(m_Model, m_View, false);
			}
		}
		else if (IGradeCleanupView.Events.INPUT_GRADE_FILE_EDITED.toString()
				.equals(name))
		{
			m_Model.setGradesFilePath(m_View.getGradeFilePath());
			tryLoadData(m_Model, m_View, false);
		}
		else if (IGradeCleanupView.Events.LOAD_CLICKED.toString().equals(name))
		{
			tryLoadData(m_Model, m_View, true);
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
					saveCSV(m_Model.getGradeEntries(), filePath);
					m_View.appendLog("Saved to " + filePath);
				}
				catch (final Exception e)
				{
					m_View.showErrorDialog("Unable to save file: "
							+ e.getMessage());
				}
			}
		}
	}

	protected void saveCSV(final List<IGradeEntry> p_OutputData,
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

	protected void tryLoadData(final IGradeCleanupModel p_GradeCleanupModel,
			final IGradeCleanupView p_GradeCleanupView,
			final Boolean p_NotifyOfErrors)
	{
		try
		{
			p_GradeCleanupModel.setSearchEnabled(false);
			if (!isValidFile(p_GradeCleanupModel.getGradesFilePath()))
			{
				if (p_NotifyOfErrors)
				{
					p_GradeCleanupView.showErrorDialog("Grade file required.");
				}
				return;
			}
			if (!isValidFile(p_GradeCleanupModel.getRosterFilePath()))
			{
				if (p_NotifyOfErrors)
				{
					p_GradeCleanupView.showErrorDialog("Roster file required.");
				}
				return;
			}

			final List<IStudent> roster = new ArrayList<IStudent>();
			final List<IGrade> grades = new ArrayList<IGrade>();

			try
			{
				grades.addAll(loadGrades(p_GradeCleanupModel
						.getGradesFilePath()));
			}
			catch (final Exception e)
			{
				log.error("Unable to load grades file.", e);
				if (p_NotifyOfErrors)
				{
					p_GradeCleanupView
							.showErrorDialog("Unable to load grades file: "
									+ e.getMessage());
				}
				return;
			}

			try
			{
				roster.addAll(loadRoster(p_GradeCleanupModel
						.getRosterFilePath()));
			}
			catch (final Exception e)
			{
				log.error("Unable to open roster file.", e);
				if (p_NotifyOfErrors)
				{
					p_GradeCleanupView
							.showErrorDialog("Unable to open roster file: "
									+ e.getMessage());
				}
				return;
			}

			final List<IGradeEntry> entries = createGradeEntries(grades, roster);
			p_GradeCleanupModel.setGradeEntries(entries);
			p_GradeCleanupModel.setSearchEnabled(!entries.isEmpty());
		}
		finally
		{
			updateView(p_GradeCleanupModel, p_GradeCleanupView);
		}
	}

	public void updateView(final IGradeCleanupModel p_Model,
			final IGradeCleanupView p_View)
	{
		p_View.setRosterFilePath(p_Model.getRosterFilePath());
		p_View.setGradeFilePath(p_Model.getGradesFilePath());
		p_View.setSearchEnabled(p_Model.getSearchEnabled());
		p_View.setInput(p_Model.getGradeEntries());
	}

}
