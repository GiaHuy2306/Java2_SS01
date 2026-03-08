import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Nhập tổng số người dùng: ");
            int totalUsers = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập số nhóm muốn chia: ");
            int groups = Integer.parseInt(sc.nextLine());

            // Vùng nguy hiểm
            int peoplePerGroup = totalUsers / groups;

            System.out.println("Mỗi nhóm có: " + peoplePerGroup + " người");
        }
        catch (ArithmeticException e) {
            System.out.println("Không thể chia cho 0!");
        }
        catch (NumberFormatException e) {
            System.out.println("Vui lòng nhập số hợp lệ!");
        }

        System.out.println("Done");
        sc.close();
    }
}
