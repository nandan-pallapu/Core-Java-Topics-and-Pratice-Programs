public class StringCompareTo {
    public static void main(String[] args) {
        String s1 = "bad";
        String s2 = "good";
        int result = s1.compareTo(s2);

        if (result == 0) {
            System.out.println("Both strings are equal.");
        } else if (result < 0) {
            System.out.println("\"" + s1 + "\" comes before \"" + s2 + "\" in dictionary order.");
        } else {
            System.out.println("\"" + s1 + "\" comes after \"" + s2 + "\" in dictionary order.");
        }
    }
}
