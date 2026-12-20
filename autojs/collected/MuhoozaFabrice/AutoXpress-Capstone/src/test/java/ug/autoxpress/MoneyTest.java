package ug.autoxpress;
import ug.autoxpress.model.Money;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
class MoneyTest {
 @Test void total(){assertEquals(new BigDecimal("450000"),Money.total(new BigDecimal("150000"),3));}
 @Test void invalidQuantity(){assertThrows(IllegalArgumentException.class,()->Money.total(BigDecimal.ONE,0));}
 @Test void negative(){assertThrows(IllegalArgumentException.class,()->Money.amount("-1"));}
 @Test void fractional(){assertThrows(ArithmeticException.class,()->Money.amount("1.5"));}
}
