package grade_formatter.views;

import grade_formatter.models.CSVGradeReader;
import grade_formatter.models.IAbstractReader;
import grade_formatter.models.Person;
import grade_formatter.models.PersonContainer;
import grade_formatter.models.RawColumnReorderModel;
import grade_formatter.models.RawGradeReader;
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

import org.apache.log4j.Logger;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Status;
import org.eclipse.core.runtime.jobs.IJobChangeEvent;
import org.eclipse.core.runtime.jobs.IJobChangeListener;
import org.eclipse.core.runtime.jobs.Job;
import org.eclipse.nebula.widgets.grid.Grid;
import org.eclipse.nebula.widgets.grid.GridColumn;
import org.eclipse.nebula.widgets.grid.GridItem;
import org.eclipse.swt.SWT;
import org.eclipse.swt.custom.ScrolledComposite;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;
import org.eclipse.ui.part.ViewPart;
import org.eclipse.ui.progress.UIJob;

import au.com.bytecode.opencsv.CSVWriter;

public class GradeCleanupView extends ViewPart
{
	public static final String	ID	= "grade_formatter.view";

	private Grid				grid;
	private GridColumn			gridColumn_1;
	private GridColumn			gridColumn_2;
	private GridColumn			gridColumn_3;
	private GridColumn			gridColumn_4;
	private GridItem			gridItem;
	private final Logger		log	= Logger.getLogger(GradeCleanupView.class
											.toString());
	private Button				m_ButtonBrowseFile;
	private DialogFactory		m_DialogFactory;
	// private Button m_ButtonBrowseMasterFile;
	private Button				m_Process;
	private Shell				m_Shell;
	private Text				m_TextInputFile;
	private ScrolledComposite	scrolledComposite;

	public GradeCleanupView()
	{
	}

	// private Text m_TextMasterInputFile;

	public void appendOutput(final String[] cols)
	{
//		UIJob job = new UIJob("Append output")
//		{
//			public IStatus runInUIThread(final IProgressMonitor monitor)
//			{
				gridItem = new GridItem(grid, SWT.NONE);
				int i = 0;
				for (final String col : cols)
				{
					gridItem.setText(i, col);
					i++;
				}
//				return Status.OK_STATUS;
//			}
//		};
//		job.setPriority(Job.INTERACTIVE);
//		job.schedule();
	}

	public void clearOutput()
	{
//		new UIJob("Clearing output")
//		{
//
//			@Override
//			public IStatus runInUIThread(final IProgressMonitor monitor)
//			{
				for (GridItem item : grid.getItems())
				{
					item.dispose();
				}
				grid.layout(true, true);
//				return Status.OK_STATUS;
//			}
//		};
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
				l.setText("File:");

				m_TextInputFile = new Text(parent, SWT.BORDER);
				m_TextInputFile.setLayoutData(new GridData(SWT.FILL,
						SWT.CENTER, true, false, 2, 1));

				m_ButtonBrowseFile = new Button(parent, SWT.PUSH);
				m_ButtonBrowseFile.setLayoutData(new GridData(SWT.FILL,
						SWT.CENTER, false, false, 1, 1));
				m_ButtonBrowseFile.setText("Browse");
			}

//			scrolledComposite = new ScrolledComposite(parent, SWT.BORDER
//					| SWT.V_SCROLL);
//			scrolledComposite.setAlwaysShowScrollBars(true);
//			scrolledComposite.setLayoutData(new GridData(SWT.FILL, SWT.FILL,
//					false, true, 4, 1));
//			scrolledComposite.setExpandHorizontal(true);
//			scrolledComposite.setExpandVertical(true);

			grid = new Grid(parent, SWT.BORDER| SWT.V_SCROLL);
			grid.setLayoutData(new GridData(SWT.FILL, SWT.FILL,
					false, true, 4, 1));
			grid.setRowsResizeable(true);
			grid.setHeaderVisible(true);
			grid.setCellSelectionEnabled(true);
			grid.setColumnScrolling(true);

			gridColumn_1 = new GridColumn(grid, SWT.NONE);
			gridColumn_1.setText("Lastname");
			gridColumn_1.setWidth(150);

			gridColumn_2 = new GridColumn(grid, SWT.NONE);
			gridColumn_2.setText("Firstname");
			gridColumn_2.setWidth(150);

			gridColumn_3 = new GridColumn(grid, SWT.NONE);
			gridColumn_3.setText("Username");
			gridColumn_3.setWidth(150);

			gridColumn_4 = new GridColumn(grid, SWT.NONE);
			gridColumn_4.setText("Grade");
			gridColumn_4.setWidth(110);

//			scrolledComposite.setContent(grid);
//			scrolledComposite.setMinSize(grid.computeSize(SWT.DEFAULT,
//					SWT.DEFAULT));

			m_Process = new Button(parent, SWT.PUSH);
			m_Process.setLayoutData(new GridData(SWT.CENTER, SWT.CENTER, false,
					false, 4, 1));
			m_Process.setText("Start");

			m_Process.addSelectionListener(new DefaultedSelectionListener()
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
					final String masterPath = m_DialogFactory.askForFile(
							SWT.OPEN, getCSVFileExtensions(),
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

					final String path = m_DialogFactory.askForFile(SWT.SAVE,
							getCSVFileExtensions(), getCSVFileDescriptions(),
							"Save As", "uploadformat.csv");

					if (path != null)
					{
						try
						{
							gradesAndMatch(m_TextInputFile.getText(), path,
									users);
						}
						catch (final Exception ex)
						{
							ex.printStackTrace();
							Message.setError(ex.getMessage());
						}
					}

				}
			});

			m_ButtonBrowseFile
					.addSelectionListener(new DefaultedSelectionListener()
					{
						@Override
						public void widgetSelected(final SelectionEvent e)
						{
							final String path = m_DialogFactory.askForFile(
									SWT.OPEN, getInputFileExtensions(),
									getInputFileDescriptions());

							if (path != null)
							{
								m_TextInputFile.setText(path);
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

	public String[] getInputFileDescriptions()
	{
		return new String[] { "CSV File (*.csv)", "Text File (*.txt)" };
	}

	public String[] getInputFileExtensions()
	{
		return new String[] { "*.csv", "*.txt" };
	}

	private IAbstractReader getReader(final String fileName)
	{
		if (fileName.endsWith("csv"))
		{
			return new CSVGradeReader();
		}
		return new RawGradeReader();
	}

	private RawColumnReorderModel getReorderModel(final String fileName)
	{
		if (fileName.endsWith("csv"))
		{
			return null;
		}
		return new RawColumnReorderModel();
	}

	public String[] getTextFileDescriptions()
	{
		return new String[] { "Text File (*.txt)" };
	}

	public String[] getTextFileExtensions()
	{
		return new String[] { "*.txt" };
	}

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

	private void gradesAndMatch(final String source, final String destination,
			final PersonContainer model) throws IOException
	{
		clearOutput();
		new File(destination).getParentFile().getAbsoluteFile().mkdir();
		new File(destination).createNewFile();

		final IAbstractReader reader = getReader(source);
		final RawColumnReorderModel reorder = getReorderModel(source);
		final CSVWriter writer = new CSVWriter(new PrintWriter(destination));

		reader.open(source);

//		final Job job = new Job("Processing")
//		{
//
//			@Override
//			protected IStatus run(final IProgressMonitor monitor)
//			{
				String line;
				try
				{
					while ((line = reader.readLine()) != null)
					{
//						if (monitor.isCanceled())
//						{
//							return Status.CANCEL_STATUS;
//						}
						if (reorder != null)
						{
							line = reorder.formatLine(line);
						}

						final List<String> csvLine = new ArrayList<String>(
								Arrays.asList(line.split(" ")));
						
						final String username = getUsername(csvLine, model);
						csvLine.add(username);
						if (reorder != null)
							moveUsernameColumn(csvLine);
						else
						{
							String tmp = csvLine.get(2);
							csvLine.set(2, csvLine.get(3));
							csvLine.set(3, tmp);
						}
						if (!username.isEmpty())
						{
							model.remove(username);
						}
						writer.writeNext(csvLine.toArray(new String[] {}));
						appendOutput(csvLine.toArray(new String[] {}));
					}
					for (final Person p : model.getRemaining())
					{
						writer.writeNext(p.toArray());
						appendOutput(new String[] { p.getLastname(),
								p.getFirstname(), p.getUsername(), "" });
					}
				}
				catch (final IOException e)
				{
					e.printStackTrace();
					Message.setError(e.getMessage());
//					return Status.CANCEL_STATUS;
				}
//
//				return Status.OK_STATUS;
//			}
//		};
//		job.setPriority(Job.LONG);
//		job.addJobChangeListener(new IJobChangeListener()
//		{
//
//			@Override
//			public void aboutToRun(final IJobChangeEvent event)
//			{
//				// TODO Auto-generated method stub
//
//			}
//
//			@Override
//			public void awake(final IJobChangeEvent event)
//			{
//				// TODO Auto-generated method stub
//
//			}
//
//			@Override
//			public void done(final IJobChangeEvent event)
//			{
				reader.close();
//				try
//				{
					writer.close();
//				}
//				catch (final IOException e)
//				{
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
				Message.setInfo("Saved output to '" + destination + "'");
//			}
//
//			@Override
//			public void running(final IJobChangeEvent event)
//			{
//				// TODO Auto-generated method stub
//
//			}
//
//			@Override
//			public void scheduled(final IJobChangeEvent event)
//			{
//				// TODO Auto-generated method stub
//
//			}
//
//			@Override
//			public void sleeping(final IJobChangeEvent event)
//			{
//				// TODO Auto-generated method stub
//
//			}
//		});
//		job.schedule();

	}

	private void logLine(final List<String> p_Line)
	{
		String line = "";
		for (final String s : p_Line)
		{
			if (line.isEmpty())
			{
				line = s;
			}
			else
			{
				line += " " + s;
			}
		}
		log.debug(line);
	}

	private void moveUsernameColumn(final List<String> line)
	{
		final String username = line.get(line.size() - 1);

		for (int i = 0; i < line.size(); i++)
		{
			try
			{
				String col = line.get(i);
				col = col.split(",")[0];
				final Matcher m = Pattern.compile("^([A-Z])$").matcher(col);
				if (m.find())
				{
					line.set(line.size() - 1, line.get(i + 1));
					line.set(i + 1, username);
					return;
				}
			}
			catch (final Exception e)
			{
				appendOutput(new String[] { e.getMessage(), "", "", "" });
				return;
			}
		}
	}

	/**
	 * Passing the focus request to the viewer's control.
	 */
	@Override
	public void setFocus()
	{
	}
}