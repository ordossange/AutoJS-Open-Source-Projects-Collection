package ug.autoexpress.finalassesment.TestReports;
import ug.autoexpress.finalassesment.dao.Reports.SalesReportDAO;
import ug.autoexpress.finalassesment.models.Reports.SalesReport;

import java.util.List;

public class  ReadSalesReport {

    public static void main(String[] args) {

        SalesReportDAO salesReportDAO = new SalesReportDAO();

        List<SalesReport> reports = salesReportDAO.getSalesReport();

        for (SalesReport report : reports) {

            System.out.println("Sale ID: " + report.getSaleId());
            System.out.println("Customer: " + report.getCustomerName());
            System.out.println("Employee: " + report.getEmployeeName());
            System.out.println("Role: " + report.getRole());
            System.out.println("Product: " + report.getProductName());
            System.out.println("Quantity: " + report.getQuantity());
            System.out.println("Unit Price: " + report.getUnitPrice());
            System.out.println("Subtotal: " + report.getSubtotal());
            System.out.println("Total Amount: " + report.getTotalAmount());
            System.out.println("Sale Type: " + report.getSaleType());
            System.out.println("Sale Date: " + report.getSaleDate());

            System.out.println("--------------------------------");
        }
    }
}