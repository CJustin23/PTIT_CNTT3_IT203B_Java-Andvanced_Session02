package Bai01;
import java.util.function.*;
public class Main {
    public static void main(String[] args) {
        User admin = new User("nguyen", "admin");
        User normal = new User("lan", "user");

        // 1. Predicate
        Predicate<User> isAdmin = user -> "admin".equals(user.getRole());
        System.out.println("Admin check: " + isAdmin.test(admin)); // true
        System.out.println("Admin check: " + isAdmin.test(normal)); // false

        // 2. Function
        Function<User, String> toUsername = User::getUsername;
        System.out.println("Username: " + toUsername.apply(admin));

        // 3. Consumer
        Consumer<User> printInfo = System.out::println;
        printInfo.accept(normal);

        // 4. Supplier
        Supplier<User> defaultUser = () -> new User("default", "user");
        System.out.println("Default user: " + defaultUser.get());
    }
}
//Lý do:
//Predicate phù hợp vì cần kiểm tra điều kiện và trả về kết quả đúng/sai.
//Function dùng để chuyển đổi từ đối tượng User sang chuỗi String (username).
//Consumer thích hợp khi chỉ thực hiện hành động (in ra console) mà không cần trả về giá trị.
//Supplier hợp lý vì tạo ra một đối tượng User mới với giá trị mặc định mà không cần tham số đầu vào.