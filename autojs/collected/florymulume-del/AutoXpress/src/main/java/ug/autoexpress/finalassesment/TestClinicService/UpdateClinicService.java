package ug.autoexpress.finalassesment.TestClinicService;

import ug.autoexpress.finalassesment.dao.ClinicServiceDAO;
import ug.autoexpress.finalassesment.models.ClinicService;

import java.math.BigDecimal;

public class UpdateClinicService {

    public static void main(String[] args) {

        ClinicServiceDAO serviceDAO = new ClinicServiceDAO();

        ClinicService updatedService = new ClinicService(
                1,
                "Oil Change",
                "Complete engine oil replacement",
                new BigDecimal("60000"),
                null
        );

        boolean updated = serviceDAO.updateService(1, updatedService);

        if (updated) {
            System.out.println("Clinic service updated successfully!");
        } else {
            System.out.println("Clinic service not found or update failed.");
        }
    }
}