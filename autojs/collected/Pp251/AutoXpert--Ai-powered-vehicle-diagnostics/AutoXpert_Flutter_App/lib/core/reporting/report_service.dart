import 'dart:typed_data';
import 'package:pdf/widgets.dart' as pw;
import 'package:printing/printing.dart';

class ReportService {
  static Future<void> generateFaultReport({
    required Map<String, dynamic> vehicle,
    required Map<String, dynamic> fault,
  }) async {
    final pdf = pw.Document();

    pdf.addPage(
      pw.MultiPage(
        build: (context) => [
          pw.Header(level: 0, child: pw.Text('AutoXpert Diagnostic Report')),
          pw.SizedBox(height: 12),

          pw.Text(
            'Vehicle Information',
            style: pw.TextStyle(fontWeight: pw.FontWeight.bold),
          ),
          pw.Text('Make: ${vehicle['make'] ?? '-'}'),
          pw.Text('Model: ${vehicle['model'] ?? '-'}'),
          pw.Text('Year: ${vehicle['year'] ?? '-'}'),
          pw.Text('Engine: ${vehicle['engine'] ?? '-'}'),
          pw.Text('VIN: ${vehicle['vin'] ?? '-'}'),
          pw.Text('Mileage: ${vehicle['mileage'] ?? '-'}'),
          pw.SizedBox(height: 20),

          pw.Text(
            'Fault Details',
            style: pw.TextStyle(fontWeight: pw.FontWeight.bold),
          ),
          pw.Text('Code: ${fault['code'] ?? '-'}'),
          pw.Text('Title: ${fault['title'] ?? '-'}'),
          pw.Text('Severity: ${fault['severity'] ?? '-'}'),
          pw.Text(
            'Estimated Repair Cost: ${fault['estimated_cost_aed'] ?? 'AED 0 - AED 0'}',
          ),
          pw.SizedBox(height: 8),
          pw.Text('Description:'),
          pw.Text('${fault['simple_explanation'] ?? '-'}'),
          pw.SizedBox(height: 12),

          pw.Text(
            'Possible Causes',
            style: pw.TextStyle(fontWeight: pw.FontWeight.bold),
          ),
          ...(fault['possible_causes'] as List<dynamic>? ?? []).map(
            (e) => pw.Bullet(text: '$e'),
          ),

          pw.SizedBox(height: 12),
          pw.Text(
            'Recommended Fixes',
            style: pw.TextStyle(fontWeight: pw.FontWeight.bold),
          ),
          ...(fault['recommended_fixes'] as List<dynamic>? ?? []).map(
            (e) => pw.Bullet(text: '$e'),
          ),

          pw.SizedBox(height: 12),
          pw.Text(
            'Safe To Drive',
            style: pw.TextStyle(fontWeight: pw.FontWeight.bold),
          ),
          pw.Text('${fault['safe_to_drive'] ?? '-'}'),

          pw.SizedBox(height: 12),
          pw.Text(
            'Spare Parts',
            style: pw.TextStyle(fontWeight: pw.FontWeight.bold),
          ),
          ...(fault['spare_parts'] as List<dynamic>? ?? []).map(
            (e) => pw.Bullet(text: '$e'),
          ),
        ],
      ),
    );

    final Uint8List bytes = await pdf.save();

    await Printing.layoutPdf(
      onLayout: (format) async => bytes,
      name: 'autoxpert_diagnostic_report.pdf',
    );
  }
}
