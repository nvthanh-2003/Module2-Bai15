package LopIllegalTriangleException;

import java.util.Scanner;

public class TriangleChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Nhập vào 3 cạnh của tam giác:");
            System.out.print("Cạnh a: ");
            double a = scanner.nextDouble();
            System.out.print("Cạnh b: ");
            double b = scanner.nextDouble();
            System.out.print("Cạnh c: ");
            double c = scanner.nextDouble();

            checkTriangle(a, b, c);

            System.out.println("Chúc mừng! Đây là 3 cạnh của một tam giác hợp lệ.");

        } catch (IllegalTriangleException e) {
            System.err.println("Lỗi logic tam giác: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Lỗi nhập liệu: Vui lòng nhập vào một số thực hợp lệ.");
        } finally {
            scanner.close();
        }
    }
    public static void checkTriangle(double a, double b, double c) throws IllegalTriangleException {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalTriangleException("Các cạnh của tam giác phải là số dương.");
        }

        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalTriangleException("Tổng 2 cạnh phải lớn hơn cạnh còn lại.");
        }
    }
}
