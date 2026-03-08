package ex06;

import java.io.IOException;

public class UserService {

    // Method C
    public static void saveToFile(User3 user) throws IOException {

        System.out.println("Đang lưu dữ liệu người dùng vào file...");

        // giả lập lỗi ghi file
        throw new IOException("Không thể ghi dữ liệu vào file!");
    }

    // Method B
    public static void processUserData(User3 user) throws IOException {

        System.out.println("Đang xử lý dữ liệu người dùng...");

        saveToFile(user);
    }
}
