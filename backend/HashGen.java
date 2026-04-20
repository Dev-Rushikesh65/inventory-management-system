import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class HashGen {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        System.out.println("ADMIN HASH: " + encoder.encode("admin123"));
        System.out.println("STAFF HASH: " + encoder.encode("staff123"));
    }
}
