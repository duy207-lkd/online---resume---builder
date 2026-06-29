import Model.*;
import Service.*;
import Util.InputHelper;
public class Main {
	static Resume resume = new Resume();
	static Saveable fileService;
	
public static void main(String[] args) {
	printBanner();
	System.out.println("  Chọn phương thức lưu:");
    System.out.println("  1. Lưu file txt");
    System.out.println("  2. Lưu database");
    int choice = InputHelper.readInt("  Chọn: ", 1, 2);
    if (choice == 1) {
        fileService = new FileService();
    } else {
        fileService = new DatabaseService();
    }
	boolean running = true;
	while(running) {
		printMenu();
		int chon = InputHelper.readInt(" Chọn: ",0,8);
		System.out.println();
		switch(chon) {
		case 1:
			editPersonalInfo();
			break;
		case 2:
			manageExperiences();
			break;
		case 3:
			manageEducations();
			break;
		case 4:
			manageSkills();
			break;
		case 5:
			previewResume();
			break;
		case 6:
			chooseTemplate();
			break;
		case 7:
			saveResume();
			break;
		case 8:
			loadResume();
			break;
		case 0:
			running = false;
			break;
		}
		System.out.println("\n Cảm ơn đã sử dụng Resume Builder! ");
	}
	}
static void printBanner() {
	 System.out.println("   RESUME BUILDER - OOP JAVA   ");
	    System.out.println("     TẠO CV CHUYÊN NGHIỆP        ");
}
static void printMenu() {
    String status = resume.isValid() ? "  CV: " + resume.getPerson().getFullName()
            : "  CV: (Chưa có thông tin)";
    System.out.println("\n" + status);
    System.out.println("  Template: " + resume.getTemplateName());
    System.out.println("  1. Chỉnh sửa thông tin cá nhân");
    System.out.println("  2. Quản lý kinh nghiệm làm việc (" + resume.getExperience().size() + ")");
    System.out.println("  3. Quản lý học vấn (" + resume.getEducation().size() + ")");
    System.out.println("  4. Quản lý kỹ năng (" + resume.getSkill().size() + ")");
    System.out.println("  5. Xem trước CV");
    System.out.println("  6. Chọn template");
    
    // Hiển thị đúng theo phương thức đang dùng
    if (fileService instanceof DatabaseService) {
        System.out.println("  7. Lưu CV vào database");
        System.out.println("  8. Tải CV từ database");
    } else {
        System.out.println("  7. Lưu CV ra file");
        System.out.println("  8. Tải CV từ file");
    }
    
    System.out.println("  0. Thoat");
}
static void editPersonalInfo() {
	   System.out.println(" THÔNG TIN CÁ NHÂN ");
       Person p = resume.getPerson() != null ? resume.getPerson() : new Person();

       p.setFullName(InputHelper.readLine("  Họ và tên : "));
       p.setEmail(InputHelper.readLine("  Email    : "));
       p.setPhone(InputHelper.readLine("  SĐT      : "));
       p.setLocation(InputHelper.readLine("  Địa chỉ  : "));
       resume.setPerson(p);
       System.out.println("\n   Đã lưu thông tin thành công!");
       InputHelper.pause();
}
static void manageExperiences() {
    boolean back = false;
    while (!back) {
        System.out.println("\n KINH NGHIỆM LÀM VIỆC ");
        var list = resume.getExperience();
        if (list.isEmpty()) {
            System.out.println("  (Chưa có kinh nghiệm nào)");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("  %d. %s - %s%n", i + 1, list.get(i).getPosition(), list.get(i).getNameCompany());
            }
        }
        System.out.println("\n  1. Thêm mới  2. Xóa  0. Quay lại");
        int c = InputHelper.readInt("  Chọn: ", 0, 2);
        switch (c) {
            case 1: 
            	addExperience();
            	break;
            case 2: 
            	removeExperience();
            	break;
            case 0:
            	back = true;
            	break;
        }
    }
}
static void addExperience() {
    System.out.println("\n  --- Thêm kinh nghiệm ---");
    String position  = InputHelper.readLine("  Chức vụ    : ");
    String company   = InputHelper.readLine("  Công ty    : ");
    String startDate = InputHelper.readLine("  Bắt đầu    : ");
    String endDate   = InputHelper.readLine("  Kết thúc   : ");
    String desc      = InputHelper.readLineOptional("  Mô tả");

    Experience exp = new Experience(position, company, startDate, endDate, desc);
    if (exp.isValid()) {
        resume.addExperience(exp);
        System.out.println("  Đã thêm kinh nghiệm!");
    } else {
        System.out.println("  Thông tin không hợp lệ.");
    }
    InputHelper.pause();
}
static void removeExperience() {
    if (resume.getExperience().isEmpty()) {
        System.out.println("  Chưa có kinh nghiệm nào.");
        InputHelper.pause();
        return;
    }
    int idx = InputHelper.readInt("  Nhập số thứ tự cần xóa: ", 1, resume.getExperience().size()) - 1;
    if (resume.removeExperience(idx)) {
        System.out.println("  Đã xóa.");
    }
    InputHelper.pause();
}
static void manageEducations() {
    boolean back = false;
    while (!back) {
        System.out.println("\n HỌC VẤN ");
        var list = resume.getEducation();
        if (list.isEmpty()) {
            System.out.println("  (chưa có thông tin học vấn)");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("  %d. %s - %s%n", i + 1, list.get(i).getDegree(), list.get(i).getNameSchool());
            }
        }
        System.out.println("\n  1. Thêm mới  2. Xóa  0. Quay lại");
        int c = InputHelper.readInt("  Chon: ", 0, 2);
        switch (c) {
            case 1:
            	addEducation();
            	break;
            case 2:
            	removeEducation();
            	break;
            case 0:
            	back = true;
            	break;
        }
    }
}
static void addEducation() {
    System.out.println("\n   Them hoc van ");
    String degree    = InputHelper.readLine("  Bằng cấp   : ");
    String school    = InputHelper.readLine("  Trường     : ");
    String major     = InputHelper.readLine("  Chuyên ngành: ");
    String startYear = InputHelper.readLine("  Năm bắt đầu: ");
    String endYear   = InputHelper.readLine("  Năm kết thúc: ");
    String gpa       = InputHelper.readLineOptional("  GPA/Xếp loại");

    Education edu = new Education(degree, school, major, startYear, endYear, gpa);
    if (edu.isValid()) {
        resume.addEducation(edu);
        System.out.println("  Đã thêm học vấn!");
    } else {
        System.out.println("  Thông tin không hợp lệ");
    }
    InputHelper.pause();
}
static void removeEducation() {
    if (resume.getEducation().isEmpty()) { 
    	System.out.println("  Chưa có dữ liệu."); 
    	InputHelper.pause(); 
    	return; 
    }
    int idx = InputHelper.readInt("  Nhập số thứ tự cần xóa: ", 1, resume.getEducation().size()) - 1;
    if (resume.removeEducation(idx)) System.out.println("  Đã xóa.");
    InputHelper.pause();
}
static void manageSkills() {
    boolean back = false;
    while (!back) {
        System.out.println("\n KỸ NĂNG ");
        var list = resume.getSkill();
        if (list.isEmpty()) {
            System.out.println("  (Chưa có kỹ năng nào)");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("  %d. %-25s [%s]%n", i + 1, list.get(i).getSkillName(), list.get(i).getLevel().getLabel());
            }
        }
        System.out.println("\n  1. Thêm mới  2. Xóa  0. Quay lại");
        int c = InputHelper.readInt("  Chon: ", 0, 2);
        switch (c) {
            case 1:
            	addSkill();
            	break;
            case 2:
            	removeSkill();
            	break;
            case 0:
            	back = true;
            	break;
        }
    }
}
static void addSkill() {
    System.out.println("\n   Thêm kỹ năng ");
    String name = InputHelper.readLine("  Tên kỹ năng : ");
    String cat  = InputHelper.readLineOptional("  Danh mục");

    System.out.println("  Mức độ:");
    System.out.println("    1. Cơ bản     2. Trung cấp");
    System.out.println("    3. Nâng cao   4. Chuyên gia");
    int lvl = InputHelper.readInt("  Chon: ", 1, 4);
    Skill.Capdo level = Skill.Capdo.values()[lvl - 1];

    Skill skill = new Skill(name, level, cat);
    if (skill.isValid()) {
        resume.addSkill(skill);
        System.out.println("  Đã thêm kỹ năng");
    } else {
        System.out.println("  Tên kỹ năng không được để trống");
    }
    InputHelper.pause();
}

static void removeSkill() {
    if (resume.getSkill().isEmpty()) { System.out.println("  Chưa có dữ liệu."); 
    InputHelper.pause(); 
    return; 
    }
    int idx = InputHelper.readInt("  Nhập số thứ tự cần xóa: ", 1, resume.getSkill().size()) - 1;
    if (resume.removeSkill(idx)) System.out.println("  Đã xóa");
    InputHelper.pause();
}
static void previewResume() {
    resume.print();
    InputHelper.pause();
}
static void chooseTemplate() {
    System.out.println(" CHON TEMPLATE ");
    System.out.println("  1. Simple   - đơn giản, gọn gàng");
    System.out.println("  2. Detailed - chi tiết, có đánh số");
    int c = InputHelper.readInt("  Chọn: ", 1, 2);
    resume.setTemplateName(c == 1 ? "simple" : "detailed");
    System.out.println("  Đã chọn template: " + resume.getTemplateName());
    InputHelper.pause();
}
static void saveResume() {
    if (!resume.isValid()) {
        System.out.println("  Vui lòng nhập thông tin cá nhân trước khi lưu.");
        InputHelper.pause();
        return;
    }
    try {
        if (fileService instanceof DatabaseService) {
            fileService.save(resume, ""); // database không cần tên file
        } else {
            String filename = InputHelper.readLine("  Tên file (VD: myresume.txt): ");
            if (!filename.endsWith(".txt")) filename += ".txt";
            fileService.save(resume, filename);
        }
    } catch (Exception e) {
        System.out.println("  [!] Lỗi khi lưu: " + e.getMessage());
    }
    InputHelper.pause();
}
static void loadResume() {
	 try {
	        if (fileService instanceof DatabaseService) {
	            resume = (Resume) fileService.load(""); // database không cần tên file
	        } else {
	            String filename = InputHelper.readLine("  Tên file cần tải (VD: myresume.txt): ");
	            resume = (Resume) fileService.load(filename);
	        }
	    } catch (Exception e) {
	        System.out.println("  Không thể tải: " + e.getMessage());
	    }
    InputHelper.pause();
}
}