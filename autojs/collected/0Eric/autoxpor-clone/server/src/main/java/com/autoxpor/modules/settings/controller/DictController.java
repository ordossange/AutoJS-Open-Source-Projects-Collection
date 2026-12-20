package com.autoxpor.modules.settings.controller;

import com.autoxpor.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Dictionary endpoint so the front-end never hard-codes enum labels.
 * GET /api/v1/dicts/{type} returns a list of {value,label,labelAr}.
 */
@Tag(name = "Dictionaries", description = "Enum dictionaries for the front-end")
@RestController
@RequestMapping("/api/v1/dicts")
public class DictController {

    private record Item(String value, String label, String labelAr) {
    }

    private static final Map<String, List<Item>> DICTS = new LinkedHashMap<>();

    static {
        DICTS.put("vehicleStatus", List.of(
                new Item("draft", "Draft", "مسودة"),
                new Item("pending_approval", "Pending Approval", "قيد المراجعة"),
                new Item("published", "Published", "منشور"),
                new Item("reserved", "Reserved / Booked", "محجوز"),
                new Item("sold", "Sold", "مباع"),
                new Item("rejected", "Rejected", "مرفوض")));
        DICTS.put("fuelTypes", List.of(
                new Item("petrol", "Petrol", "بنزين"),
                new Item("diesel", "Diesel", "ديزل"),
                new Item("hybrid", "Hybrid", "هايبرد"),
                new Item("electric", "Electric", "كهربائي")));
        DICTS.put("transmissions", List.of(
                new Item("automatic", "Automatic", "أوتوماتيك"),
                new Item("manual", "Manual", "يدوي")));
        DICTS.put("steeringSides", List.of(
                new Item("left", "Left-hand drive", "مقود أيسر"),
                new Item("right", "Right-hand drive", "مقود أيمن")));
        DICTS.put("currencies", List.of(
                new Item("AED", "AED", "درهم"),
                new Item("USD", "USD", "دولار")));
        DICTS.put("leadSubjects", List.of(
                new Item("general", "General", "عام"),
                new Item("quote", "Request a Quote", "طلب عرض سعر"),
                new Item("complaint", "Complaint", "شكوى"),
                new Item("partnership", "Partnership", "شراكة"),
                new Item("other", "Other", "أخرى")));
        DICTS.put("leadStatus", List.of(
                new Item("new", "New", "جديد"),
                new Item("assigned", "Assigned", "تم التخصيص"),
                new Item("contacted", "Contacted", "تم التواصل"),
                new Item("deal", "Deal", "صفقة"),
                new Item("no_response", "No Response", "لا رد")));
        DICTS.put("paymentStatus", List.of(
                new Item("pending", "Pending", "قيد الانتظار"),
                new Item("stripe_approved", "Paid via Stripe", "مدفوع عبر سترايب"),
                new Item("accountant_approved", "Approved by Accountant", "معتمد من المحاسب"),
                new Item("canceled", "Canceled", "ملغي"),
                new Item("failed", "Failed", "فشل")));
        DICTS.put("paymentMethods", List.of(
                new Item("stripe", "Stripe Card", "بطاقة"),
                new Item("manual", "Bank Transfer", "تحويل بنكي")));
        DICTS.put("inspectionStatus", List.of(
                new Item("pending_payment", "Pending Payment", "في انتظار الدفع"),
                new Item("paid", "Paid", "مدفوع"),
                new Item("in_progress", "In Progress", "قيد التنفيذ"),
                new Item("completed", "Completed", "مكتمل"),
                new Item("canceled", "Canceled", "ملغي")));
        DICTS.put("docTypes", List.of(
                new Item("passport", "Passport", "جواز السفر"),
                new Item("import_license", "Import License", "رخصة استيراد"),
                new Item("power_of_attorney", "Power of Attorney", "توكيل"),
                new Item("customs_declaration", "Customs Declaration", "إقرار جمركي"),
                new Item("other", "Other", "أخرى")));
        DICTS.put("shippingSteps", List.of(
                new Item("documents_requested", "Documents Requested", "طلبت المستندات"),
                new Item("documents_received", "Documents Received", "استلمت المستندات"),
                new Item("export_docs_ready", "Export Docs Ready", "مستندات التصدير جاهزة"),
                new Item("shipping_date_confirmed", "Shipping Date Confirmed", "تأكيد موعد الشحن"),
                new Item("shipped", "Shipped", "تم الشحن"),
                new Item("arrived_at_port", "Arrived at Port", "وصل إلى الميناء"),
                new Item("delivered", "Delivered", "تم التسليم")));
        DICTS.put("sortOptions", List.of(
                new Item("newest", "Newest", "الأحدث"),
                new Item("price_asc", "Price: Low to High", "السعر: من الأقل"),
                new Item("price_desc", "Price: High to Low", "السعر: من الأعلى"),
                new Item("mileage_asc", "Mileage: Low to High", "المسافة: من الأقل"),
                new Item("mileage_desc", "Mileage: High to Low", "المسافة: من الأعلى")));
    }

    @Operation(summary = "List dictionary entries for a type")
    @GetMapping("/{type}")
    public Result<List<Map<String, String>>> byType(@PathVariable String type) {
        List<Item> items = DICTS.getOrDefault(type, List.of());
        return Result.ok(items.stream().map(i -> {
            Map<String, String> m = new LinkedHashMap<>();
            m.put("value", i.value());
            m.put("label", i.label());
            m.put("labelAr", i.labelAr());
            return m;
        }).toList());
    }
}
