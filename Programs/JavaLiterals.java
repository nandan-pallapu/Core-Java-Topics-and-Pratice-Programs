public class JavaLiterals{
    public static void main(String[] args) {

        // Integer literal
        int intLiteral = 100;
        System.out.println("Integer Literal: " + intLiteral);

        // Floating point literal
        float floatLiteral = 10.5f;
        double doubleLiteral = 20.123;
        System.out.println("Float Literal: " + floatLiteral);
        System.out.println("Double Literal: " + doubleLiteral);

        // Character literal
        char charLiteral = 'A';
        System.out.println("Character Literal: " + charLiteral);

        // String literal
        String stringLiteral = "Hello, Java!";
        System.out.println("String Literal: " + stringLiteral);

        // Boolean literal
        boolean booleanLiteralTrue = true;
        boolean booleanLiteralFalse = false;
        System.out.println("Boolean Literal (true): " + booleanLiteralTrue);
        System.out.println("Boolean Literal (false): " + booleanLiteralFalse);

        // Binary literal (Java 7 onwards)
        int binaryLiteral = 0b1010;  // Binary for 10
        System.out.println("Binary Literal: " + binaryLiteral);

        // Octal literal
        int octalLiteral = 0123;  // Octal for 83
        System.out.println("Octal Literal: " + octalLiteral);

        // Hexadecimal literal
        int hexLiteral = 0x1A;   // Hexadecimal for 26
        System.out.println("Hexadecimal Literal: " + hexLiteral);

        // Null literal (applicable only for reference types)
        String nullLiteral = null;
        System.out.println("Null Literal (String reference): " + nullLiteral);
    }
}
