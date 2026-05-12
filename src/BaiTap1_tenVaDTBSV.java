
/*
name:HoangBao
date: 12/5/2026
 */
import java.util.Scanner;

public class BaiTap1_tenVaDTBSV {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Your name is: ");
		String name = scanner.nextLine();
		System.out.print("Your GPA is: ");
		Double gpa = scanner.nextDouble();

		System.out.println("Your name is " + name + ",gpa " + gpa);
	}
}
