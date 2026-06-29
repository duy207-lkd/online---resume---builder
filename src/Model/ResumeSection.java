package Model;

public abstract class ResumeSection {
	protected String title;
	// Constructor
	public ResumeSection(String title) {
		this.title = title;
	}

	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	
	public abstract void display();
	
	public abstract boolean isValid();
	
	@Override
	public String toString() {
		return "[" + getClass().getSimpleName() + "]" + title;
	}
}