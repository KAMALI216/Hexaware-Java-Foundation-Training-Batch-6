import java.util.Locale;

public class StringUtil {


    public static String trim(String value) {
        return value.trim();
    }


    public static String normalize(String value) {
        return value.trim().toLowerCase(Locale.ROOT);
    }


    public static String[] splitName(String name) {
        return name.trim().split("\\s+");
    }


    public static String maskPhone(String phone) {

        if (phone.length() <= 4) {
            return "*".repeat(phone.length());
        }

        return "*".repeat(phone.length() - 4)
                + phone.substring(phone.length() - 4);
    }
}