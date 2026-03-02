/**
-* 00PSBannerApp UC1 OOPS Banner Display Application
*
* This class demonstrates a simple Java application that displays the Object
* Oriented Programming System OOPS acronym to the console.
*
* @author Developer
* @version 1.0
*/
public class OopsBannerApp {
    public static void main(String[] args) {
        // The array can be declared inside the method
        String[] banner = {
            String.join("", " ** ", "** ", "  ** ", " *** "),
            String.join("", "* * ", "* * ", "* * ", "* * "),
            String.join("", "* * ", "* * ", "* * ", "* "),
            String.join("", "* * ", "* * ", "** ", " *** "),
            String.join("", "* * ", "* * ", "* ", "      * "),
            String.join("", "* * ", "* * ", "* ", "* * "),
            String.join("", " ** ", "** ", "* ", "   *** ")
        };

        // The loop must be inside a method
        for (String line : banner) { 
            System.out.println(line);
        }
    }
}