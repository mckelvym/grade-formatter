package grade_formatter.views;

import grade_formatter.util.IEventThrower;

/**
 * @author mark
 */
public interface ICommonView extends IEventThrower
{
	/**
	 * Show an error dialog to the user with the given message.
	 * 
	 * @param p_Message
	 */
	public void showErrorDialog(final String p_Message);

	/**
	 * Shows an open directory dialog.
	 * 
	 * @param p_Title
	 * @param p_Message
	 *            The message to display.
	 * @param p_FilterPath
	 *            Default system-dependent filter path to start in, or null.
	 * @return
	 */
	public String showFilePathPrompt(final String p_Title, String p_Message,
			String p_FilterPath);

	/**
	 * Show a file prompt with the given title and style (OPEN | SAVE)
	 * 
	 * @param p_Title
	 * @param p_Style
	 * @return
	 */
	public String showFilePrompt(final String p_Title, final int p_Style);

	/**
	 * 
	 * @param p_Title
	 * @param p_Style
	 *            OPEN or SAVE
	 * @param p_FilterNames
	 *            Allowed file type descriptions.
	 * @param p_FilterExtensions
	 *            Allowed file type extensions.
	 * @param p_FilterPath
	 *            Default system-dependent filter path to start in, or null.
	 * @return
	 */
	public String showFilePrompt(final String p_Title, final int p_Style,
			final String[] p_FilterNames, final String[] p_FilterExtensions,
			String p_FilterPath);

	/**
	 * Show an information dialog to the user with the given message.
	 * 
	 * @param p_Message
	 */
	public void showInfoDialog(final String p_Message);

	/**
	 * File dialog for selecting multiple files.
	 * 
	 * @param p_Title
	 * @return
	 */
	public String[] showMultiFilePrompt(final String p_Title);

	/**
	 * File dialog for selecting multiple files.
	 * 
	 * @param p_Title
	 * @param p_FilterNames
	 *            Allowed file type descriptions.
	 * @param p_FilterExtensions
	 *            Allowed file type extensions.
	 * @param p_FilterPath
	 *            Default system-dependent filter path to start in, or null.
	 * @return
	 */
	public String[] showMultiFilePrompt(final String p_Title,
			final String[] p_FilterNames, final String[] p_FilterExtensions,
			String p_FilterPath);
}
