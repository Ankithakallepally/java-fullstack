import java.math.BigDecimal;
public class BigDecimalDemo {
	

	    public static void main(String[] args) {

	        BigDecimal num1 = new BigDecimal("2123435.54");
	        BigDecimal num2 = new BigDecimal("123.54");

	        System.out.println("Addition: " + num1.add(num2));

	        System.out.println("Subtraction: " + num1.subtract(num2));

	        System.out.println("Multiplication: " + num1.multiply(num2));

	        System.out.println("Division: " + num1.divide(num2));

	    }
}
