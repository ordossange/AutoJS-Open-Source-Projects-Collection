package autoxpress.service;

import autoxpress.entity.Payment;
import autoxpress.entity.Product;
import autoxpress.entity.Sale;
import autoxpress.entity.SaleItem;
import autoxpress.repository.PaymentRepository;
import autoxpress.repository.ProductRepository;
import autoxpress.repository.SaleItemRepository;
import autoxpress.repository.SaleRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// the logic of the sales book: new sale (cash or deferred) and payments
@Service
public class SalesService {

    public static class Item {
        public Integer productId;
        public Integer quantity;
        public BigDecimal unitPrice;   // empty = normal resale price
    }

    public static class SaleRequest {
        public Integer customerId;
        public String paymentType;     // CASH or DEFERRED
        public LocalDate dueDate;
        public BigDecimal paidNow;     // deposit, only for deferred
        public List<Item> items;
    }

    private final SaleRepository saleRepo;
    private final SaleItemRepository itemRepo;
    private final ProductRepository productRepo;
    private final PaymentRepository paymentRepo;

    public SalesService(SaleRepository saleRepo, SaleItemRepository itemRepo,
                        ProductRepository productRepo, PaymentRepository paymentRepo) {
        this.saleRepo = saleRepo;
        this.itemRepo = itemRepo;
        this.productRepo = productRepo;
        this.paymentRepo = paymentRepo;
    }

    @Transactional
    public Sale createSale(SaleRequest req) {
        if (req.customerId == null) {
            throw new IllegalArgumentException("choose a customer");
        }
        if (!"CASH".equals(req.paymentType) && !"DEFERRED".equals(req.paymentType)) {
            throw new IllegalArgumentException("payment type must be CASH or DEFERRED");
        }
        if (req.items == null || req.items.isEmpty()) {
            throw new IllegalArgumentException("add at least one item");
        }

        // first we make the sale with total 0, we update it after the items
        Sale sale = new Sale();
        sale.customerId = req.customerId;
        sale.paymentType = req.paymentType;
        sale.dueDate = req.dueDate;
        sale = saleRepo.save(sale);

        BigDecimal total = BigDecimal.ZERO;

        for (Item i : req.items) {
            if (i.quantity == null || i.quantity <= 0) {
                throw new IllegalArgumentException("quantity must be more than 0");
            }
            Product p = productRepo.findById(i.productId)
                    .orElseThrow(() -> new IllegalArgumentException("product " + i.productId + " not found"));

            // check the stock first
            if (i.quantity > p.qtyInStock) {
                throw new IllegalArgumentException("not enough stock for " + p.name + ", we have only " + p.qtyInStock);
            }

            // seller can give discount, if no price we use the normal one
            BigDecimal price = i.unitPrice != null ? i.unitPrice : p.resalePrice;

            SaleItem si = new SaleItem();
            si.saleId = sale.saleId;
            si.productId = p.productId;
            si.quantity = i.quantity;
            si.unitPrice = price;
            itemRepo.save(si);

            // the stock go down
            p.qtyInStock = p.qtyInStock - i.quantity;
            productRepo.save(p);

            total = total.add(price.multiply(BigDecimal.valueOf(i.quantity)));
        }

        // cash: customer pay all. deferred: only the deposit
        BigDecimal paid = BigDecimal.ZERO;
        if ("CASH".equals(req.paymentType)) {
            paid = total;
        } else if (req.paidNow != null) {
            paid = req.paidNow;
            if (paid.compareTo(total) > 0) {
                paid = total;
            }
        }

        sale.totalAmount = total;
        sale.amountPaid = paid;
        sale = saleRepo.save(sale);

        // keep record of the money received
        if (paid.signum() > 0) {
            Payment pay = new Payment();
            pay.saleId = sale.saleId;
            pay.amount = paid;
            paymentRepo.save(pay);
        }
        return sale;
    }

    // customer of deferred sale come to pay part of the balance
    @Transactional
    public Sale addPayment(Integer saleId, BigDecimal amount) {
        Sale sale = saleRepo.findById(saleId)
                .orElseThrow(() -> new IllegalArgumentException("sale not found"));

        BigDecimal balance = sale.totalAmount.subtract(sale.amountPaid);
        if (amount == null || amount.signum() <= 0 || amount.compareTo(balance) > 0) {
            throw new IllegalArgumentException("amount not ok, the balance is " + balance);
        }

        Payment pay = new Payment();
        pay.saleId = saleId;
        pay.amount = amount;
        paymentRepo.save(pay);

        sale.amountPaid = sale.amountPaid.add(amount);
        return saleRepo.save(sale);
    }
}
