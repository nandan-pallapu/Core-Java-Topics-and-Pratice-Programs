public class AreaCalculator {

    // Method without return type but with parameters
    void calculateRectangleArea(int length, int breadth) {
        int area = length * breadth;
	 System.out.println("No return type with parameters");
        System.out.println("Area of Rectangle: " + area);
    }

    public static void main(String[] args) {
        AreaCalculator ac = new AreaCalculator();

        // Calling method with parameters
        ac.calculateRectangleArea(10, 5);
    }
}
