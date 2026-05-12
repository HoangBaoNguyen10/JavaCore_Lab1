
import java.util.Scanner;

public class BaiTap2_HCN {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter height: ");
		double height = scanner.nextDouble();

		System.out.println("Enter width: ");
		double width = scanner.nextDouble();

		System.out.println("Chu vi: " + (width + height) * 2);
		System.out.println("Dien tich: " + width * height);
		System.out.println("Canh nho nhat: " + Math.min(height, width));
	}
}
