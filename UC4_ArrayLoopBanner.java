/**
 * UC4 - Array & Loops
 * Prints the OOPS banner using String array and loop
 */
public class UC4_ArrayLoopBanner {

    public static void main(String[] args) {

        String[] banner = {
            String.join(" ", "*****", "*****", "*****", "*****"),
            String.join(" ", "*   *", "*   *", "*   *", "*   *"),
            String.join(" ", "*   *", "*   *", "*   *", "*   *"),
            String.join(" ", "*   *", "*   *", "*****", "*****"),
            String.join(" ", "*   *", "*   *", "*   *", "*   *"),
            String.join(" ", "*   *", "*   *", "*   *", "*   *"),
            String.join(" ", "*****", "*****", "*   *", "*****")
        };

        for (String line : banner) {
            System.out.println(line);
        }
    }
}