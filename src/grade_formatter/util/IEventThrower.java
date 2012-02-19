package grade_formatter.util;

import java.beans.PropertyChangeListener;

public interface IEventThrower
{
	public void addPropertyChangeListener(final PropertyChangeListener listener);

	public void removePropertyChangeListener(
			final PropertyChangeListener listener);
}
