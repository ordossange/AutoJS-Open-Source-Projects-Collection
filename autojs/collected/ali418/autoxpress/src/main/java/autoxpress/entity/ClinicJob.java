package autoxpress.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class ClinicJob {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer jobId;

    public Integer customerId;
    public LocalDate jobDate = LocalDate.now();
    public String vehicleReg;     // number plate
    public String tireDetails;
    public String problem;
    public String serviceType;    // REPAIR, SERVICE, BALANCING, ALIGNMENT
    public BigDecimal charge = BigDecimal.ZERO;
    public String status = "PENDING";
    public Boolean isPaid = false;
}
