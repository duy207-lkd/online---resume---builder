package Model;

public class Person {
	private String fullName;
	private String email;
	private String phone;
	private String location;
	
	
	// Constructor đầy đủ
	public Person(String fullName,String email,String phone,String location) {
		this.fullName = fullName;
		this.email = email;
		this.location = location;
		this.phone = phone;
	}
	
	//Constructor rỗng
	public Person() {
		
	}
	// các getter
	public String getFullName() {
		return fullName;
	}
	public String getEmail() {
		return email;
	}
	public String getPhone() {
		return phone;
	}
	public String getLocation() {
		return location;
	}
	
	// các setter
	public void setFullName(String fullName) { 
		this.fullName = fullName;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public void setLocation(String location) {
		this.location = location;
	}

	// kiểm tra tên và email có rỗng không
	public boolean isValid() {
		return fullName != null && !fullName.trim().isEmpty() 
				&& email != null && !email.trim().isEmpty();
	//trim() dùng để xóa khoảng trắng 2 bên đầu chuỗi nếu người dùng gõ toàn khoảng trắng
		}
	public void display() {
		System.out.println(" Họ tên : " + fullName);
		System.out.println(" Email : " + email);
		System.out.println(" SĐT : " + phone);
		System.out.println(" Địa chỉ : " + location);
	}
}