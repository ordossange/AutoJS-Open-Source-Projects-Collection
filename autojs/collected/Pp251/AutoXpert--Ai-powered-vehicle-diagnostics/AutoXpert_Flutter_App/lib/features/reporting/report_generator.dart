import 'dart:typed_data';

import 'package:pdf/widgets.dart' as pw;
import 'package:printing/printing.dart';

import '../../core/state/diagnostic_session_store.dart';

class ReportGenerator {
  static Future<void> generateCurrentFaultReport() async {
    final data = DiagnosticSessionStore.selectedExplanation;
    final code = DiagnosticSessionStore.selectedCode;

    if (data == null || code == null) {
      throw Exception('No fault explanation selected.');
    }

    final pdf = pw.Document();

    final causes = List<String>.from(data['causes'] ?? []);
    final fixes = List<String>.from(data['fixes'] ?? []);
    final parts = List<String>.from(data['spare_parts'] ?? []);

    pdf.addPage(
      pw.MultiPage(
        build: (context) => [
          pw.Header(level: 0, child: pw.Text('AutoXpert Diagnostic Report')),
          pw.SizedBox(height: 12),

          pw.Text(
            'Live Scan Snapshot',
            style: pw.TextStyle(fontWeight: pw.FontWeight.bold),
          ),
          pw.Text('RPM: ${DiagnosticSessionStore.rpm ?? '--'}'),
          pw.Text('Speed: ${DiagnosticSessionStore.speed ?? '--'} km/h'),
          pw.Text(
            'Coolant Temp: ${DiagnosticSessionStore.coolantTemp ?? '--'} °C',
          ),
          pw.SizedBox(height: 20),

          pw.Text(
            'Fault Details',
            style: pw.TextStyle(fontWeight: pw.FontWeight.bold),
          ),
          pw.Text('Code: $code'),
          pw.Text('Title: ${data['title'] ?? '-'}'),
          pw.Text('Severity: ${data['severity'] ?? '-'}'),
          pw.Text(
            'Estimated Repair Cost: ${data['estimated_cost_aed'] ?? 'AED 0 - AED 0'}',
          ),
          pw.SizedBox(height: 8),

          pw.Text('Description:'),
          pw.Text('${data['description'] ?? '-'}'),
          pw.SizedBox(height: 12),

          pw.Text(
            'Possible Causes',
            style: pw.TextStyle(fontWeight: pw.FontWeight.bold),
          ),
          ...causes.map((e) => pw.Bullet(text: e)),

          pw.SizedBox(height: 12),
          pw.Text(
            'Recommended Fixes',
            style: pw.TextStyle(fontWeight: pw.FontWeight.bold),
          ),
          ...fixes.map((e) => pw.Bullet(text: e)),

          pw.SizedBox(height: 12),
          pw.Text(
            'Safe To Drive',
            style: pw.TextStyle(fontWeight: pw.FontWeight.bold),
          ),
          pw.Text('${data['safe_to_drive'] ?? '-'}'),

          pw.SizedBox(height: 12),
          pw.Text(
            'Spare Parts',
            style: pw.TextStyle(fontWeight: pw.FontWeight.bold),
          ),
          if (parts.isEmpty)
            pw.Text('No spare parts suggested.')
          else
            ...parts.map((e) => pw.Bullet(text: e)),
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
