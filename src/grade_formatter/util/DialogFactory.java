package grade_formatter.util;

import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.jface.viewers.ListViewer;
import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.DirectoryDialog;
import org.eclipse.swt.widgets.FileDialog;
import org.eclipse.swt.widgets.MessageBox;
import org.eclipse.swt.widgets.Shell;

public final class DialogFactory 
{
	/**
	 * The shell that dialogs should have as a "parent".
	 */
	private Shell m_Shell;
	/**
	 * The default title for dialog windows.
	 */
	private final String m_ShellTitle;
	
	public class ChosenFile
	{
		public String path;
		public Integer filterIndex;
	}
	
	/**
	 * Create a new wizard factory to which dialogs will be attached to the specified shell.
	 * @param p_Shell Dialogs will be "children" of this shell.
	 */
	public DialogFactory(Shell p_Shell, String p_ShellTitle){
		m_Shell = p_Shell;
		m_ShellTitle = p_ShellTitle;
	}
	
	/**
	 * Show a FileDialog to the user that has filter extensions and names set, return the result.
	 * @param requestType SWT.OPEN or SWT.SAVE
	 * @param extensions The list of allowed extensions.
	 * @param filterNames The list of descriptions for the allowed extensions.
	 * @return The filename that the user has chosen.
	 */
	public String askForFile(int requestType, String[] extensions, String[] filterNames)
	{
		final FileDialog dialog = new FileDialog(m_Shell, requestType);
		
		dialog.setFilterExtensions(extensions);
		dialog.setFilterNames(filterNames);
		return dialog.open();
	}
	
	public String askForFile(int requestType, String[] extensions, String[] filterNames, String title)
	{
		final FileDialog dialog = new FileDialog(m_Shell, requestType);
		
		dialog.setFilterExtensions(extensions);
		dialog.setFilterNames(filterNames);
		dialog.setText(title);
		return dialog.open();
	}
	
	public String askForFile(int requestType, String[] extensions, String[] filterNames, String title, String fileName)
	{
		final FileDialog dialog = new FileDialog(m_Shell, requestType);
		
		dialog.setFilterExtensions(extensions);
		dialog.setFilterNames(filterNames);
		dialog.setText(title);
		dialog.setFileName(fileName);
		return dialog.open();
	}
	
	public String askForDir(int requestType)
	{
		DirectoryDialog locationDirectory = 
			new DirectoryDialog(m_Shell, requestType);
		return locationDirectory.open();
	}
		
	/**
	 * Show a FileDialog to the user that has filter extensions and names set, return the result.
	 * @param requestType SWT.OPEN or SWT.SAVE
	 * @param extensions The list of allowed extensions.
	 * @param filterNames The list of descriptions for the allowed extensions.
	 * @return The filename that the user has chosen.
	 */
	public ChosenFile askForFileAndFilter(int requestType, String[] extensions, String[] filterNames)
	{
		final FileDialog dialog = new FileDialog(m_Shell, requestType);
		
		dialog.setFilterExtensions(extensions);
		dialog.setFilterNames(filterNames);
		ChosenFile cf = new ChosenFile();
		cf.path = dialog.open();
		cf.filterIndex = dialog.getFilterIndex();
		return cf;
	}
	
	/**
	 * Show a FileDialog to the user that has filter extensions and names set, as well as the path and
	 * a predefined filename set, return the result.
	 * @param requestType SWT.OPEN or SWT.SAVE
	 * @param extensions The list of allowed extensions.
	 * @param filterNames The list of descriptions for the allowed extensions.
	 * @param path The path to open up to initially.
	 * @param name The initial filename to use.
	 * @return The filename that the user has chosen.
	 */
	public String askForDest(int requestType, String[] extensions, String[] filterNames, 
			String path, String name)
	{
		final FileDialog dialog = new FileDialog(m_Shell, requestType);

		dialog.setFilterExtensions(extensions);
		dialog.setFilterNames(filterNames);
		dialog.setFilterPath(path);
		dialog.setFileName(name);
		return dialog.open();
	}

	/**
	 * Open an information dialog to the user displaying the given message.
	 * @param messageString The message to show to the user.
	 */
	public void outputMessage ( final String messageString )
	{
		MessageDialog.openInformation(m_Shell, m_ShellTitle, messageString);
	}
	

	/**
	 * Open an information dialog to the user displaying the given message and a customized title.
	 * @param titleString The title to display instead of the standard one.
	 * @param messageString The message to show to the user.
	 */
	public void outputMessage ( final String titleString, final String messageString )
	{
		MessageDialog.openInformation(m_Shell, titleString, messageString);
	}

	/**
	 * Open an error dialog to the user displaying the given message.
	 * @param errorString The message to show to the user.
	 */
	public void outputError ( final String errorString )
	{
		MessageDialog.openError(m_Shell, m_ShellTitle, errorString);
	}
	
	/**
	 * Open a YES/NO Question dialog to the user displaying the given message and customized title.
	 * @param titleString The title to display instead of the standard one.
	 * @param messageString The message to show to the user.
	 * @return True if user clicked yes, false if they did not click yes.
	 */
	public Boolean askYesNo(final String titleString, final String messageString)
	{
		MessageBox messageBox = new MessageBox(m_Shell, SWT.ICON_QUESTION | SWT.YES | SWT.NO);
		messageBox.setMessage(messageString);
		messageBox.setText(titleString);
		int response = messageBox.open();
		if (response == SWT.YES)
			return true;
		else
			return false;
	}
}


/**
* <p>A ListViewerController is an object that encapsulates a sub-UI composite component
* and provides methods access exported controls.  In terms of the Viewer
* portion it provides a getter for the UI widgets that are receiving updates from
* data models.  For the Controller portion it provides access to the UI widgets that
* are generating data update events.  Subclasses implement the specific getters
* to export the needed UI widgets encapsulated in the composite component, or else
* provide special event notifications that abstract the UI widgets by enapsulating them.
* Clients of such subclasses are the ones that know the data models and the UI widgets
* exported and can create mediator objects that propagate updates from model to UI
* widget or vice versa.</p>
*
* <p>The sole constructor is protected because this must be subclassed to define the
* specific mapping between business objects and UI objects.  To reiterate, this
* class does <b>not</b> know about the business models and their mapping to UI.</p>
*/
class ListViewerController
{
	/**
	 * Maximum size of the controller
	 */
	private static final int MAX_LIST_HEIGHT = 350;

	/**
	 * The ListViewer is the delegate object
	 */
    private ListViewer listComponent;

    protected ListViewerController (ListViewer theListComponent)
    {
       this.listComponent  = theListComponent;
    }

    /**
     * @return the SWT List widget contained in the viewer/controller.
     */
    public ListViewer getListComponent()
    {
    	return listComponent;
    }

    /**
     * When a change has been made to the underlying list data, the
     * viewer/controller needs to be updated.  This is done by calling
     * a refresh on the list component, and adjusting the layout
     * data (WARNING:  it believes it is generally a Grid layout!)
     */
    public void refresh()
    {
    	listComponent.refresh();
    	org.eclipse.swt.widgets.List list = listComponent.getList();
    	final Object layoutData = list.getLayoutData();
    	if ( layoutData instanceof GridData )
    	{
    		GridData gdLayoutData = (GridData) layoutData;
    		final int      nItems       = list.getItemCount();
    		gdLayoutData.heightHint = nItems == 0 ? 20 : 12 + 12*nItems;
    		if ( gdLayoutData.heightHint > MAX_LIST_HEIGHT ) gdLayoutData.heightHint = MAX_LIST_HEIGHT;
    	}
    }
    
    /**
     * Controls whether the viewer/controller as a whole is to be visible.
     * 
     * @param visibility	true iff the controller should be visible
     */
    public void setVisible ( boolean visibility )
    {
    	final Composite container = listComponent.getControl().getParent();
    	container.setVisible(visibility);
    }
}