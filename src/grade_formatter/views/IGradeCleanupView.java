package grade_formatter.views;

import grade_formatter.models.TableData;

import java.util.List;

public interface IGradeCleanupView
{
	public enum Events
	{
		INPUT_ROSTER_FILE_CLICKED,
		INPUT_GRADE_FILE_CLICKED,
		LOAD_CLICKED,
		SEARCH_TYPED,
		OUTPUT_FILE_CLICKED
	}

	public abstract String getGradeFile();

	public abstract String getRosterFile();

	public abstract Boolean getSearchEnabled();

	public abstract void setGradeFile(final String p_FilePath);

	public abstract void setInput(List<TableData> p_Input);

	public abstract void setRosterFile(final String p_FilePath);

	public abstract void setSearchEnabled(Boolean p_Enabled);
}
