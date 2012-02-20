package grade_formatter.views;

import grade_formatter.models.interfaces.IGradeEntry;
import grade_formatter.util.IEventThrower;

import java.util.List;

public interface IGradeCleanupView extends IEventThrower, ICommonView
{
	public enum Events
	{
		INPUT_ROSTER_FILE_CLICKED,
		INPUT_ROSTER_FILE_EDITED,
		INPUT_GRADE_FILE_CLICKED,
		INPUT_GRADE_FILE_EDITED,
		LOAD_CLICKED,
		SAVE_CLICKED
	}

	public abstract void appendLog(String p_Text);

	public abstract String getGradeFilePath();

	public abstract String getRosterFilePath();

	public abstract Boolean getSearchEnabled();

	public abstract void setGradeFilePath(final String p_FilePath);

	public abstract void setInput(List<IGradeEntry> p_Input);

	public abstract void setRosterFilePath(final String p_FilePath);

	public abstract void setSearchEnabled(Boolean p_Enabled);
}
