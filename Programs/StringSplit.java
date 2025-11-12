public class StringSplit {
    public static void main(String[] args) {
        String s3 = "mysorepalace";
        String[] parts = s3.split("palace");

        System.out.println("Split parts:");
        for (String part : parts) {
            System.out.println(part);
        }
    }
}
