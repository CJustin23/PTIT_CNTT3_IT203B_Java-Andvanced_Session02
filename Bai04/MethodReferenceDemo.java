package Bai04;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
public class MethodReferenceDemo {
    public static void main(String[] args) {
        List<User> users = Arrays.asList(
                new User("An"),
                new User("Bình"),
                new User("Chi")
        );
        System.out.println("Danh sách tên người dùng:");
        users.stream()
                .map(User::getName)
                .forEach(System.out::println);
        System.out.println("\nIn lại tên:");
        users.stream()
                .map(User::getName)
                .forEach(System.out::println);
        User newUser = createUser(User::new);
        System.out.println("\nNgười dùng mới được tạo: " + newUser.getName());
        System.out.println("\nVí dụ static method reference:");
        int maxNumber = findMax(7, 15, Math::max);
        System.out.println("Số lớn nhất là: " + maxNumber);
    }
    public static User createUser(Supplier<User> supplier) {
        return supplier.get();
    }
    public static int findMax(int a, int b, java.util.function.IntBinaryOperator operator) {
        return operator.applyAsInt(a, b);
    }
}

