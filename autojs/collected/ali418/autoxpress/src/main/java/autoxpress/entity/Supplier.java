package autoxpress.entity;

import jakarta.persistence.*;

// one row of the supplier table
// the field name supplierId is the column supplier_id
@Entity
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer supplierId;

    public String name;
    public String country;
    public String phone;
    public String email;
}
