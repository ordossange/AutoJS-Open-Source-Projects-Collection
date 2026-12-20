package ug.autoxpress.service;
import java.math.BigDecimal;
import ug.autoxpress.model.Money;
import java.time.LocalDate;
import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
// JdbcTemplate runs SQL; Transactional keeps related changes together.
@Service
// Spring creates this business helper for the controller.
public class Business {
    private final JdbcTemplate db;
    // A reusable connection helper, supplied by Spring.
    public Business(JdbcTemplate db) { this.db=db; }
    // Constructor receives the database helper.
    static String text(Map<String,String> data,String key) {
        String value=data.getOrDefault(key, "").strip();
        // Read a field and remove spaces at the edges.
        if(value.isEmpty()) throw new IllegalArgumentException(key+" is required");
        return value;
    }
    static String choice(Map<String,String> d,String key,String... allowed) {
        String value=text(d,key);
        if(!Arrays.asList(allowed).contains(value)) throw new IllegalArgumentException("Invalid "+key);
        // Accept only the options the business supports.
        return value;
    }
    static int quantity(Map<String,String> d) {
        int q=Integer.parseInt(text(d,"quantity"));
        if(q<=0) throw new IllegalArgumentException("Quantity must be positive");
        return q;
    }
    static BigDecimal positive(Map<String,String> d,String key) {
        BigDecimal a=Money.amount(text(d,key));
        if(a.signum()==0) throw new IllegalArgumentException(key+" must be positive");
        return a;
    }
    public List<Map<String,Object>> list(String book) {
        String sql=switch(book) {
            case "customers" -> "SELECT * FROM customers ORDER BY id DESC";
            case "tires" -> "SELECT * FROM imports WHERE category='TIRE' ORDER BY id DESC";
            case "parts" -> "SELECT * FROM imports WHERE category='SPARE_PART' ORDER BY id DESC";
            case "imports" -> "SELECT * FROM imports ORDER BY id DESC";
            case "sales" -> "SELECT s.*,c.name AS customer,i.name AS product,s.total-s.paid AS balance FROM sales s JOIN customers c ON c.id=s.customer_id JOIN imports i ON i.id=s.import_id ORDER BY s.id DESC";
            case "balances" -> "SELECT s.id,c.name AS customer,s.total,s.paid,s.total-s.paid AS balance,s.due_on FROM sales s JOIN customers c ON c.id=s.customer_id WHERE s.paid<s.total ORDER BY s.due_on";
            case "clinic" -> "SELECT j.*,c.name AS customer FROM clinic j JOIN customers c ON c.id=j.customer_id ORDER BY j.id DESC";
            case "payments" -> "SELECT * FROM payments ORDER BY id DESC";
            default -> throw new IllegalArgumentException("Unknown book");
        };
        // Choose a fixed SQL query; never concatenate user input into SQL.
        return db.queryForList(sql);
        // Return rows as a list; Spring converts them into JSON.
    }
    public void customer(Map<String,String> d) {
        db.update("INSERT INTO customers(name,kind,phone) VALUES (?,?,?)",text(d,"name"),choice(d,"kind","INDIVIDUAL","ORGANIZATION"),text(d,"phone"));
        // Question marks safely receive the customer's values.
    }
    public void shipment(Map<String,String> d) {
        int q=quantity(d);
        db.update("INSERT INTO imports(category,name,item_condition,country,quantity,stock,unit_cost,resale_price) VALUES (?,?,?,?,?,?,?,?)",choice(d,"category","TIRE","SPARE_PART"),text(d,"name"),choice(d,"condition","NEW","USED"),text(d,"country"),q,q,positive(d,"unit_cost"),positive(d,"resale_price"));
        // A new shipment starts with all received items in stock.
    }
    @Transactional
    // If any step fails, undo all changes in this sale.
    public void sale(Map<String,String> d) {
        long customer=Long.parseLong(text(d,"customer_id"));
        long batch=Long.parseLong(text(d,"import_id"));
        int q=quantity(d);
        Map<String,Object> item=db.queryForMap("SELECT stock,resale_price FROM imports WHERE id=? FOR UPDATE",batch);
        // Lock the stock row so two cashiers cannot sell the same tires simultaneously.
        if(((Number)item.get("stock")).intValue()<q) throw new IllegalArgumentException("Insufficient stock");
        BigDecimal price=(BigDecimal)item.get("resale_price");
        BigDecimal total=Money.total(price,q);
        String arrangement=choice(d,"arrangement","CASH","DEFERRED");
        BigDecimal paid=arrangement.equals("CASH")?total:Money.amount(d.getOrDefault("paid","0").isBlank()?"0":d.getOrDefault("paid","0"));
        // Cash is fully paid; deferred sales may start with a deposit.
        if(paid.compareTo(total)>0) throw new IllegalArgumentException("Payment exceeds total");
        LocalDate due=arrangement.equals("CASH")?null:LocalDate.parse(text(d,"due_on"));
        if(due!=null && due.isBefore(LocalDate.now())) throw new IllegalArgumentException("Due date cannot be in the past");
        Long id=db.queryForObject("INSERT INTO sales(customer_id,import_id,quantity,unit_price,total,arrangement,paid,due_on) VALUES (?,?,?,?,?,?,?,?) RETURNING id",Long.class,customer,batch,q,price,total,arrangement,paid,due);
        // Store the selling price and total at the time of purchase.
        // Retrieve the new sale number on the same transaction connection.
        if(paid.signum()>0) db.update("INSERT INTO payments(sale_id,amount) VALUES (?,?)",id,paid);
        db.update("UPDATE imports SET stock=stock-? WHERE id=?",q,batch);
        // Reduce stock only after recording the sale and its initial payment.
    }
    @Transactional
    public void payment(Map<String,String> d) {
        long id=Long.parseLong(text(d,"sale_id"));
        BigDecimal amount=positive(d,"amount");
        Map<String,Object> row=db.queryForMap("SELECT total,paid FROM sales WHERE id=? FOR UPDATE",id);
        BigDecimal remaining=((BigDecimal)row.get("total")).subtract((BigDecimal)row.get("paid"));
        if(amount.compareTo(remaining)>0) throw new IllegalArgumentException("Payment exceeds outstanding balance");
        db.update("INSERT INTO payments(sale_id,amount) VALUES (?,?)",id,amount);
        db.update("UPDATE sales SET paid=paid+? WHERE id=?",amount,id);
        // Save the receipt and update the running paid amount together.
    }
    public void clinic(Map<String,String> d) {
        db.update("INSERT INTO clinic(customer_id,vehicle,service,charge) VALUES (?,?,?,?)",Long.parseLong(text(d,"customer_id")),text(d,"vehicle"),text(d,"service"),positive(d,"charge"));
        // Save a motorist's repair or service in the clinic book.
    }
}
