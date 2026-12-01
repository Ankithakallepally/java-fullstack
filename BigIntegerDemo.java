
import java.math.BigInteger;

public class BigIntegerDemo {
    public static void main(String[] args) {

        BigInteger num1 = new BigInteger("212343545678987654321");
        BigInteger num2 = new BigInteger("123456789123456789");

        System.out.println("Addition: " + num1.add(num2));

        System.out.println("Subtraction: " + num1.subtract(num2));

        System.out.println("Multiplication: " + num1.multiply(num2));

        System.out.println("Division: " + num1.divide(num2));

    }
}