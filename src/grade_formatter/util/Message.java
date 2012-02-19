package grade_formatter.util;

import org.apache.log4j.Logger;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Status;
import org.eclipse.jface.action.IStatusLineManager;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.ui.IEditorPart;
import org.eclipse.ui.IViewPart;
import org.eclipse.ui.IWorkbenchPage;
import org.eclipse.ui.IWorkbenchPart;
import org.eclipse.ui.PlatformUI;
import org.eclipse.ui.progress.UIJob;

/**
 * @author mckelvym
 * 
 */
public class Message
{
	private static final Logger	log	= Logger.getLogger(Message.class);

	public static void set(final MessageType p_Type, final String p_Message)
	{
		new UIJob("Awaiting user response")
		{
			@Override
			public IStatus runInUIThread(final IProgressMonitor p_Monitor)
			{
				// IStatusLineManager manager =
				// ApplicationWorkbenchWindowAdvisor.configurer
				// .getActionBarConfigurer().getStatusLineManager();
				final IWorkbenchPage activePage = PlatformUI.getWorkbench()
						.getActiveWorkbenchWindow().getActivePage();
				IStatusLineManager manager = null;
				if (activePage != null)
				{
					final IWorkbenchPart activePart = activePage
							.getActivePart();

					if (activePart instanceof IViewPart)
					{
						manager = ((IViewPart) activePart).getViewSite()
								.getActionBars().getStatusLineManager();
					}
					else if (activePart instanceof IEditorPart)
					{
						manager = ((IEditorPart) activePart).getEditorSite()
								.getActionBars().getStatusLineManager();
					}
				}

				switch (p_Type)
				{
					case INFO:
						manager.setMessage(null, p_Message);
						MessageDialog.openInformation(ViewUtil.getShell(),
								"Information", p_Message);
						break;
					case ERROR:
						if (manager != null)
						{
							manager.setMessage(null, p_Message);
						}
						MessageDialog.openError(ViewUtil.getShell(), "Error",
								p_Message);

						break;
				}
				return Status.OK_STATUS;
			}
		}.schedule();
	}

	public static void setError(final String p_Message)
	{
		log.error(p_Message);
		Message.set(MessageType.ERROR, p_Message);
	}

	public static void setErrorAndCloseApplication(final String p_Title,
			final String p_Message)
	{
		log.error(p_Title + ": " + p_Message);
		new UIJob(p_Title)
		{
			@Override
			public IStatus runInUIThread(final IProgressMonitor p_Monitor)
			{
				MessageDialog
						.openError(ViewUtil.getShell(), p_Title, p_Message);
				PlatformUI.getWorkbench().close();
				return Status.OK_STATUS;
			}
		}.schedule();
	}

	public static void setInfo(final String p_Message)
	{
		log.info(p_Message);
		Message.set(MessageType.INFO, p_Message);
	}
}
