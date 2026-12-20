package ug.autoexpress.finalassesment.TestClinicService;

import ug.autoexpress.finalassesment.dao.ClinicServiceDAO;
import ug.autoexpress.finalassesment.models.ClinicService;

import java.math.BigDecimal;

public class TestClinicService {

    public static void main(String[] args) {

        ClinicServiceDAO serviceDAO = new ClinicServiceDAO();

        ClinicService service = new ClinicService(
                0,
                "Oil Change",
                "Changing engine oil",
                new BigDecimal("50000"),
                null
        );

        boolean saved = serviceDAO.addService(service);

        if (saved) {
            System.out.println("Clinic service registered successfully!");
        } else {
            System.out.println("Failed to register clinic service.");
        }
    }

}