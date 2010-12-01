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

import org.apache.log4j.Logger;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Status;
import org.eclipse.core.runtime.jobs.Job;
import org.eclipse.nebula.widgets.grid.Grid;
import org.eclipse.nebula.widgets.grid.GridColumn;
import org.eclipse.nebula.widgets.grid.GridEditor;
import org.eclipse.nebula.widgets.grid.GridItem;
import org.eclipse.swt.SWT;
import org.eclipse.swt.events.FocusEvent;
import org.eclipse.swt.events.FocusListener;
import org.eclipse.swt.events.KeyEvent;
import org.eclipse.swt.events.KeyListener;
import org.eclipse.swt.events.ModifyEvent;
import org.eclipse.swt.events.ModifyListener;
import org.eclipse.swt.events.MouseAdapter;
import org.eclipse.swt.events.MouseEvent;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Control;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;
import org.eclipse.ui.part.ViewPart;
import org.eclipse.ui.progress.UIJob;

import au.com.bytecode.opencsv.CSVWriter;

public class GradeCleanupView extends ViewPart
{
	public static final String		ID	= "grade_formatter.view";

	private GridColumn				gridColumn_1;
	private GridColumn				gridColumn_2;
	private GridColumn				gridColumn_3;
	private GridColumn				gridColumn_4;
	private GridColumn				gridColumn_5;
	private GridItem				gridItem;
	private final Logger			log	= Logger.getLogger(GradeCleanupView.class
												.toString());
	private Button					m_BrowseGradeFileButton;
	private Button					m_BrowseRosterFileButton;
	private final Integer			m_CheckColumn;
	private DialogFactory			m_DialogFactory;
	private Composite				m_GradeComposite;
	private Text					m_GradeFileText;
	private Button					m_GradeHelpButton;
	private Label					m_GrepLabel;
	private Text					m_GrepText;
	private final List<String[]>	m_GridData;
	private final List<Boolean>		m_GridSelections;
	private Button					m_LoadButton;
	private Composite				m_LoadSaveComposite;
	private Grid					m_OutputGrid;
	private Composite				m_RosterComposite;
	private Text					m_RosterFileText;
	private Button					m_RosterHelpButton;
	private Button					m_SaveButton;
	private Shell					m_Shell;

	public GradeCleanupView()
	{
		m_GridData = new ArrayList<String[]>();
		m_GridSelections = new ArrayList<Boolean>();
		m_CheckColumn = 0;
	}

	public void clearOutput()
	{
		// new UIJob("Clearing output")
		// {
		//
		// @Override
		// public IStatus runInUIThread(final IProgressMonitor monitor)
		// {
		for (final GridItem item : m_OutputGrid.getItems())
		{
			item.dispose();
		}
		m_OutputGrid.layout(true, true);
		// return Status.OK_STATUS;
		// }
		// };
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

		parent.setLayout(new GridLayout(3, false));
		parent.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));
		{
			{
				final Label l = new Label(parent, SWT.NONE);
				l.setAlignment(SWT.RIGHT);
				l.setText("Grade File:");

				m_GradeFileText = new Text(parent, SWT.BORDER);
				m_GradeFileText.setLayoutData(new GridData(SWT.FILL,
						SWT.CENTER, true, false, 1, 1));
			}

			m_GradeComposite = new Composite(parent, SWT.NONE);
			final GridLayout gl_m_GradeComposite = new GridLayout(2, false);
			gl_m_GradeComposite.marginHeight = 0;
			gl_m_GradeComposite.marginWidth = 0;
			m_GradeComposite.setLayout(gl_m_GradeComposite);
			m_GradeComposite.setLayoutData(new GridData(SWT.FILL, SWT.FILL,
					false, false, 1, 1));

			m_BrowseGradeFileButton = new Button(m_GradeComposite, SWT.PUSH);
			m_BrowseGradeFileButton.setLayoutData(new GridData(SWT.FILL,
					SWT.CENTER, false, false, 1, 1));
			m_BrowseGradeFileButton.setText("Browse");

			m_GradeHelpButton = new Button(m_GradeComposite, SWT.NONE);
			m_GradeHelpButton.setText("?");

			m_BrowseGradeFileButton
					.addSelectionListener(new DefaultedSelectionListener()
					{
						@Override
						public void widgetSelected(final SelectionEvent e)
						{
							final String path = m_DialogFactory.askForFile(
									SWT.OPEN, getGradeFileExtensions(),
									getGradeFileDescriptions(),
									"Open Grade File");

							if (path != null)
							{
								m_GradeFileText.setText(path);
							}
						}
					});

			m_GradeHelpButton
					.addSelectionListener(new DefaultedSelectionListener()
					{
						@Override
						public void widgetSelected(final SelectionEvent e)
						{
							Message.setInfo("This is a file that has the first line containing columns labeled: "
									+ "'courseid','student_id','last_name','first_name','initial','code','examX'. "
									+ "This is so that irrelevant columns can be ignored, such as courseid, "
									+ "student_id, initial, and code.");
						}
					});

			{
				final Label l = new Label(parent, SWT.NONE);
				l.setAlignment(SWT.RIGHT);
				l.setText("Roster File:");

				m_RosterFileText = new Text(parent, SWT.BORDER);
				m_RosterFileText.setLayoutData(new GridData(SWT.FILL,
						SWT.CENTER, true, false, 1, 1));
			}

			m_RosterComposite = new Composite(parent, SWT.NONE);
			final GridLayout gl_m_RosterComposite = new GridLayout(3, false);
			gl_m_RosterComposite.marginWidth = 0;
			gl_m_RosterComposite.marginHeight = 0;
			m_RosterComposite.setLayout(gl_m_RosterComposite);
			m_RosterComposite.setLayoutData(new GridData(SWT.FILL, SWT.FILL,
					false, false, 1, 1));

			m_BrowseRosterFileButton = new Button(m_RosterComposite, SWT.NONE);
			m_BrowseRosterFileButton.setText("Browse");

			m_RosterHelpButton = new Button(m_RosterComposite, SWT.NONE);
			m_RosterHelpButton.setText("?");
			new Label(m_RosterComposite, SWT.NONE);

			m_BrowseRosterFileButton
					.addSelectionListener(new DefaultedSelectionListener()
					{
						@Override
						public void widgetSelected(final SelectionEvent e)
						{
							final String path = m_DialogFactory
									.askForFile(SWT.OPEN,
											getRosterFileExtensions(),
											getRosterFileDescriptions(),
											"Open Roster File of Lastname, Firstname, Username");

							if (path != null)
							{
								m_RosterFileText.setText(path);
							}
						}
					});

			m_RosterHelpButton
					.addSelectionListener(new DefaultedSelectionListener()
					{
						@Override
						public void widgetSelected(final SelectionEvent e)
						{
							Message.setInfo("This is a file that contains three columns: Lastname, Firstname, and Username. "
									+ "This list will be used to match the lastname and firstname from the grades file to a username.");
						}
					});
			m_GrepLabel = new Label(parent, SWT.NONE);
			m_GrepLabel.setText("Filter Rows:");
			m_GrepLabel.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER,
					false, false, 1, 1));
			m_GrepLabel.setVisible(false);

			m_GrepText = new Text(parent, SWT.BORDER);
			m_GrepText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true,
					false, 1, 1));
			m_GrepText.setVisible(false);
			m_GrepText.addModifyListener(new ModifyListener()
			{
				@Override
				public void modifyText(final ModifyEvent e)
				{
					grepOutput(m_GridData, m_GridSelections,
							m_GrepText.getText());
				}
			});

			m_LoadSaveComposite = new Composite(parent, SWT.NONE);
			m_LoadSaveComposite.setLayoutData(new GridData(SWT.FILL, SWT.FILL,
					false, false, 1, 1));
			final GridLayout gl_m_LoadSaveComposite = new GridLayout(2, false);
			gl_m_LoadSaveComposite.marginWidth = 0;
			gl_m_LoadSaveComposite.marginHeight = 0;
			m_LoadSaveComposite.setLayout(gl_m_LoadSaveComposite);

			m_LoadButton = new Button(m_LoadSaveComposite, SWT.PUSH);
			m_LoadButton.setLayoutData(new GridData(SWT.CENTER, SWT.CENTER,
					true, false, 1, 1));
			m_LoadButton.setText("Load");

			m_SaveButton = new Button(m_LoadSaveComposite, SWT.CENTER);
			m_SaveButton.setLayoutData(new GridData(SWT.LEFT, SWT.CENTER, true,
					false, 1, 1));
			m_SaveButton.setText("Save");

			m_LoadButton.addSelectionListener(new DefaultedSelectionListener()
			{
				@Override
				public void widgetSelected(final SelectionEvent e)
				{
					if (m_GradeFileText.getText().isEmpty())
					{
						Message.setError("Input file required.");
						return;
					}
					if (m_RosterFileText.getText().isEmpty())
					{
						Message.setError("Roster file required.");
						return;
					}
					final PersonContainer users = new PersonContainer();

					try
					{
						users.open(m_RosterFileText.getText());
					}
					catch (final Exception ex)
					{
						Message.setError(ex.getMessage());
						return;
					}

					try
					{
						loadGrades(m_GradeFileText.getText(), users);
					}
					catch (final Exception ex)
					{
						ex.printStackTrace();
						Message.setError(ex.getMessage());
						return;
					}
					m_GrepLabel.setVisible(true);
					m_GrepText.setVisible(true);
				}
			});

			m_SaveButton.addSelectionListener(new DefaultedSelectionListener()
			{
				@Override
				public void widgetSelected(final SelectionEvent e)
				{
					final String savePath = m_DialogFactory.askForFile(
							SWT.SAVE, getOutputFileExtensions(),
							getOutputFileDescriptions(), "Save As",
							"uploadformat.csv");

					if (savePath != null)
					{
						try
						{
							saveGrades(m_GridData, m_GridSelections, savePath);
						}
						catch (final Exception ex)
						{
							ex.printStackTrace();
							Message.setError(ex.getMessage());
						}
					}
				}
			});

			m_OutputGrid = new Grid(parent, SWT.BORDER | SWT.V_SCROLL);
			m_OutputGrid.setLayoutData(new GridData(SWT.FILL, SWT.FILL, false,
					true, 3, 1));
			m_OutputGrid.setRowsResizeable(true);
			m_OutputGrid.setHeaderVisible(true);
			m_OutputGrid.setCellSelectionEnabled(true);
			m_OutputGrid.setColumnScrolling(true);

			gridColumn_5 = new GridColumn(m_OutputGrid, SWT.CHECK);
			// gridColumn_5.setText("Save");
			gridColumn_5.setWidth(40);

			gridColumn_1 = new GridColumn(m_OutputGrid, SWT.NONE);
			gridColumn_1.setText("Lastname");
			gridColumn_1.setWidth(150);

			gridColumn_2 = new GridColumn(m_OutputGrid, SWT.NONE);
			gridColumn_2.setText("Firstname");
			gridColumn_2.setWidth(150);

			gridColumn_3 = new GridColumn(m_OutputGrid, SWT.NONE);
			gridColumn_3.setText("Username");
			gridColumn_3.setWidth(150);

			gridColumn_4 = new GridColumn(m_OutputGrid, SWT.NONE);
			gridColumn_4.setText("Grade");
			gridColumn_4.setWidth(80);

			makeEditable(m_OutputGrid, m_GridData);
			grepOutput(m_GridData, m_GridSelections, m_GrepText.getText());
		}
	}

	public String[] getGradeFileDescriptions()
	{
		return new String[] { "CSV File (*.csv)", "Text File (*.txt)" };
	}

	public String[] getGradeFileExtensions()
	{
		return new String[] { "*.csv", "*.txt" };
	}

	public String[] getOutputFileDescriptions()
	{
		return new String[] { "CSV File (*.csv)" };
	}

	public String[] getOutputFileExtensions()
	{
		return new String[] { "*.csv" };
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

	public String[] getRosterFileDescriptions()
	{
		return new String[] { "CSV File (*.csv)" };
	}

	public String[] getRosterFileExtensions()
	{
		return new String[] { "*.csv" };
	}

	public void grepOutput(final List<String[]> p_Data,
			final List<Boolean> p_Selections, final String p_Chars)
	{
		final UIJob job = new UIJob("Append output")
		{
			@Override
			public IStatus runInUIThread(final IProgressMonitor monitor)
			{
				for (final GridItem item : m_OutputGrid.getItems())
				{
					item.dispose();
				}
				m_OutputGrid.layout(true, true);

				Integer y = 0;
				for (final String[] line : p_Data)
				{
					if (match(line, p_Chars))
					{
						gridItem = new GridItem(m_OutputGrid, SWT.NONE);

						Integer x = 0;
						// TODO CHECK line.length >= m_CheckColumn
						for (Integer i = 0; i <= line.length; i++)
						{
							if (m_CheckColumn == i)
							{
								gridItem.setChecked(m_CheckColumn,
										m_GridSelections.get(y));
								gridItem.setData("check", y);
							}
							else
							{
								gridItem.setText(i, line[x]);
								gridItem.setData(i.toString(), new Point(x, y));
								x++;
							}
						}
					}
					y++;
				}
				return Status.OK_STATUS;
			}
		};
		job.setPriority(Job.INTERACTIVE);
		job.schedule();
	}

	private void loadGrades(final String p_GradesFile,
			final PersonContainer p_RosterModel) throws IOException
	{
		m_GridData.clear();
		m_GridSelections.clear();
		clearOutput();

		final IAbstractReader reader = getReader(p_GradesFile);
		final RawColumnReorderModel reorder = getReorderModel(p_GradesFile);

		reader.open(p_GradesFile);

		// final Job job = new Job("Processing")
		// {
		//
		// @Override
		// protected IStatus run(final IProgressMonitor monitor)
		// {
		String line;
		try
		{
			while ((line = reader.readLine()) != null)
			{
				// if (monitor.isCanceled())
				// {
				// return Status.CANCEL_STATUS;
				// }
				if (reorder != null)
				{
					line = reorder.formatLine(line);
				}

				final List<String> csvLine = new ArrayList<String>(
						Arrays.asList(line.split(" ")));

				final String username = p_RosterModel.getUsername(csvLine);
				csvLine.add(username);
				// if (reorder != null && false)
				// {
				// moveUsernameColumn(csvLine);
				// }
				// else
				// {
				try
				{
					final String tmp = csvLine.get(2);
					csvLine.set(2, csvLine.get(3));
					csvLine.set(3, tmp);
				}
				catch (final Exception e)
				{
					log.warn("Couldn't swap columns: " + e.getMessage());
				}
				// }
				if (!username.isEmpty())
				{
					p_RosterModel.remove(username);
				}

				m_GridData.add(csvLine.toArray(new String[] {}));
				m_GridSelections.add(true);
			}
			for (final Person p : p_RosterModel.getContents())
			{
				m_GridData.add(new String[] { p.getLastname(),
						p.getFirstname(), p.getUsername(), "" });
				m_GridSelections.add(false);
			}
		}
		catch (final IOException e)
		{
			e.printStackTrace();
			Message.setError(e.getMessage());
			// return Status.CANCEL_STATUS;
		}
		//
		// return Status.OK_STATUS;
		// }
		// };
		// job.setPriority(Job.LONG);
		// job.addJobChangeListener(new IJobChangeListener()
		// {
		//
		// @Override
		// public void aboutToRun(final IJobChangeEvent event)
		// {
		//
		// }
		//
		// @Override
		// public void awake(final IJobChangeEvent event)
		// {
		//
		// }
		//
		// @Override
		// public void done(final IJobChangeEvent event)
		// {
		reader.close();
		// try
		// {
		// }
		// catch (final IOException e)
		// {
		// e.printStackTrace();
		// }
		grepOutput(m_GridData, m_GridSelections, m_GrepText.getText());
		Message.setInfo("Files loaded.");
		// }
		//
		// @Override
		// public void running(final IJobChangeEvent event)
		// {
		//
		// }
		//
		// @Override
		// public void scheduled(final IJobChangeEvent event)
		// {
		//
		// }
		//
		// @Override
		// public void sleeping(final IJobChangeEvent event)
		// {
		//
		// }
		// });
		// job.schedule();

	}

	private void makeEditable(final Grid p_Grid, final List<String[]> p_Data)
	{
		final GridEditor editor = new GridEditor(p_Grid);
		p_Grid.addMouseListener(new MouseAdapter()
		{
			@Override
			public void mouseDown(final MouseEvent e)
			{
				final Control oldEditor = editor.getEditor();
				if (oldEditor != null)
				{
					oldEditor.dispose();
				}

				final Point clickPoint = new Point(e.x, e.y);
				final GridItem item = p_Grid.getItem(clickPoint);
				final Point cell = p_Grid.getCell(clickPoint);
				if (item == null || cell == null)
				{
					return;
				}

				// Handle check box
				if (p_Grid.getColumn(cell.x).getStyle() == SWT.CHECK)
				{
					m_GridSelections.set((Integer) item.getData("check"),
							item.getChecked(m_CheckColumn));
					return;
				}

				// The control that will be the editor must be a child of
				// the Table
				final Text newEditor = new Text(p_Grid, SWT.MULTI | SWT.BORDER
						| SWT.WRAP);
				newEditor.setText(item.getText(cell.x));
				newEditor.setFocus();
				newEditor.setSelection(newEditor.getText().length());
				newEditor.addFocusListener(new FocusListener()
				{
					@Override
					public void focusGained(final FocusEvent e)
					{

					}

					@Override
					public void focusLost(final FocusEvent e)
					{
						item.setText(cell.x, newEditor.getText());
						final Point dataIndex = (Point) item
								.getData(new Integer(cell.x).toString());
						final String row[] = p_Data.get(dataIndex.y);
						row[dataIndex.x] = newEditor.getText();
						p_Data.set(dataIndex.y, row);
						for (final String[] str : m_GridData)
						{
							for (final String s : str)
							{
								System.out.print(s + "\t");
							}
							System.out.println();
						}
						newEditor.dispose();
					}
				});
				newEditor.addKeyListener(new KeyListener()
				{
					@Override
					public void keyPressed(final KeyEvent e)
					{
						if (e.keyCode == 13)
						{
							item.setText(cell.x, newEditor.getText());
							final Point dataIndex = (Point) item
									.getData(new Integer(cell.x).toString());
							final String row[] = p_Data.get(dataIndex.y);
							row[dataIndex.x] = newEditor.getText();
							p_Data.set(dataIndex.y, row);
							for (final String[] str : m_GridData)
							{
								for (final String s : str)
								{
									System.out.print(s + "\t");
								}
								System.out.println();
							}
							newEditor.dispose();
						}
					}

					@Override
					public void keyReleased(final KeyEvent e)
					{
					}
				});
				editor.setEditor(newEditor, item, cell.x);
				editor.grabHorizontal = true;
				editor.grabVertical = true;
			}
		});
	}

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

	// private void moveUsernameColumn(final List<String> line)
	// {
	// final String username = line.get(line.size() - 1);
	//
	// for (int i = 0; i < line.size(); i++)
	// {
	// try
	// {
	// String col = line.get(i);
	// col = col.split(",")[0];
	// final Matcher m = Pattern.compile("^([A-Z])$").matcher(col);
	// if (m.find())
	// {
	// line.set(line.size() - 1, line.get(i + 1));
	// line.set(i + 1, username);
	// return;
	// }
	// }
	// catch (final Exception e)
	// {
	// m_GridData.add(new String[] { e.getMessage(), "", "", "" });
	// return;
	// }
	// }
	// }

	private void saveGrades(final List<String[]> p_Data,
			final List<Boolean> p_Selection, final String p_Path)
			throws IOException
	{
		new File(p_Path).getParentFile().getAbsoluteFile().mkdir();
		new File(p_Path).createNewFile();

		final CSVWriter writer = new CSVWriter(new PrintWriter(p_Path));

		Integer y = 0;
		for (final String[] line : p_Data)
		{
			if (p_Selection.get(y))
			{
				writer.writeNext(line);
			}
			y++;
		}
		writer.close();
		Message.setInfo("Saved output to '" + p_Path + "'");
	}

	// public void showOutput(final List<String[]> p_Data)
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
	// for (final String[] line : p_Data)
	// {
	// gridItem = new GridItem(m_OutputGrid, SWT.NONE);
	//
	// Integer i = 0;
	// for (final String col : line)
	// {
	// gridItem.setText(i, col);
	// gridItem.setData(i.toString(), col);
	// // gridItem.s
	// i++;
	// }
	// }
	// return Status.OK_STATUS;
	// }
	// };
	// job.setPriority(Job.INTERACTIVE);
	// job.schedule();
	// }

	/**
	 * Passing the focus request to the viewer's control.
	 */
	@Override
	public void setFocus()
	{
	}

	// public List<String[]> simpleGrep(final List<String[]> p_Data,
	// final String p_Chars)
	// {
	// final List<String[]> data = new ArrayList<String[]>();
	// for (final String[] line : p_Data)
	// {
	// boolean match = false;
	// for (final String col : line)
	// {
	// if (col.toLowerCase().indexOf(p_Chars.toLowerCase()) != -1)
	// {
	// match = true;
	// break;
	// }
	// }
	//
	// if (match)
	// {
	// data.add(line);
	// }
	// }
	//
	// return data;
	// }

	public void test() throws Exception
	{
		final PersonContainer p_RosterModel = new PersonContainer();

		p_RosterModel.open("/Users/mark/Documents/exam1-roster.csv");

		final String p_GradesFile = "/Users/mark/Documents/exam1-grades.txt";
		final IAbstractReader reader = getReader(p_GradesFile);
		final RawColumnReorderModel reorder = getReorderModel(p_GradesFile);

		reader.open(p_GradesFile);
		String line;
		while ((line = reader.readLine()) != null)
		{
			if (reorder != null)
			{
				line = reorder.formatLine(line);
			}
			// System.out.println(line);

			// final List<String> csvLine = new ArrayList<String>(
			// Arrays.asList(line.split(" ")));
			//
			// final String username = p_RosterModel.getUsername(csvLine);
			// csvLine.add(username);
			// if (reorder != null)
			// {
			// moveUsernameColumn(csvLine);
			// }
			// else
			// {
			// final String tmp = csvLine.get(2);
			// csvLine.set(2, csvLine.get(3));
			// csvLine.set(3, tmp);
			// }
			// if (!username.isEmpty())
			// {
			// p_RosterModel.remove(username);
			// }
			//
			// String tmp = "";
			// for (String item : csvLine)
			// {
			// if (tmp.isEmpty())
			// tmp = item;
			// else
			// tmp += " - " + item;
			// }
			// log.debug(tmp);
		}
		// for (final Person p : p_RosterModel.getContents())
		// {
		// m_GridData.add(new String[] { p.getLastname(), p.getFirstname(),
		// p.getUsername(), "" });
		// m_GridSelections.add(false);
		// }
	}

}