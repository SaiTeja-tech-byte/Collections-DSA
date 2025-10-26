package intermediateProblem;
import java.util.*;

public class StrongPassword {

    public static int minimumNumber(int n, String password) {
        HashMap<String, Boolean> map = new HashMap<>();
        map.put("digit", false);
        map.put("lower", false);
        map.put("upper", false);
        map.put("special", false);

        String specialChars = "!@#$%^&*()-+";

        for (char ch : password.toCharArray()) {
            if (Character.isDigit(ch)) map.put("digit", true);
            else if (Character.isLowerCase(ch)) map.put("lower", true);
            else if (Character.isUpperCase(ch)) map.put("upper", true);
            else if (specialChars.indexOf(ch) != -1) map.put("special", true);
        }

        int missingTypes = 0;
        for (boolean present : map.values()) {
            if (!present) missingTypes++;
        }

        // Password must be at least 6 characters long
        int lengthShortfall = Math.max(0, 6 - n);

        return Math.max(missingTypes, lengthShortfall);
    }

    public static void main(String[] args) {
        String password = "ABCDEF";
        int result = minimumNumber(password.length(), password);
        System.out.println("Characters to add = " + result);
    }
}
