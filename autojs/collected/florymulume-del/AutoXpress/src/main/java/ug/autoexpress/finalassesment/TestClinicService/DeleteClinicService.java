package ug.autoexpress.finalassesment.TestClinicService;

import ug.autoexpress.finalassesment.dao.ClinicServiceDAO;

public class DeleteClinicService {

    public static void main(String[] args) {

        ClinicServiceDAO serviceDAO = new ClinicServiceDAO();

        boolean deleted = serviceDAO.deleteService(1);

        if (deleted) {
            System.out.println("Clinic service deleted successfully!");
        } else {
            System.out.println("Clinic service not found or deletion failed.");
        }
    }
}