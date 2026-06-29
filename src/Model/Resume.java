package Model;
import java.util.ArrayList;
import java.util.List;





public class Resume {
	private Person person;
	private List<Experience> experiences;
	private List<Education> educations;
	private List<Skill> skills;
	private String templateName;
	
	public Resume() {
		this.experiences = new ArrayList<>();
		this.educations = new ArrayList<>();
		this.skills = new ArrayList<>();
		this.templateName = "simple";
	}
	
	// Person
	public Person getPerson() {
		return person;
	}
	public void setPerson(Person person) {
		this.person = person;
	}
	
	// Experience
	public List<Experience> getExperience() {
		return experiences;
	}
	public void addExperience(Experience e) {
		this.experiences.add(e);
	}
	public boolean removeExperience(int index) {
		if(index < 0 || index >= this.experiences.size()) {
			return false;
		} else {
			this.experiences.remove(index);
			return true;
		}
	}
	
	// Education
	public List<Education> getEducation() {
		return this.educations;
	}
	public void addEducation(Education e) {
		this.educations.add(e);
		}
	public boolean removeEducation(int index) {
		if(index < 0 || index >= this.educations.size()) {
			return false;
		} else {
			this.educations.remove(index);
		return true;	
		}
	}
	
	// Skill
	public List<Skill> getSkill() {
		return this.skills;
	}
	public void addSkill(Skill s) {
		this.skills.add(s);
	}
	public boolean removeSkill(int index) {
		if(index < 0 || index >= this.skills.size()) {
			return false;
		} else {
			this.skills.remove(index);
			return true;
		}
	}
	
	// TemplateName
	public String getTemplateName() {
		return this.templateName;
	}
	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}
	
	public boolean isValid() {
		return person != null && person.isValid();
	}
	public void print() {
		if(!isValid() ) {
			System.out.println("! CV chưa có thông tin cá nhân. Vui lòng nhập Trước");
			return;
		}
		if(templateName.equals("detailed")) {
			printDetailed();
		} else {
			printSimple();
		}
	}
	private void printSimple() {
		 String line = "=".repeat(55);
	        System.out.println("\n" + line);
	        System.out.println("  CV - " + person.getFullName().toUpperCase());
	        //.toUppercase() chuyển tất cả thành chữ hoa
	        System.out.println(line);
	        person.display();

	        if (!experiences.isEmpty()) {
	            System.out.println("\n KINH NGHIỆM LÀM VIỆC ");
	            for (Experience e : experiences) e.display(); 
	        }
	        if (!educations.isEmpty()) {
	            System.out.println("\n HỌC VẤN ");
	            for (Education e : educations) e.display(); 
	        }
	        if (!skills.isEmpty()) {
	            System.out.println("\n kỸ NĂNG ");
	            for (Skill s : skills) s.display();        
	        }
	        System.out.println(line + "\n");
	}
	 private void printDetailed() {
	        String box = "*".repeat(60);
	        System.out.println("\n" + box);
	        System.out.printf("*%58s*%n", "");
	        System.out.printf("*  %-55s  *%n", " SƠ YẾU LÝ LỊCH ");
	        System.out.printf("*  %-55s  *%n", person.getFullName().toUpperCase());
	        System.out.printf("*%58s*%n", "");
	        System.out.println(box);
	        System.out.println("\n THÔNG TIN CÁ NHÂN ");
	        person.display();

	        if (!experiences.isEmpty()) {
	            System.out.println("\n KINH NGHIỆM LÀM VIỆC ");
	            for (int i = 0; i < experiences.size(); i++) {
	                System.out.println("  " + (i+1) + ".");
	                experiences.get(i).display();
	            }
	        }
	        if (!educations.isEmpty()) {
	            System.out.println("\n QUÁ TRÌNH HỌC VẤN ");
	            for (int i = 0; i < educations.size(); i++) {
	                System.out.println("  " + (i+1) + ".");
	                educations.get(i).display();
	            }
	        }
	        if (!skills.isEmpty()) {
	            System.out.println("\n KỸ NĂNG CHUYÊN MÔN ");
	            for (Skill s : skills) {
	            	s.display(); 
	            }
	        }
	        System.out.println("\n" + box + "\n");
	    }
}