package Service;

import Model.*;
import java.sql.*;

public class DatabaseService implements Saveable {

    // Thông tin kết nối
	private static final String URL = 
		    "jdbc:sqlserver://localhost:59626;databaseName=ResumeDB;trustServerCertificate=true";
		private static final String USER = "javauser";
		private static final String PASS = "123456";
    // Lấy kết nối database
		private Connection getConnection() throws SQLException {
		    return DriverManager.getConnection(URL, USER, PASS);
		}

    @Override
    public void save(Object data, String filename) throws Exception {
        if (!(data instanceof Resume)) throw new IllegalArgumentException("Chi ho tro Resume");
        Resume resume = (Resume) data;
        
        Connection conn = getConnection();
        
        // Xóa dữ liệu cũ trước khi lưu mới
        conn.createStatement().executeUpdate("DELETE FROM Skill");
        conn.createStatement().executeUpdate("DELETE FROM Education");
        conn.createStatement().executeUpdate("DELETE FROM Experience");
        conn.createStatement().executeUpdate("DELETE FROM Person");

        // Lưu Person
        Person p = resume.getPerson();
        if (p != null) {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Person (fullName,email,phone,location) VALUES (?,?,?,?)"
            );
            ps.setString(1, p.getFullName());
            ps.setString(2, p.getEmail());
            ps.setString(3, p.getPhone());
            ps.setString(4, p.getLocation());
            ps.executeUpdate();
        }

        // Lưu Experience
        for (Experience e : resume.getExperience()) {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Experience (position,company,startDate,endDate,description) VALUES (?,?,?,?,?)"
            );
            ps.setString(1, e.getPosition());
            ps.setString(2, e.getNameCompany());
            ps.setString(3, e.getStartDate());
            ps.setString(4, e.getEndDate());
            ps.setString(5, e.getDescription());
            ps.executeUpdate();
        }

        // Lưu Education
        for (Education e : resume.getEducation()) {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Education (degree,school,major,startYear,endYear,gpa) VALUES (?,?,?,?,?,?)"
            );
            ps.setString(1, e.getDegree());
            ps.setString(2, e.getNameSchool());
            ps.setString(3, e.getMajor());
            ps.setString(4, e.getStartYear());
            ps.setString(5, e.getEndYear());
            ps.setString(6, e.getGpa());
            ps.executeUpdate();
        }

        // Lưu Skill
        for (Skill s : resume.getSkill()) {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO Skill (skillName,level,category) VALUES (?,?,?)"
            );
            ps.setString(1, s.getSkillName());
            ps.setString(2, s.getLevel().name());
            ps.setString(3, s.getCategory());
            ps.executeUpdate();
        }

        conn.close();
        System.out.println(" Da luu CV vao database!");
    }

    @Override
    public Object load(String filename) throws Exception {
        Resume resume = new Resume();
        Connection conn = getConnection();

        // Load Person
        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM Person");
        if (rs.next()) {
            Person p = new Person();
            p.setFullName(rs.getString("fullName"));
            p.setEmail(rs.getString("email"));
            p.setPhone(rs.getString("phone"));
            p.setLocation(rs.getString("location"));
            resume.setPerson(p);
        }

        // Load Experience
        rs = conn.createStatement().executeQuery("SELECT * FROM Experience");
        while (rs.next()) {
            Experience e = new Experience(
                rs.getString("position"), rs.getString("company"),
                rs.getString("startDate"), rs.getString("endDate"),
                rs.getString("description")
            );
            resume.addExperience(e);
        }

        // Load Education
        rs = conn.createStatement().executeQuery("SELECT * FROM Education");
        while (rs.next()) {
            Education e = new Education(
                rs.getString("degree"), rs.getString("school"),
                rs.getString("major"), rs.getString("startYear"),
                rs.getString("endYear"), rs.getString("gpa")
            );
            resume.addEducation(e);
        }

        // Load Skill
        rs = conn.createStatement().executeQuery("SELECT * FROM Skill");
        while (rs.next()) {
            Skill s = new Skill(
                rs.getString("skillName"),
                Skill.Capdo.valueOf(rs.getString("level")),
                rs.getString("category")
            );
            resume.addSkill(s);
        }

        conn.close();
        System.out.println(" Da tai CV tu database!");
        return resume;
    }
}