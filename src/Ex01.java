import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Nhap nam sinh: ");
            String input = sc.nextLine();

            int birth = Integer.parseInt(input);
            int age = 2026 - birth;

            System.out.println("Tuoi cua ban la: " + age);
        }catch (NumberFormatException e){
            System.out.println("Ban phai nhap nam sinh la so");
        }finally {
            sc.close();
            System.out.println("Done");
        }
    }
}
