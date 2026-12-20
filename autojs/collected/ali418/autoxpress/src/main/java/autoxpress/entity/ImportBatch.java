package autoxpress.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class ImportBatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer batchId;

    public Integer supplierId;
    public LocalDate arrivalDate = LocalDate.now();
    public String notes;
}
