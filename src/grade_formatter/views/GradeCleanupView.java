package grade_formatter.views;

import grade_formatter.models.Person;
import grade_formatter.models.PersonContainer;
import grade_formatter.models.RawColumnReorderModel;
import grade_formatter.models.RawGradeLinesModel;
import grade_formatter.util.DefaultedSelectionListener;
import grade_formatter.util.DialogFactory;
import grade_formatter.util.Message;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.eclipse.swt.SWT;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;
import org.eclipse.ui.part.ViewPart;

import au.com.bytecode.opencsv.CSVWriter;

public class GradeCleanupView extends ViewPart
{
	public static final String	ID	= "grade_formatter.view";
	private Button				m_ButtonBrowseFile;
	// private Button m_ButtonBrowseMasterFile;
	private Button				m_ButtonJustGrades;
	private Button				m_ButtonMatchNames;
	private Button				m_ButtonReorderColumns;
	private DialogFactory		m_DialogFactory;
	private Shell				m_Shell;
	private Text				m_TextInputFile;
	private Text					m_OutputText;


	// private Text m_TextMasterInputFile;

	private String getUsername(final List<String> line,
			final PersonContainer model)
	{
		String username = "";
		String prevColumn = "";

		for (String col : line)
		{
			col = col.split(",")[0];
			if (model.containsPerson(col))
			{
				username = model.getPerson(col).getUsername();
				break;
			}
			if (model.containsPerson(prevColumn, col))
			{
				username = model.getPerson(prevColumn, col).getUsername();
				break;
			}

			prevColumn = col;
		}
		
		return username;
	}
	
	private void moveUsernameColumn(List<String> line)
	{
		String username = line.get(line.size() - 1);

		for (int i = 0; i < line.size(); i++)
		{
			try{
			String col = line.get(i);
			col = col.split(",")[0];
			final Matcher m = Pattern.compile("^([A-Z])$").matcher(col);
			if (m.find())
			{
				line.set(line.size() - 1, line.get(i+1));
				line.set(i+1, username);
				return;
			}
			}
			catch (Exception e)
			{
				m_OutputText.append(e.getMessage() + "\n");
				return;
			}
		}
	}

	/**
	 * This is a callback that will allow us to create the viewer and initialize
	 * it.
	 */
	@Override
	public void createPartControl(final Composite parent)
	{
		m_Shell = new Shell(parent.getShell(), SWT.DIALOG_TRIM);
		m_DialogFactory = new DialogFactory(m_Shell, m_Shell.getText());

		parent.setLayout(new GridLayout(4, false));
		parent.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));
		{
			{
				final Label l = new Label(parent, SWT.NONE);
				l.setLayoutData(new GridData(SWT.LEFT, SWT.CENTER, false, false));
				l.setText("File:");

				m_TextInputFile = new Text(parent, SWT.BORDER);
				final GridData gridData = new GridData(SWT.FILL, SWT.CENTER,
						true, false, 2, 1);
				m_TextInputFile.setLayoutData(gridData);

				m_ButtonBrowseFile = new Button(parent, SWT.PUSH);
				m_ButtonBrowseFile.setLayoutData(new GridData(SWT.FILL,
						SWT.CENTER, false, false, 1, 1));
				m_ButtonBrowseFile.setText("Browse");
			}

			// {
			// final Label l = new Label(parent, SWT.NONE);
			// l.setLayoutData(new GridData(SWT.LEFT, SWT.CENTER, false,
			// false));
			// l.setText("Master List:");
			//
			// m_TextMasterInputFile = new Text(parent, SWT.BORDER);
			// final GridData gridData = new GridData(SWT.FILL, SWT.CENTER,
			// true, false, 2, 1);
			// m_TextMasterInputFile.setLayoutData(gridData);
			//
			// m_ButtonBrowseMasterFile = new Button(parent, SWT.PUSH);
			// m_ButtonBrowseMasterFile.setLayoutData(new GridData(SWT.FILL,
			// SWT.CENTER, false, false, 1, 1));
			// m_ButtonBrowseMasterFile.setText("Browse");
			// }

			m_ButtonJustGrades = new Button(parent, SWT.PUSH);
			m_ButtonJustGrades.setLayoutData(new GridData(SWT.CENTER,
					SWT.CENTER, false, false, 4, 1));
			m_ButtonJustGrades.setText("Save Grade Lines");
			// m_ButtonJustGrades.setToolTipText("");

			m_ButtonReorderColumns = new Button(parent, SWT.PUSH);
			m_ButtonReorderColumns.setLayoutData(new GridData(SWT.CENTER,
					SWT.CENTER, false, false, 4, 1));
			m_ButtonReorderColumns
					.setText("Save Grade Lines and Reorder Columns");

			m_ButtonMatchNames = new Button(parent, SWT.PUSH);
			m_ButtonMatchNames.setLayoutData(new GridData(SWT.CENTER,
					SWT.CENTER, false, false, 4, 1));
			m_ButtonMatchNames.setText("Save Grades and Match Usernames");

			m_OutputText = new Text(parent, SWT.BORDER | SWT.MULTI
					| SWT.V_SCROLL | SWT.WRAP);
			m_OutputText.setLayoutData(new GridData(SWT.FILL, SWT.FILL,
					true, true, 4, 1));
			
			m_ButtonBrowseFile
					.addSelectionListener(new DefaultedSelectionListener()
					{
						@Override
						public void widgetSelected(final SelectionEvent e)
						{
							final String path = m_DialogFactory.askForFile(
									SWT.OPEN, getTextFileExtensions(),
									getTextFileDescriptions());

							if (path != null)
							{
								m_TextInputFile.setText(path);
							}
						}
					});

			// m_ButtonBrowseMasterFile
			// .addSelectionListener(new DefaultedSelectionListener()
			// {
			// @Override
			// public void widgetSelected(final SelectionEvent e)
			// {
			// final String path = m_DialogFactory.askForFile(
			// SWT.OPEN, getTextFileExtensions(),
			// getTextFileDescriptions());
			//
			// if (path != null)
			// {
			// m_TextMasterInputFile.setText(path);
			// }
			// }
			// });

			m_ButtonJustGrades
					.addSelectionListener(new DefaultedSelectionListener()
					{
						@Override
						public void widgetSelected(final SelectionEvent e)
						{
							if (m_TextInputFile.getText().isEmpty())
							{
								Message.setError("Input file required.");
								return;
							}
							final String path = m_DialogFactory.askForFile(
									SWT.SAVE, getTextFileExtensions(),
									getTextFileDescriptions());

							if (path != null)
							{
								try
								{
									justGrades(m_TextInputFile.getText(), path);
								}
								catch (final Exception ex)
								{
									ex.printStackTrace();
									Message.setError(ex.getMessage());
								}
							}
						}
					});

			m_ButtonReorderColumns
					.addSelectionListener(new DefaultedSelectionListener()
					{
						@Override
						public void widgetSelected(final SelectionEvent e)
						{
							if (m_TextInputFile.getText().isEmpty())
							{
								Message.setError("Input file required.");
								return;
							}
							final String path = m_DialogFactory.askForFile(
									SWT.SAVE, getCSVFileExtensions(),
									getCSVFileDescriptions());

							if (path != null)
							{
								try
								{
									reorderColumns(m_TextInputFile.getText(),
											path);
								}
								catch (final Exception ex)
								{
									ex.printStackTrace();
									Message.setError(ex.getMessage());
								}
							}

						}
					});

			m_ButtonMatchNames
					.addSelectionListener(new DefaultedSelectionListener()
					{
						@Override
						public void widgetSelected(final SelectionEvent e)
						{
							if (m_TextInputFile.getText().isEmpty())
							{
								Message.setError("Input file required.");
								return;
							}
							final PersonContainer users = new PersonContainer();
							final String masterPath = m_DialogFactory
									.askForFile(SWT.OPEN,
											getCSVFileExtensions(),
											getCSVFileDescriptions(),
											"Open Master Name-Username File");

							if (masterPath != null)
							{
								try
								{
									users.open(masterPath);
								}
								catch (final Exception ex)
								{
									Message.setError(ex.getMessage());
									return;
								}
							}
							else
							{
								Message.setError("Master Name-Username File required.");
								return;
							}

							final String path = m_DialogFactory.askForFile(
									SWT.SAVE, getCSVFileExtensions(),
									getCSVFileDescriptions());

							if (path != null)
							{
								try
								{
									gradesAndMatch(m_TextInputFile.getText(),
											path, users);
								}
								catch (final Exception ex)
								{
									ex.printStackTrace();
									Message.setError(ex.getMessage());
								}
							}

						}
					});
		}
	}

	public String[] getCSVFileDescriptions()
	{
		return new String[] { "CSV File (*.csv)" };
	}

	public String[] getCSVFileExtensions()
	{
		return new String[] { "*.csv" };
	}

	public String[] getTextFileDescriptions()
	{
		return new String[] { "Text File (*.txt)" };
	}

	public String[] getTextFileExtensions()
	{
		return new String[] { "*.txt" };
	}

	private void gradesAndMatch(final String source, final String destination,
			final PersonContainer model) throws IOException
	{
		m_OutputText.setText("");
		new File(destination).getParentFile().getAbsoluteFile().mkdir();
		new File(destination).createNewFile();

		String line;
		final RawGradeLinesModel reader = new RawGradeLinesModel();
		final RawColumnReorderModel reorder = new RawColumnReorderModel();
		final CSVWriter writer = new CSVWriter(new PrintWriter(destination));
		reader.open(source);

		while ((line = reader.readLine()) != null)
		{
			List<String> csvLine = new ArrayList<String>(Arrays.asList(reorder.formatLine(line).split(" ")));
			String username = getUsername(csvLine, model);
			csvLine.add(username);
			moveUsernameColumn(csvLine);
			if (!username.isEmpty())
			{
				model.remove(username);
			}
			writer.writeNext(csvLine.toArray(new String[] {}));
			for (String s : csvLine.toArray(new String[] {}))
			{
				m_OutputText.append(s + "\t");
			}
			m_OutputText.append("\n");
			Display.getDefault().readAndDispatch();
		}

		for (final Person p : model.getRemaining())
		{
			writer.writeNext(p.toArray());
			for (String s : p.toArray())
			{
				m_OutputText.append(s + "\t");
			}
			m_OutputText.append("\n");
			Display.getDefault().readAndDispatch();
		}

		reader.close();
		writer.close();
		Message.setInfo("Saved output to '" + destination + "'");
	}

	private void justGrades(final String source, final String destination)
			throws IOException
	{
		m_OutputText.setText("");
		new File(destination).getParentFile().getAbsoluteFile().mkdir();
		new File(destination).createNewFile();

		String line;
		final RawGradeLinesModel reader = new RawGradeLinesModel();
		final PrintWriter writer = new PrintWriter(destination);
		reader.open(source);

		while ((line = reader.readLine()) != null)
		{
			writer.println(line);
			m_OutputText.append(line + "\n");
		}

		reader.close();

		Message.setInfo("Saved output to '" + destination + "'");
	}

	private void reorderColumns(final String source, final String destination)
			throws IOException
	{
		m_OutputText.setText("");
		new File(destination).getParentFile().getAbsoluteFile().mkdir();
		new File(destination).createNewFile();

		String line;
		final RawGradeLinesModel reader = new RawGradeLinesModel();
		final RawColumnReorderModel reorder = new RawColumnReorderModel();
		final CSVWriter writer = new CSVWriter(new PrintWriter(destination));
		reader.open(source);

		while ((line = reader.readLine()) != null)
		{
			writer.writeNext(reorder.formatLine(line).split(" "));
			for (String s : reorder.formatLine(line).split(" "))
			{
				m_OutputText.append(s + "\t");
			}
			m_OutputText.append("\n");
		}

		reader.close();
		writer.close();
		Message.setInfo("Saved output to '" + destination + "'");
	}

	/**
	 * Passing the focus request to the viewer's control.
	 */
	@Override
	public void setFocus()
	{
	}
}