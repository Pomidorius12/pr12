public class n1 {
    public void exceptionDemo() {
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("!Кажется, Вы решили поделить на ноль!");
        }
    }
}