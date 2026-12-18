import com.nulabinc.zxcvbn.Strength;
import com.nulabinc.zxcvbn.Zxcvbn;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PasswordGenerator {
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final Zxcvbn ZXCVBN = new Zxcvbn();

    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "1234567890";
    private static final String SPECIAL = "!@#$%^&*(),.<>?";

    public String generatePassword(int passwordLength, boolean includeUpper, boolean includeNumber, boolean includeSpecial) {
        StringBuilder characterPool = new StringBuilder(LOWERCASE);
        List<Character> passwordChars = new ArrayList<>();

        // Always guarantee at least one lowercase letter since it's always enabled
        passwordChars.add(LOWERCASE.charAt(RANDOM.nextInt(LOWERCASE.length())));

        if (includeUpper) {
            characterPool.append(UPPERCASE);
            passwordChars.add(UPPERCASE.charAt(RANDOM.nextInt(UPPERCASE.length())));
        }
        if (includeNumber) {
            characterPool.append(NUMBERS);
            passwordChars.add(NUMBERS.charAt(RANDOM.nextInt(NUMBERS.length())));
        }
        if (includeSpecial) {
            characterPool.append(SPECIAL);
            passwordChars.add(SPECIAL.charAt(RANDOM.nextInt(SPECIAL.length())));
        }

        if (passwordLength < passwordChars.size()) {
            throw new IllegalArgumentException("Password length must be at least " + passwordChars.size());
        }

        // Fill the remaining length from the combined pool
        while (passwordChars.size() < passwordLength) {
            int randomIndex = RANDOM.nextInt(characterPool.length());
            passwordChars.add(characterPool.charAt(randomIndex));
        }

        // Shuffle securely so guaranteed characters aren't stuck at the front
        Collections.shuffle(passwordChars, RANDOM);

        StringBuilder password = new StringBuilder(passwordLength);
        for (char c : passwordChars) {
            password.append(c);
        }
        return password.toString();
    }

    public Strength evaluateStrength(String password) {
        return ZXCVBN.measure(password);
    }
}