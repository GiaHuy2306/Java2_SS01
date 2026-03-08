package Ex05;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        User2 user = new User2();

        try {
            System.out.print("Nhập tuổi: ");
            int age = Integer.parseInt(sc.nextLine());

            user.setAge(age);

            System.out.println("Tuổi hợp lệ: " + user.getAge());

        } catch (InvalidAgeException e) {
            System.out.println("Lỗi nghiệp vụ: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Vui lòng nhập số hợp lệ!");
        }
        sc.close();
    }
}
