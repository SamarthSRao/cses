import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class rep {
    public static void main(String[] args) throws IOException {
        // Fast I/O to handle 10^6 characters
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String dna = reader.readLine();

        if (dna == null || dna.isEmpty()) {
            System.out.println(0);
            return;
        }

        int maxStreak = 1;
        int currentStreak = 1;

        // Start from the second character (index 1)
        for (int i = 1; i < dna.length(); i++) {
            // Check if the current character matches the previous one
            if (dna.charAt(i) == dna.charAt(i - 1)) {
                currentStreak++;
            } else {
                // Streak broken! Update max before resetting
                maxStreak = Math.max(maxStreak, currentStreak);
                currentStreak = 1;
            }
        }

        // Final check to see if the last streak was the longest
        maxStreak = Math.max(maxStreak, currentStreak);

        System.out.println(maxStreak);
    }
}
