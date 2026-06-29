package Model;

public class Experience extends ResumeSection {
	private String nameCompany;
	private String position; // chức vụ trong công ty
	private String starDate;
	private String endDate;
	private String description;  //mô tả công việc vd: "phat trien web với react"
	
	// Constractor
	public Experience(String position,String nameCompany,String starDate,String endDate,String description) {
		super(position);
		this.position = position;
		this.nameCompany = nameCompany;
		this.starDate = starDate;
		this.endDate = endDate;
		this.description = description;
	}
	
	// Getters
	public String getNameCompany() {
		return nameCompany;
	}
	public String getPosition() {
		return position;
	}
	public String getStartDate() {
		return starDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public String getDescription() {
		return description;
	}
	// Setters
	public void setNameCompany(String nameCompany) {
		this.nameCompany = nameCompany;
	}
	public void setPosition(String position) {
		this.position = position;
	}
	public void setStarDate(String starDate) {
		this.starDate = starDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	public void setDecscription(String description) {
		this.description = description;
	}
	@Override
	public void display() {
		System.out.println("  Công ty: " + nameCompany + " | Chức vụ: " + position);
		System.out.println("  Thời gian làm việc: " + starDate + " - " + endDate);
		if(description != null && !description.isEmpty()) {
			System.out.println("  MÔ tả công việc: " + description);
		}
	}
	@Override
	public boolean isValid() {
		return position != null && !position.trim().isEmpty()
				&& nameCompany != null && !nameCompany.trim().isEmpty();
	}
}