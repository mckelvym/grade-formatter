package grade_formatter.views;

import grade_formatter.models.ColumnReorderModel;
import grade_formatter.models.GradeLinesModel;
import grade_formatter.util.DefaultedSelectionListener;
import grade_formatter.util.DialogFactory;
import grade_formatter.util.Message;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

import org.eclipse.swt.SWT;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;
import org.eclipse.ui.part.ViewPart;

public class GradeCleanupView extends ViewPart
{
	public static final String	ID	= "grade_formatter.view";
	private Button				m_ButtonBrowseFile;
	private Button				m_ButtonJustGrades;

	private Button				m_ButtonReorderColumns;
	private DialogFactory		m_DialogFactory;
	private Shell				m_Shell;
	private Text				m_TextInputFile;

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
			final Label l = new Label(parent, SWT.NONE);
			l.setLayoutData(new GridData(SWT.LEFT, SWT.CENTER, false, false));
			l.setText("File:");

			m_TextInputFile = new Text(parent, SWT.BORDER);
			final GridData gridData = new GridData(SWT.FILL, SWT.CENTER, true,
					false, 2, 1);
			m_TextInputFile.setLayoutData(gridData);

			m_ButtonBrowseFile = new Button(parent, SWT.PUSH);
			m_ButtonBrowseFile.setLayoutData(new GridData(SWT.FILL, SWT.CENTER,
					false, false, 1, 1));
			m_ButtonBrowseFile.setText("Browse");

			m_ButtonJustGrades = new Button(parent, SWT.PUSH);
			m_ButtonJustGrades.setLayoutData(new GridData(SWT.CENTER, SWT.CENTER,
					false, false, 4, 1));
			m_ButtonJustGrades.setText("Save Grade Lines");
			// m_ButtonJustGrades.setToolTipText("");

			m_ButtonReorderColumns = new Button(parent, SWT.PUSH);
			m_ButtonReorderColumns.setLayoutData(new GridData(SWT.CENTER,
					SWT.CENTER, false, false, 4, 1));
			m_ButtonReorderColumns
					.setText("Save Grade Lines and Reorder Columns");

			m_ButtonBrowseFile
					.addSelectionListener(new DefaultedSelectionListener()
					{
						@Override
						public void widgetSelected(final SelectionEvent e)
						{
							final String path = m_DialogFactory.askForFile(
									SWT.OPEN, getFileExtensions(),
									getFileDescriptions());

							if (path != null)
							{
								m_TextInputFile.setText(path);
							}
						}
					});

			m_ButtonJustGrades
					.addSelectionListener(new DefaultedSelectionListener()
					{
						@Override
						public void widgetSelected(final SelectionEvent e)
						{
							final String path = m_DialogFactory.askForFile(
									SWT.SAVE, getFileExtensions(),
									getFileDescriptions());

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
							final String path = m_DialogFactory.askForFile(
									SWT.SAVE, getFileExtensions(),
									getFileDescriptions());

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
		}
	}

	public String[] getFileDescriptions()
	{
		return new String[] { "Text File (*.txt)" };
	}

	public String[] getFileExtensions()
	{
		return new String[] { "*.txt" };
	}

	private void justGrades(final String source, final String destination)
			throws IOException
	{
		new File(destination).getParentFile().getAbsoluteFile().mkdir();
		new File(destination).createNewFile();

		String line;
		final GradeLinesModel reader = new GradeLinesModel();
		final PrintWriter writer = new PrintWriter(destination);
		reader.open(source);

		while ((line = reader.readLine()) != null)
		{
			writer.println(line);
		}

		reader.close();

		Message.setInfo("Saved output to '" + destination + "'");
	}

	private void reorderColumns(final String source, final String destination)
			throws IOException
	{
		new File(destination).getParentFile().getAbsoluteFile().mkdir();
		new File(destination).createNewFile();

		String line;
		final GradeLinesModel reader = new GradeLinesModel();
		final ColumnReorderModel reorder = new ColumnReorderModel();
		final PrintWriter writer = new PrintWriter(destination);
		reader.open(source);

		while ((line = reader.readLine()) != null)
		{
			writer.println(reorder.formatLine(line));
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