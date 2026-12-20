package ug.autoexpress.finalassesment.TestClinicService;

import ug.autoexpress.finalassesment.dao.ClinicServiceDAO;
import ug.autoexpress.finalassesment.models.ClinicService;

public class ReadClinicService {

    public static void main(String[] args) {

        ClinicServiceDAO serviceDAO = new ClinicServiceDAO();

        System.out.println("--- ALL CLINIC SERVICES ---");

        for (ClinicService service : serviceDAO.getAllServices()) {

            System.out.println("ID: " + service.getServiceId());
            System.out.println("Name: " + service.getServiceName());
            System.out.println("Description: " + service.getDescription());
            System.out.println("Price: UGX " + service.getServicePrice());
            System.out.println("Created At: " + service.getCreatedAt());

            System.out.println("-------------------------");
        }
    }
}