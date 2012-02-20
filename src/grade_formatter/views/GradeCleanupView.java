package grade_formatter.views;

import grade_formatter.models.classes.ColumnLabelProviderAndComparator;
import grade_formatter.models.classes.GradeCleanupModel;
import grade_formatter.models.classes.GradeEntryFirstnameLabelProviderComparator;
import grade_formatter.models.classes.GradeEntryGradeLabelProviderComparator;
import grade_formatter.models.classes.GradeEntryLastnameLabelProviderComparator;
import grade_formatter.models.classes.GradeEntrySelectedLabelProviderComparator;
import grade_formatter.models.classes.GradeEntryUsernameLabelProviderComparator;
import grade_formatter.models.classes.GradeEntryViewerComparator;
import grade_formatter.models.interfaces.IGradeEntry;
import grade_formatter.models.interfaces.IViewerComparatorDynamic;
import grade_formatter.presenters.GradeCleanupPresenter;
import grade_formatter.presenters.GradeEntryFirstnameEditor;
import grade_formatter.presenters.GradeEntryGradeEditor;
import grade_formatter.presenters.GradeEntryLastnameEditor;
import grade_formatter.presenters.GradeEntrySelectedEditor;
import grade_formatter.presenters.GradeEntryUsernameEditor;
import grade_formatter.util.Message;
import grade_formatter.util.ViewUtil;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

import org.apache.log4j.Logger;
import org.eclipse.jface.viewers.ArrayContentProvider;
import org.eclipse.jface.viewers.EditingSupport;
import org.eclipse.jface.viewers.TableViewer;
import org.eclipse.jface.viewers.TableViewerColumn;
import org.eclipse.jface.viewers.Viewer;
import org.eclipse.jface.viewers.ViewerFilter;
import org.eclipse.swt.SWT;
import org.eclipse.swt.events.KeyAdapter;
import org.eclipse.swt.events.KeyEvent;
import org.eclipse.swt.events.ModifyEvent;
import org.eclipse.swt.events.ModifyListener;
import org.eclipse.swt.events.MouseAdapter;
import org.eclipse.swt.events.MouseEvent;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Table;
import org.eclipse.swt.widgets.Text;
import org.eclipse.ui.part.ViewPart;

public class GradeCleanupView extends ViewPart implements IGradeCleanupView
{
	public static final String				ID	= "grade_formatter.view";
	private static final Logger				log	= Logger.getLogger(GradeCleanupView.class
														.toString());

	protected final PropertyChangeSupport	m_PropertyChangeSupport;
	protected Button						m_BrowseGradeFileButton;
	protected Text							m_GradeFileText;
	protected Button						m_GradeHelpButton;

	protected Button						m_BrowseRosterFileButton;
	protected Text							m_RosterFileText;
	protected Button						m_RosterHelpButton;

	protected Label							m_SearchLabel;
	protected Text							m_SearchText;

	protected Composite						m_ButtonsComposite;
	protected Button						m_LoadButton;

	protected Table							m_Table;
	protected TableViewer					m_TableViewer;

	protected Button						m_SaveButton;
	private Composite						m_BottomComposite;
	private Text							m_LogText;

	public GradeCleanupView()
	{
		m_PropertyChangeSupport = new PropertyChangeSupport(this);
		new GradeCleanupPresenter(GradeCleanupModel.class, this);
	}

	@Override
	public void addPropertyChangeListener(final PropertyChangeListener listener)
	{
		m_PropertyChangeSupport.addPropertyChangeListener(listener);
	}

	@Override
	public void appendLog(final String p_Text)
	{
		m_LogText.append(p_Text + "\n");
	}

	/**
	 * This is a callback that will allow us to create the viewer and initialize
	 * it.
	 */
	@Override
	public void createPartControl(final Composite p_Parent)
	{
		p_Parent.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));
		p_Parent.setLayout(new GridLayout(1, false));

		m_ButtonsComposite = new Composite(p_Parent, SWT.NONE);
		final GridLayout gl_m_ButtonsComposite = new GridLayout(4, false);
		gl_m_ButtonsComposite.marginHeight = 0;
		m_ButtonsComposite.setLayout(gl_m_ButtonsComposite);
		m_ButtonsComposite.setLayoutData(new GridData(SWT.FILL, SWT.CENTER,
				true, false, 1, 1));

		final Label m_GradeLabel = new Label(m_ButtonsComposite, SWT.NONE);
		m_GradeLabel.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER, false,
				false, 1, 1));
		m_GradeLabel.setAlignment(SWT.RIGHT);
		m_GradeLabel.setText("Grade File:");

		m_GradeFileText = new Text(m_ButtonsComposite, SWT.BORDER);
		m_GradeFileText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true,
				false, 1, 1));

		m_BrowseGradeFileButton = new Button(m_ButtonsComposite, SWT.PUSH);
		m_BrowseGradeFileButton.setLayoutData(new GridData(SWT.FILL,
				SWT.CENTER, false, false, 1, 1));
		m_BrowseGradeFileButton.setText("&Browse");

		m_GradeHelpButton = new Button(m_ButtonsComposite, SWT.NONE);
		m_GradeHelpButton.setLayoutData(new GridData(SWT.FILL, SWT.CENTER,
				false, false, 1, 1));
		m_GradeHelpButton.setText("?");

		final Label m_RosterLabel = new Label(m_ButtonsComposite, SWT.NONE);
		m_RosterLabel.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER, false,
				false, 1, 1));
		m_RosterLabel.setAlignment(SWT.RIGHT);
		m_RosterLabel.setText("Roster File:");

		m_RosterFileText = new Text(m_ButtonsComposite, SWT.BORDER);
		m_RosterFileText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true,
				false, 1, 1));

		m_BrowseRosterFileButton = new Button(m_ButtonsComposite, SWT.NONE);
		m_BrowseRosterFileButton.setLayoutData(new GridData(SWT.FILL,
				SWT.CENTER, false, false, 1, 1));
		m_BrowseRosterFileButton.setText("&Browse");

		m_RosterHelpButton = new Button(m_ButtonsComposite, SWT.NONE);
		m_RosterHelpButton.setLayoutData(new GridData(SWT.FILL, SWT.CENTER,
				false, false, 1, 1));
		m_RosterHelpButton.setText("?");

		m_SearchLabel = new Label(m_ButtonsComposite, SWT.NONE);
		m_SearchLabel.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER, false,
				false, 1, 1));
		m_SearchLabel.setText("Search:");
		m_SearchLabel.setVisible(false);

		m_SearchText = new Text(m_ButtonsComposite, SWT.BORDER);
		m_SearchText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true,
				false, 1, 1));
		m_SearchText.setVisible(false);

		m_LoadButton = new Button(m_ButtonsComposite, SWT.PUSH);
		m_LoadButton.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, false,
				false, 1, 1));
		m_LoadButton.setText("&Load");
		new Label(m_ButtonsComposite, SWT.NONE);

		/**
		 * Create the table with a viewer.
		 */
		final Composite m_TableComposite = new Composite(p_Parent, SWT.NONE);
		m_TableComposite.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true,
				true, 1, 1));
		final GridLayout gl_m_TableComposite = new GridLayout(1, false);
		gl_m_TableComposite.marginHeight = 0;
		m_TableComposite.setLayout(gl_m_TableComposite);

		m_TableViewer = new TableViewer(m_TableComposite, SWT.V_SCROLL
				| SWT.BORDER | SWT.FULL_SELECTION);

		m_Table = m_TableViewer.getTable();
		m_Table.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));
		final GradeEntryViewerComparator viewerComparator = new GradeEntryViewerComparator();

		/**
		 * Setup the columns, their label providers, and the editors.
		 */
		final Integer checkColumnWidth = 20;
		final Integer lastnameColumnWidth = 150;
		final Integer firstnameColumnWidth = 150;
		final Integer usernameColumnWidth = 150;
		final Integer gradeColumnWidth = 80;

		try
		{
			createTableViewerColumn(m_TableViewer, "", checkColumnWidth, true,
					true, GradeEntrySelectedLabelProviderComparator.class,
					viewerComparator, GradeEntrySelectedEditor.class);

			createTableViewerColumn(m_TableViewer, "Last Name",
					lastnameColumnWidth, true, true,
					GradeEntryLastnameLabelProviderComparator.class,
					viewerComparator, GradeEntryLastnameEditor.class);

			createTableViewerColumn(m_TableViewer, "First Name",
					firstnameColumnWidth, true, true,
					GradeEntryFirstnameLabelProviderComparator.class,
					viewerComparator, GradeEntryFirstnameEditor.class);

			createTableViewerColumn(m_TableViewer, "Username",
					usernameColumnWidth, true, true,
					GradeEntryUsernameLabelProviderComparator.class,
					viewerComparator, GradeEntryUsernameEditor.class);

			createTableViewerColumn(m_TableViewer, "Grade", gradeColumnWidth,
					true, true, GradeEntryGradeLabelProviderComparator.class,
					viewerComparator, GradeEntryGradeEditor.class);
		}
		catch (final Exception e)
		{
			log.error("Couldn't create table column.", e);
			throw new RuntimeException(e);
		}

		m_Table.setHeaderVisible(true);
		m_Table.setLinesVisible(true);

		m_TableViewer.setContentProvider(ArrayContentProvider.getInstance());
		m_TableViewer.setComparator(viewerComparator);
		m_TableViewer.addFilter(new ViewerFilter()
		{
			@Override
			public boolean select(final Viewer p_Viewer,
					final Object p_ParentElement, final Object p_Element)
			{
				if (p_Element instanceof IGradeEntry)
				{
					final IGradeEntry data = (IGradeEntry) p_Element;
					final String[] tokens = m_SearchText.getText()
							.toLowerCase().split(" ");

					Boolean match = false;
					for (final String token : tokens)
					{
						if (data.getFirstnameLower().contains(token)
								|| data.getLastnameLower().contains(token)
								|| data.getUsernameLower().contains(token))
						{
							match = true;
							continue;
						}
						else
						{
							match = false;
							break;
						}
					}

					return match;
				}
				return false;
			}
		});

		m_BottomComposite = new Composite(p_Parent, SWT.NONE);
		m_BottomComposite.setLayout(new GridLayout(2, false));
		m_BottomComposite.setLayoutData(new GridData(SWT.FILL, SWT.FILL, false,
				false, 1, 1));

		m_LogText = new Text(m_BottomComposite, SWT.BORDER | SWT.READ_ONLY
				| SWT.WRAP | SWT.V_SCROLL | SWT.MULTI);
		final GridData gd_m_LogText = new GridData(SWT.FILL, SWT.CENTER, true,
				false, 1, 1);
		gd_m_LogText.heightHint = 80;
		m_LogText.setLayoutData(gd_m_LogText);

		m_SaveButton = new Button(m_BottomComposite, SWT.CENTER);
		m_SaveButton.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER, false,
				false, 1, 1));
		m_SaveButton.setText("&Save");

		m_SaveButton.addSelectionListener(new SelectionAdapter()
		{
			@Override
			public void widgetSelected(final SelectionEvent e)
			{
				m_PropertyChangeSupport.firePropertyChange(
						Events.SAVE_CLICKED.toString(), null, null);
			}
		});

		m_GradeFileText.addKeyListener(new KeyAdapter()
		{

			/*
			 * (non-Javadoc)
			 * @see
			 * org.eclipse.swt.events.KeyAdapter#keyReleased(org.eclipse.swt
			 * .events.KeyEvent)
			 */
			@Override
			public void keyReleased(final KeyEvent e)
			{
				m_PropertyChangeSupport.firePropertyChange(
						Events.INPUT_GRADE_FILE_EDITED.toString(), null, null);
			}
		});

		m_GradeFileText.addMouseListener(new MouseAdapter()
		{

			/*
			 * (non-Javadoc)
			 * @see
			 * org.eclipse.swt.events.MouseAdapter#mouseDown(org.eclipse.swt
			 * .events.MouseEvent)
			 */
			@Override
			public void mouseDown(final MouseEvent e)
			{
				if (m_GradeFileText.getText().isEmpty())
				{
					m_PropertyChangeSupport.firePropertyChange(
							Events.INPUT_GRADE_FILE_CLICKED.toString(), null,
							null);
				}
			}
		});

		m_BrowseGradeFileButton.addSelectionListener(new SelectionAdapter()
		{
			@Override
			public void widgetSelected(final SelectionEvent e)
			{
				m_PropertyChangeSupport.firePropertyChange(
						Events.INPUT_GRADE_FILE_CLICKED.toString(), null, null);
			}
		});

		m_GradeHelpButton.addSelectionListener(new SelectionAdapter()
		{
			@Override
			public void widgetSelected(final SelectionEvent e)
			{
				Message.setInfo("This is a file that has the first line containing columns labeled: "
						+ "'last_name','first_name','examX'.");
			}
		});

		m_RosterFileText.addKeyListener(new KeyAdapter()
		{

			/*
			 * (non-Javadoc)
			 * @see
			 * org.eclipse.swt.events.KeyAdapter#keyReleased(org.eclipse.swt
			 * .events.KeyEvent)
			 */
			@Override
			public void keyReleased(final KeyEvent e)
			{
				m_PropertyChangeSupport.firePropertyChange(
						Events.INPUT_ROSTER_FILE_EDITED.toString(), null, null);
			}
		});

		m_RosterFileText.addMouseListener(new MouseAdapter()
		{

			/*
			 * (non-Javadoc)
			 * @see
			 * org.eclipse.swt.events.MouseAdapter#mouseDown(org.eclipse.swt
			 * .events.MouseEvent)
			 */
			@Override
			public void mouseDown(final MouseEvent e)
			{
				if (m_RosterFileText.getText().isEmpty())
				{
					m_PropertyChangeSupport.firePropertyChange(
							Events.INPUT_ROSTER_FILE_CLICKED.toString(), null,
							null);
				}
			}
		});

		m_BrowseRosterFileButton.addSelectionListener(new SelectionAdapter()
		{
			@Override
			public void widgetSelected(final SelectionEvent e)
			{
				m_PropertyChangeSupport.firePropertyChange(
						Events.INPUT_ROSTER_FILE_CLICKED.toString(), null, null);
			}
		});

		m_RosterHelpButton.addSelectionListener(new SelectionAdapter()
		{
			@Override
			public void widgetSelected(final SelectionEvent e)
			{
				Message.setInfo("This is a file that contains three columns: Lastname, Firstname, and Username."
						+ "This list will be used to match the lastname and firstname from the grades file to a username.");
			}
		});

		m_SearchText.addModifyListener(new ModifyListener()
		{
			@Override
			public void modifyText(final ModifyEvent e)
			{
				m_TableViewer.refresh();
			}
		});

		m_LoadButton.addSelectionListener(new SelectionAdapter()
		{
			@Override
			public void widgetSelected(final SelectionEvent e)
			{
				m_PropertyChangeSupport.firePropertyChange(
						Events.LOAD_CLICKED.toString(), null, null);
			}
		});
	}

	protected void createTableViewerColumn(
			final TableViewer m_TableViewer,
			final String p_Title,
			final Integer p_Width,
			final Boolean p_Resizeable,
			final Boolean p_Moveable,
			final Class<? extends ColumnLabelProviderAndComparator<IGradeEntry>> p_LabelProviderAndComparator,
			final IViewerComparatorDynamic p_ViewerComparator,
			final Class<? extends EditingSupport> p_EditingSupport)
			throws InstantiationException, IllegalAccessException,
			IllegalArgumentException, SecurityException,
			InvocationTargetException, NoSuchMethodException
	{
		final TableViewerColumn viewerColumn = new TableViewerColumn(
				m_TableViewer, SWT.NONE);
		viewerColumn.getColumn().setText(p_Title);
		viewerColumn.getColumn().setWidth(p_Width);
		viewerColumn.getColumn().setResizable(p_Resizeable);
		viewerColumn.getColumn().setMoveable(p_Moveable);

		final ColumnLabelProviderAndComparator<IGradeEntry> labelProviderAndComparator = p_LabelProviderAndComparator
				.newInstance();

		viewerColumn.setLabelProvider(labelProviderAndComparator);
		if (p_ViewerComparator != null)
		{
			p_ViewerComparator.getComparators().put(p_Title,
					labelProviderAndComparator);
			viewerColumn.getColumn().addSelectionListener(
					new SelectionAdapter()
					{

						/*
						 * (non-Javadoc)
						 * @see
						 * org.eclipse.swt.events.SelectionAdapter#widgetSelected
						 * (org.eclipse.swt.events.SelectionEvent)
						 */
						@Override
						public void widgetSelected(final SelectionEvent e)
						{
							p_ViewerComparator.setColumn(p_Title);
							final int dir = p_ViewerComparator.getDirection();
							m_TableViewer.getTable().setSortDirection(dir);
							m_TableViewer.getTable().setSortColumn(
									viewerColumn.getColumn());
							m_TableViewer.refresh();
						}
					});
		}
		if (p_EditingSupport != null)
		{
			viewerColumn.setEditingSupport(p_EditingSupport.getConstructor(
					TableViewer.class).newInstance(m_TableViewer));
		}
	}

	@Override
	public String getGradeFilePath()
	{
		return m_GradeFileText.getText();
	}

	@Override
	public String getRosterFilePath()
	{
		return m_RosterFileText.getText();
	}

	@Override
	public Boolean getSearchEnabled()
	{
		return m_SearchText.getVisible();
	}

	@Override
	public void removePropertyChangeListener(
			final PropertyChangeListener listener)
	{
		m_PropertyChangeSupport.removePropertyChangeListener(listener);
	}

	/**
	 * Passing the focus request to the viewer's control.
	 */
	@Override
	public void setFocus()
	{
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.views.IGradeCleanupView#setGradeFile(java.lang.String)
	 */
	@Override
	public void setGradeFilePath(final String p_FilePath)
	{
		final Point selection = m_GradeFileText.getSelection();
		m_GradeFileText.setText(p_FilePath);
		try
		{
			m_GradeFileText.setSelection(selection);
		}
		catch (final Exception e)
		{
			log.warn("Unable to update selection.", e);
		}
	}

	@Override
	public void setInput(final List<IGradeEntry> p_Input)
	{
		if (p_Input == null)
		{
			m_TableViewer.setInput(new IGradeEntry[0]);
		}
		else
		{
			m_TableViewer.setInput(p_Input.toArray(new IGradeEntry[0]));
		}
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * grade_formatter.views.IGradeCleanupView#setRosterFile(java.lang.String)
	 */
	@Override
	public void setRosterFilePath(final String p_FilePath)
	{
		final Point selection = m_RosterFileText.getSelection();
		m_RosterFileText.setText(p_FilePath);
		try
		{
			m_RosterFileText.setSelection(selection);
		}
		catch (final Exception e)
		{
			log.warn("Unable to update selection.", e);
		}
	}

	@Override
	public void setSearchEnabled(final Boolean p_Enabled)
	{
		m_SearchLabel.setVisible(p_Enabled);
		m_SearchText.setVisible(p_Enabled);
	}

	@Override
	public void showErrorDialog(final String p_Message)
	{
		ViewUtil.showErrorDialog(p_Message);
	}

	@Override
	public String showFilePathPrompt(final String p_Title,
			final String p_Message, final String p_FilterPath)
	{
		return ViewUtil.showFilePathPrompt(p_Title, p_Message, p_FilterPath);
	}

	@Override
	public String showFilePrompt(final String p_Title, final int p_Style)
	{
		return ViewUtil.showFilePrompt(p_Title, p_Style);
	}

	@Override
	public String showFilePrompt(final String p_Title, final int p_Style,
			final String[] p_FilterNames, final String[] p_FilterExtensions,
			final String p_FilterPath)
	{
		return ViewUtil.showFilePrompt(p_Title, p_Style, p_FilterNames,
				p_FilterExtensions, p_FilterPath);
	}

	@Override
	public void showInfoDialog(final String p_Message)
	{
		ViewUtil.showInfoDialog(p_Message);
	}

	@Override
	public String[] showMultiFilePrompt(final String p_Title)
	{
		return ViewUtil.showMultiFilePrompt(p_Title);
	}

	@Override
	public String[] showMultiFilePrompt(final String p_Title,
			final String[] p_FilterNames, final String[] p_FilterExtensions,
			final String p_FilterPath)
	{
		return ViewUtil.showMultiFilePrompt(p_Title, p_FilterNames,
				p_FilterExtensions, p_FilterPath);
	}
}