package Service;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import Model.*;
public class FileService implements Saveable {
	@Override
	public void save(Object data,String filename) throws Exception {
		 if (!(data instanceof Resume)) throw new IllegalArgumentException("Chi ho tro luu doi tuong Resume");
	        Resume resume = (Resume) data;

	        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
	            Person p = resume.getPerson();
	            if (p != null) {
	                writer.println("PERSON");
	                writer.println(p.getFullName());
	                writer.println(p.getEmail());
	                writer.println(p.getPhone());
	                writer.println(p.getLocation());
	            }

	            writer.println("EXPERIENCES:" + resume.getExperience().size());
	            for (Experience e : resume.getExperience()) {
	                writer.println(e.getPosition());
	                writer.println(e.getNameCompany());
	                writer.println(e.getStartDate());
	                writer.println(e.getEndDate());
	                writer.println(nullToEmpty(e.getDescription()));
	            }

	            writer.println("EDUCATIONS:" + resume.getEducation().size());
	            for (Education e : resume.getEducation()) {
	                writer.println(e.getDegree());
	                writer.println(e.getNameSchool());
	                writer.println(e.getMajor());
	                writer.println(e.getStartYear());
	                writer.println(e.getEndYear());
	                writer.println(nullToEmpty(e.getGpa()));
	            }

	            writer.println("SKILLS:" + resume.getSkill().size());
	            for (Skill s : resume.getSkill()) {
	                writer.println(s.getSkillName());
	                writer.println(s.getLevel().name());
	                writer.println(nullToEmpty(s.getCategory()));
	            }

	            writer.println("TEMPLATE:" + resume.getTemplateName());
	        }
	        System.out.println(" Đã lưu CV vào file: " + filename);
	    }
	private String nullToEmpty(String s) { 
	    return s == null ? "" : s; 
	}
	@Override
    public Object load(String filename) throws Exception {
        Resume resume = new Resume();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            if ("PERSON".equals(reader.readLine())) {
                Person p = new Person();
                p.setFullName(reader.readLine());
                p.setEmail(reader.readLine());
                p.setPhone(reader.readLine());
                p.setLocation(reader.readLine());
                resume.setPerson(p);
            }

            line = reader.readLine();
            if (line != null && line.startsWith("EXPERIENCES:")) {
                int count = Integer.parseInt(line.split(":")[1]);
                for (int i = 0; i < count; i++) {
                    Experience e = new Experience(
                        reader.readLine(), reader.readLine(),
                        reader.readLine(), reader.readLine(), reader.readLine()
                    );
                    resume.addExperience(e);
                }
            }

            line = reader.readLine();
            if (line != null && line.startsWith("EDUCATIONS:")) {
                int count = Integer.parseInt(line.split(":")[1]);
                for (int i = 0; i < count; i++) {
                    Education e = new Education(
                        reader.readLine(), reader.readLine(), reader.readLine(),
                        reader.readLine(), reader.readLine(), reader.readLine()
                    );
                    resume.addEducation(e);
                }
            }

            line = reader.readLine();
            if (line != null && line.startsWith("SKILLS:")) {
                int count = Integer.parseInt(line.split(":")[1]);
                for (int i = 0; i < count; i++) {
                    Skill s = new Skill(
                        reader.readLine(),
                        Skill.Capdo.valueOf(reader.readLine()),
                        reader.readLine()
                    );
                    resume.addSkill(s);
                }
            }

            line = reader.readLine();
            if (line != null && line.startsWith("TEMPLATE:")) {
                resume.setTemplateName(line.split(":")[1]);
            }
        }
        System.out.println(" Đã tải CV từ file: " + filename);
        return resume;
    }
}