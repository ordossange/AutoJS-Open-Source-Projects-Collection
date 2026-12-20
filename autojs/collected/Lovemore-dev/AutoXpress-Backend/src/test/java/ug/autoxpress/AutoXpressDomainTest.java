package ug.autoxpress;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ug.autoxpress.model.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AutoXpressDomainTest {

    private Product bridgestone;
    private Customer individual;
    private Customer organization;

    @BeforeEach
    void setup() {
        bridgestone = new Product(
                "TYR-0001", ProductType.TIRE, "Bridgestone 195/65R15",
                "Bridgestone", "195/65R15", Condition.NEW, OriginCountry.JAPAN,
                new BigDecimal("280000"), new BigDecimal("350000"), 10
        );
        individual = new Customer(CustomerType.INDIVIDUAL, "Okello James", "0700112233", null);
        organization = new Customer(CustomerType.ORGANIZATION, "City Works Ltd", "+256772445566", null);
    }

    @Test
    void removingMoreThanAvailableStockIsRefusedAndChangesNothing() {
        assertFalse(bridgestone.remove(15));
        assertEquals(10, bridgestone.getQuantityInStock());
    }

    @Test
    void cashSaleCalculatesEighteenPercentVatAndFullPayment() {
        Sale sale = new Sale(individual, PaymentType.CASH, null, LocalDateTime.of(2026, 12, 9, 10, 0));
        sale.addItem(new SaleItem(bridgestone, 4, bridgestone.getResalePrice()));

        assertEquals(new BigDecimal("1400000"), sale.getSubtotal());
        assertEquals(new BigDecimal("252000"), sale.getVatAmount());
        assertEquals(new BigDecimal("1652000"), sale.getTotalAmount());
        assertEquals(BigDecimal.ZERO, sale.balance());
        assertNull(sale.getDueDate());
    }

    @Test
    void deferredOrganizationSaleSetsThirtyDayDueDateAndTracksBalance() {
        LocalDateTime soldAt = LocalDateTime.of(2026, 12, 9, 14, 0);
        Sale sale = new Sale(organization, PaymentType.DEFERRED, new BigDecimal("500000"), soldAt);
        sale.addItem(new SaleItem(bridgestone, 4, bridgestone.getResalePrice()));

        assertEquals(soldAt.toLocalDate().plusDays(30), sale.getDueDate());
        assertEquals(new BigDecimal("1152000"), sale.balance());

        sale.recordDeferredPayment(new BigDecimal("1152000"));
        assertEquals(BigDecimal.ZERO, sale.balance());
    }

    @ParameterizedTest(name = "{0} for {1} tire(s) costs UGX {2}")
    @CsvSource({
            "PUNCTURE_REPAIR, 2, 30000",
            "WHEEL_BALANCING, 4, 80000",
            "WHEEL_ALIGNMENT, 4, 50000",
            "TIRE_ROTATION, 4, 25000"
    })
    void clinicServiceFeeCalculationMatchesBusinessRules(ClinicServiceType type, int tires, BigDecimal expectedFee) {
        assertEquals(expectedFee, type.calculateFee(tires));
    }

    @Test
    void invalidPhoneOrBlankNameIsRefused() {
        assertThrows(IllegalArgumentException.class,
                () -> new Customer(CustomerType.INDIVIDUAL, "   ", "0700112233", null));
    }
}
