package Bai03;
public class Main {
    public static void main(String[] args) {
        Authenticatable nguoiDung = () -> "matKhauBiMat";
        System.out.println("Đã xác thực: " + nguoiDung.daXacThuc());
        System.out.println("Mật khẩu mã hóa: " + Authenticatable.maHoa(nguoiDung.layMatKhau()));
    }
}
