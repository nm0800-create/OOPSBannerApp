/**
-* 00PSBannerApp UC1 OOPS Banner Display Application
*
* This class demonstrates a simple Java application that displays the Object
* Oriented Programming System OOPS acronym to the console.
*
* @author Developer
* @version 1.0
**/
import java.util.HashMap;
import java.util.Map;

public class OOPSBannerApp {

    /* -----------------------------------
       Character Pattern Storage (MODEL)
       ----------------------------------- */
    static class CharacterPattern {
        private String[] pattern;

        public CharacterPattern(String[] pattern) {
            this.pattern = pattern;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    /* -----------------------------------
       HashMap for Pattern Management
       ----------------------------------- */
    static class PatternRepository {
        private static final Map<Character, CharacterPattern> patternMap = new HashMap<>();

        static {
            // O - 5 rows, 7 chars wide
            patternMap.put('O', new CharacterPattern(new String[]{
                    "  *** ",
                    " * * ",
                    " * * ",
                    " * * ",
                    "  *** "
            }));

            // P - FIXED: Now has exactly 5 rows to match others
            patternMap.put('P', new CharacterPattern(new String[]{
                    " ***** ",
                    " * *",
                    " ***** ",
                    " * ",
                    " * "
            }));

            // S - 5 rows, 7 chars wide
            patternMap.put('S', new CharacterPattern(new String[]{
                    "  **** ",
                    " * ",
                    "  *** ",
                    "     * ",
                    " **** "
            }));
        }

        public static CharacterPattern getPattern(char ch) {
            return patternMap.get(Character.toUpperCase(ch));
        }
    }

    /* -----------------------------------
       Banner Rendering Logic (VIEW)
       ----------------------------------- */
    public static void renderBanner(String text) {
        int height = 5;

        for (int row = 0; row < height; row++) {
            StringBuilder line = new StringBuilder();

            for (char ch : text.toCharArray()) {
                CharacterPattern cp = PatternRepository.getPattern(ch);

                if (cp != null) {
                    line.append(cp.getPattern()[row]).append("  ");
                } else {
                    // Handles spaces or unknown characters gracefully
                    line.append("       "); 
                }
            }
            System.out.println(line.toString());
        }
    }

    /* -----------------------------------
       MAIN METHOD
       ----------------------------------- */
    public static void main(String[] args) {
        // You can change this text to any combination of O, P, and S
        String bannerText = "OOPS";
        renderBanner(bannerText);
    }
}