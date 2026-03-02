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
        // Declare and initialize the array with a size of 7
        String[] lines = new String[7];

        lines[0] = String.join(" ", "  *** ", " ***** ");
        lines[1] = String.join(" ", " ** ** ", " ** ");
        lines[2] = String.join(" ", "** **", "** ");
        lines[3] = String.join(" ", "** **", " ***** ");
        lines[4] = String.join(" ", "** **", "    ** ");
        lines[5] = String.join(" ", " ** ** ", " ** ** ");
        lines[6] = String.join(" ", "  *** ", " ***** ");

        // Use a for-each loop to print each line
        for (String line : lines) {
            System.out.println(line);
        }
    }
}