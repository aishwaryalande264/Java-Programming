public class SimpleCalculator {
    public static void main(String[] args) {

        int a = 20;
        int b = 10;
        char operator = '+';

        if (operator == '+') {
            System.out.println(a + b);
        } else if (operator == '-') {
            System.out.println(a - b);
        } else if (operator == '*') {
            System.out.println(a * b);
        } else if (operator == '/') {
            System.out.println(a / b);
        } else {
            System.out.println("Invalid Operator");
        }
    }
}
