/**
 * 
 */
package grade_formatter.models.classes;

import java.util.Comparator;

import org.eclipse.jface.viewers.ColumnLabelProvider;

/**
 * @author mark
 * @param <T>
 * 
 */
public abstract class ColumnLabelProviderAndComparator<T> extends
		ColumnLabelProvider implements Comparator<T>
{

}
