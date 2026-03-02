/**
-* 00PSBannerApp UC1 OOPS Banner Display Application
*
* This class demonstrates a simple Java application that displays the Object
* Oriented Programming System OOPS acronym to the console.
*
* @author Developer
* @version 1.0
*/
import java.util.HashMap;
import java.util.Map;

public class OopsBannerApp {

    /* ------------------------------
       Static Inner Class
       ------------------------------ */
    static class CharacterPattern {
        private char character;
        private String[] pattern;

        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    /* ------------------------------
       Character Pattern Map
       ------------------------------ */
    static class CharacterPatternMap {
        // ERROR FIX: Added missing Map/HashMap imports and generic types
        private static final Map<Character, CharacterPattern> patternMap = new HashMap<>();

        static {
            // Letter O (Standardized to 7 characters wide)
            patternMap.put('O', new CharacterPattern('O', new String[]{
                    "  *** ",
                    " * * ",
                    " * * ",
                    " * * ",
                    "  *** "
            }));

            // Letter P (Standardized to 7 characters wide)
            patternMap.put('P', new CharacterPattern('P', new String[]{
                    " ***** ",
                    " * *",
                    " ***** ",
                    " * ",
                    " * "
            }));

            // Letter S (Standardized to 7 characters wide)
            patternMap.put('S', new CharacterPattern('S', new String[]{
                    "  **** ",
                    " * ",
                    "  *** ",
                    "     * ",
                    " **** "
            }));
        }

        public static CharacterPattern getPattern(char ch) {
            return patternMap.get(ch);
        }
    }

    /* ------------------------------
       Banner Printer
       ------------------------------ */
    public static void printBanner(String text) {
        int height = 5; // Matches the number of rows in our String arrays

        for (int row = 0; row < height; row++) {
            StringBuilder line = new StringBuilder();
            for (char ch : text.toCharArray()) {
                CharacterPattern cp = CharacterPatternMap.getPattern(Character.toUpperCase(ch));

                if (cp != null) {
                    // Adding spacing between letters
                    line.append(cp.getPattern()[row]).append("  ");
                }
            }
            System.out.println(line);
        }
    }

    /* ------------------------------
       MAIN METHOD
       ------------------------------ */
    public static void main(String[] args) {
        printBanner("OOPS");
    }
}