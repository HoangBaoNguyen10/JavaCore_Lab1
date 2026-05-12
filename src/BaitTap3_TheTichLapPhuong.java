import java.util.Scanner;

public class BaitTap3_TheTichLapPhuong {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Nhap vao mot canh hinh lap phuong: ");
		double canh = scanner.nextDouble();
		System.out.println("The tich hinh lap phuong la: " + Math.pow(canh, 3));
	}
}
