package ex06;
import Ex05.InvalidAgeException;

import java.io.IOException;
import java.util.Scanner;

public class ex06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User3 user = new User3();

        try {

            System.out.print("Nhập tên: ");
            String name = sc.nextLine();

            user.setName(name);

            // Defensive Programming
            if (user.getName() != null) {
                System.out.println("Tên người dùng: " + user.getName());
            }

            System.out.print("Nhập tuổi: ");
            int age = Integer.parseInt(sc.nextLine());

            user.setAge(age);

            UserService.processUserData(user);

        }

        catch (InvalidAgeException e) {
            Logger.logError(e.getMessage());
        }

        catch (NumberFormatException e) {
            Logger.logError("Tuổi phải là số hợp lệ!");
        }

        catch (IOException e) {
            Logger.logError("Lỗi hệ thống khi lưu file: " + e.getMessage());
        }

        finally {
            sc.close();
            System.out.println("Đã đóng tài nguyên Scanner.");
        }

        System.out.println("Chương trình kết thúc an toàn.");
    }
}
