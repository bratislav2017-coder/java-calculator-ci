import java.math.BigDecimal;
import java.math.RoundingMode;

public class Calculator {
    static BigDecimal discountedPrice(BigDecimal price, int discount) {
        if (price.signum() < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Скидка должна быть от 0 до 100%");
        }
        return price.multiply(BigDecimal.valueOf(100 - discount))
                .movePointLeft(2)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Пример запуска: java -jar calculator.jar 1250 15");
            System.exit(1);
        }
        try {
            BigDecimal price = new BigDecimal(args[0].replace(',', '.'));
            int discount = Integer.parseInt(args[1]);
            System.out.println(discountedPrice(price, discount).toPlainString());
        } catch (NumberFormatException e) {
            System.err.println("Введите цену и целый процент скидки");
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
