package ug.autoxpress.model;
import java.math.BigDecimal;
// BigDecimal avoids floating point money errors.
public class Money {
    public static BigDecimal amount(String text) {
        BigDecimal value = new BigDecimal(text).setScale(0);
        // Convert text into whole UGX; reject fractions.
        if (value.signum()<0 || value.precision()>18) throw new IllegalArgumentException("Invalid money amount");
        // Reject negative or oversized values.
        return value;
    }
    public static BigDecimal total(BigDecimal price, int quantity) {
        if (quantity<=0 || price.signum()<=0) throw new IllegalArgumentException("Positive price and quantity required");
        // A real sale needs at least one item and a positive price.
        return amount(price.multiply(BigDecimal.valueOf(quantity)).toPlainString());
        // Multiply unit price by quantity and check the result fits our database.
    }
}
