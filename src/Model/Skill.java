package Model;

public class Skill extends ResumeSection {
	//tạo lớp enum
	public enum Capdo {
		BEGINNER("Cơ bản"),
		INTERMEDIATE("Trung cấp"),
		ADVANCED("Nâng cao"),
		EXPERT("Chuyên gia");
		
		//thuộc tính của lớp enum
		private final String label;
		//constructor
		Capdo(String label) {
			this.label = label;
		}
		public String getLabel() {
			return label;
		}
	}
	
	private String skillName;
	private Capdo level; // tạo đối tượng level có kiểu Capdo
	private String category; // công cụ
	
	public Skill(String skillName,Capdo level,String category) {
		super(skillName);
		this.skillName= skillName;
		this.level = level;
		this.category = category;
	}
	
	public String getSkillName() {
		return skillName;
	}
	public Capdo getLevel() {
		return level;
	}
	public String getCategory() {
		return category;
	}
	private String hienthilevel() {
		switch(level) {
		case BEGINNER:
			return level.getLabel();
		case INTERMEDIATE:
			return level.getLabel();
		case ADVANCED:
			return level.getLabel();
		case EXPERT:
			return level.getLabel();
		default:
			return " ";
		}
	}
	@Override
	public void display() {
		System.out.printf("   %-25s %s %s%n",skillName,hienthilevel(),category);
	}
	@Override
	public boolean isValid() {
		return skillName != null && !skillName.trim().isEmpty()
				&& level != null;
	}
}