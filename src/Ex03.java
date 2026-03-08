import java.util.Scanner;

class User {
    private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Tuổi không thể âm!");
        }
        this.age = age;
    }
}
public class Ex03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User user = new User();

        try {
            System.out.print("Nhập tuổi: ");
            int age = Integer.parseInt(sc.nextLine());

            user.setAge(age);

            System.out.println("Tuổi đã được lưu: " + user.getAge());
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
