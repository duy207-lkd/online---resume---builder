package Model;

public class Education extends ResumeSection {
	private String nameSchool;
	private String degree; // bằng cấp
	private String major; //chuyên ngành
	private String starYear;
	private String endYear;
	private String gpa;
	
	//Constructor
	public Education(String degree,String nameSchool,String major,String starYear,String endYear,String gpa) {
		super(degree);
		this.degree = degree;
		this.nameSchool = nameSchool;
		this.major = major;
		this.starYear = starYear;
		this.endYear = endYear;
		this.gpa = gpa;
	}
	
	// Getters
	public String getNameSchool() {
		return nameSchool;
	}
	public String getDegree() {
		return degree;
	}
	public String getMajor() {
		return major;
	}
	public String getStartYear() {
		return starYear;
	}
	public String getEndYear() {
		return endYear;
	}
	public String getGpa() {
		return gpa;
	}
	
	//Setters
	public void setNameSchool(String nameSchool) {
		this.nameSchool = nameSchool;
	}
	public void setDegree(String degree) {
		this.degree = degree;
	}
	public void setMajor(String major) {
		this.major = major;
	}
	public void setStarYear(String starYear) {
		this.starYear = starYear;
	}
	public void setEndYear(String endYear) {
		this.endYear = endYear;
	}
	public void setGpa(String gpa) {
		this.gpa = gpa;
	}
	
	@Override
	public void display() {
		System.out.println("  Bằng cấp: " + degree + " | Chuyên ngành: " + major);
		System.out.println("  Trường: " + nameSchool);
		System.out.println("  Năm: " + starYear + " - " + endYear);
		if(gpa != null && !gpa.isEmpty()) {
			System.out.println("  GPA: " + gpa);
		}
	}
	@Override
	public boolean isValid() {
		return degree != null && !degree.trim().isEmpty()
				&& nameSchool != null && !nameSchool.trim().isEmpty();
	}
}