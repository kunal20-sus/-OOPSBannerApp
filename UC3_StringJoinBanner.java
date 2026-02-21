/**
 * UC3 - Use String.join()
 * Prints the OOPS banner using String.join instead of string concatenation
 */
public class UC3_StringJoinBanner {

    public static void main(String[] args) {

        System.out.println(String.join(" ",
                "*****", "*****", "*****", "*****"));

        System.out.println(String.join(" ",
                "*", "   *", "*", "   *", "*", "   *", "*", "   *"));

        System.out.println(String.join(" ",
                "*", "   *", "*", "   *", "*", "   *", "*", "   *"));

        System.out.println(String.join(" ",
                "*", "   *", "*", "   *", "*****", "*****"));

        System.out.println(String.join(" ",
                "*", "   *", "*", "   *", "*", "   *", "*", "   *"));

        System.out.println(String.join(" ",
                "*", "   *", "*", "   *", "*", "   *", "*", "   *"));

        System.out.println(String.join(" ",
                "*****", "*****", "*", "   *", "*****"));
    }
}