package Bai03;
@FunctionalInterface
public interface Authenticatable {
    String layMatKhau();
    default boolean daXacThuc() {
        return layMatKhau() != null && !layMatKhau().isEmpty();
    }
    static String maHoa(String matKhau) {
        return "***" + matKhau + "***";
    }
}
