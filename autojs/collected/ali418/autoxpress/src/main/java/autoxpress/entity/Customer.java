package autoxpress.entity;

import jakarta.persistence.*;

@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer customerId;

    public String name;
    public String customerType;   // INDIVIDUAL or ORGANIZATION
    public String phone;
    public String address;
}
