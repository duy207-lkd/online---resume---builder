package Util;
import java.util.Scanner;
public class InputHelper {
	private static final Scanner sc = new Scanner(System.in);
	
	public static String readLine(String prompt) {
		System.out.print(prompt);
		return sc.nextLine().trim();
	}
	public static String readLineOptional(String prompt) {
		System.out.print(prompt + " (Enter để bỏ qua): "); //nếu người dùng không muốn thêm thì có thể bỏ qua vd như mô tả trong lớp main
		return sc.nextLine().trim();
	}
	public static int readInt(String prompt,int min,int max) {
		while (true) {
			System.out.print(prompt);
			try {
				int val = Integer.parseInt(sc.nextLine().trim());
				if (val >= min && val <= max) {
					return val;
				}
			} catch(NumberFormatException e) {
				System.out.println("  Vui lòng nhập số nguyên hợp lệ");
			}
		}
	}
	public static boolean readYesNo(String prompt) {
		 while (true) {
	            String input = readLine(prompt + " (y/n): ").toLowerCase();
	            //toLowerCase() chuyển chữ thành thường
	            if (input.equals("y") || input.equals("yes")) return true;
	            if (input.equals("n") || input.equals("no"))  return false;
	            System.out.println("  [!] Nhập y hoặc n");
	        }
	}
	 public static void pause() {
	        System.out.print("\n  Nhấn Enter để tiếp tục");
	        sc.nextLine();
	    }
}