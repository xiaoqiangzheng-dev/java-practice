public class Example24 {
    public static int divide(int num1, int num2) {
        if (num2 == 0) {
            throw new ArithmeticException("除数不能为0");
        }
        return num1 / num2;
    }
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 0;
        try {
            int result = divide(num1, num2);
            System.out.println("结果：" + result);
        } catch (ArithmeticException e) {
            System.out.println("捕获异常：" + e.getMessage());
        } finally {
            System.out.println("进入finally代码块");
        }
        System.out.println("程序继续向下执行……");
    }
}
