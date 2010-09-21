/**
 * 
 */
package grade_formatter.util;

import grade_formatter.ApplicationWorkbenchWindowAdvisor;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Status;
import org.eclipse.jface.action.IStatusLineManager;
import org.eclipse.swt.widgets.Display;
import org.eclipse.ui.progress.UIJob;

/**
 * @author mckelvym
 * 
 */
public class Message
{
	public enum MessageType
	{
		ERROR, INFO
	};

	public static void set(final MessageType p_Type, final String p_Message)
	{
		new UIJob("Awaiting user response")
		{
			@Override
			public IStatus runInUIThread(final IProgressMonitor p_Monitor)
			{
				DialogFactory dialogFactory;
				final IStatusLineManager manager = ApplicationWorkbenchWindowAdvisor.configurer
						.getActionBarConfigurer().getStatusLineManager();
				switch (p_Type)
				{
					case INFO:
						dialogFactory = new DialogFactory(Display.getDefault()
								.getActiveShell(), "Information");
						manager.setMessage(p_Message);
						dialogFactory.outputMessage(p_Message);
						break;
					case ERROR:
						dialogFactory = new DialogFactory(Display.getDefault()
								.getActiveShell(), "Error");
						manager.setMessage(p_Message);
						dialogFactory.outputError(p_Message);
						break;
				}
				return Status.OK_STATUS;
			}
		}.schedule();
	}

	public static void setError(final String p_Message)
	{
		Message.set(MessageType.ERROR, p_Message);
	}

	public static void setInfo(final String p_Message)
	{
		Message.set(MessageType.INFO, p_Message);
	}
}
