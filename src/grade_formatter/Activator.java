package grade_formatter;

import org.eclipse.jface.resource.ImageDescriptor;
import org.eclipse.ui.plugin.AbstractUIPlugin;
import org.osgi.framework.BundleContext;

/**
 * The activator class controls the plug-in life cycle
 */
public class Activator extends AbstractUIPlugin
{

	// The shared instance
	private static Activator		plugin;

	// The plug-in ID
	public static final String		PLUGIN_ID			= "grade_formatter";						//$NON-NLS-1$
	private static final String		ICON_CHECKED_PATH	= "icons/16x16-checked.png";
	private static final String		ICON_UNCHECKED_PATH	= "icons/16x16-unchecked.png";
	private static final String		ICON_GOOD_PATH		= "icons/15x15-good.png";
	private static final String		ICON_OK_PATH		= "icons/15x15-ok.png";
	private static final String		ICON_BAD_PATH		= "icons/15x15-bad.png";

	public static ImageDescriptor	ICON_CHECKED		= getImageDescriptor(ICON_CHECKED_PATH);
	public static ImageDescriptor	ICON_UNCHECKED		= getImageDescriptor(ICON_UNCHECKED_PATH);
	public static ImageDescriptor	ICON_GOOD			= getImageDescriptor(ICON_GOOD_PATH);
	public static ImageDescriptor	ICON_OK				= getImageDescriptor(ICON_OK_PATH);
	public static ImageDescriptor	ICON_BAD			= getImageDescriptor(ICON_BAD_PATH);

	/**
	 * Returns the shared instance
	 * 
	 * @return the shared instance
	 */
	public static Activator getDefault()
	{
		return plugin;
	}

	/**
	 * Returns an image descriptor for the image file at the given plug-in
	 * relative path
	 * 
	 * @param path
	 *            the path
	 * @return the image descriptor
	 */
	public static ImageDescriptor getImageDescriptor(final String path)
	{
		return imageDescriptorFromPlugin(PLUGIN_ID, path);
	}

	/**
	 * The constructor
	 */
	public Activator()
	{
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * org.eclipse.ui.plugin.AbstractUIPlugin#start(org.osgi.framework.BundleContext
	 * )
	 */
	@Override
	public void start(final BundleContext context) throws Exception
	{
		super.start(context);
		plugin = this;
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * org.eclipse.ui.plugin.AbstractUIPlugin#stop(org.osgi.framework.BundleContext
	 * )
	 */
	@Override
	public void stop(final BundleContext context) throws Exception
	{
		plugin = null;
		super.stop(context);
	}
}
