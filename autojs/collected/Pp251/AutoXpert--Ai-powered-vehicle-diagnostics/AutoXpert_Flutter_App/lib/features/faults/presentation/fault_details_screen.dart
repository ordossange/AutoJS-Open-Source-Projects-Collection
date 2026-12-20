import 'package:flutter/material.dart';

import '../../../core/state/diagnostic_session_store.dart';
import '../../../core/state/app_state.dart';
import '../../reporting/report_generator.dart';

class FaultDetailsScreen extends StatelessWidget {
  const FaultDetailsScreen({super.key});

  String _pick(Map<String, dynamic> data, List<String> keys, String fallback) {
    for (final key in keys) {
      final value = data[key];
      if (value != null && value.toString().trim().isNotEmpty) {
        return value.toString();
      }
    }
    return fallback;
  }

  List<String> _pickList(Map<String, dynamic> data, List<String> keys) {
    for (final key in keys) {
      final value = data[key];
      if (value is List) {
        return value.map((e) => e.toString()).toList();
      }
    }
    return [];
  }

  Color _severityColor(String severity) {
    switch (severity.toLowerCase()) {
      case 'high':
      case 'critical':
        return const Color(0xFFFF5C5C);
      case 'medium':
      case 'warning':
        return const Color(0xFFFFB547);
      case 'low':
      case 'minor':
        return const Color(0xFF60A5FA);
      default:
        return Colors.grey;
    }
  }

  Widget _sectionTitle(String text) {
    return Padding(
      padding: const EdgeInsets.only(bottom: 10),
      child: Text(
        text,
        style: const TextStyle(
          color: Colors.white,
          fontSize: 17,
          fontWeight: FontWeight.bold,
        ),
      ),
    );
  }

  Widget _card({required Widget child}) {
    return Container(
      width: double.infinity,
      padding: const EdgeInsets.all(18),
      decoration: BoxDecoration(
        color: const Color(0xFF1A1C21),
        borderRadius: BorderRadius.circular(18),
        border: Border.all(color: Colors.white12),
      ),
      child: child,
    );
  }

  Widget _bulletCard(String text) {
    return _card(
      child: Row(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          const Padding(
            padding: EdgeInsets.only(top: 5),
            child: Text(
              '•',
              style: TextStyle(color: Colors.white, fontSize: 18, height: 1),
            ),
          ),
          const SizedBox(width: 10),
          Expanded(
            child: Text(
              text,
              style: const TextStyle(
                color: Colors.white,
                height: 1.5,
                fontSize: 15,
              ),
            ),
          ),
        ],
      ),
    );
  }

  Widget _buildActionButton({
    required String text,
    required VoidCallback onPressed,
    bool filled = false,
  }) {
    if (filled) {
      return SizedBox(
        width: double.infinity,
        height: 54,
        child: ElevatedButton(
          onPressed: onPressed,
          style: ElevatedButton.styleFrom(
            backgroundColor: const Color(0xFF2563EB),
            foregroundColor: Colors.white,
            shape: RoundedRectangleBorder(
              borderRadius: BorderRadius.circular(18),
            ),
          ),
          child: Text(
            text,
            style: const TextStyle(fontWeight: FontWeight.w600),
          ),
        ),
      );
    }

    return SizedBox(
      width: double.infinity,
      height: 54,
      child: OutlinedButton(
        onPressed: onPressed,
        style: OutlinedButton.styleFrom(
          foregroundColor: Colors.white,
          side: const BorderSide(color: Colors.white24),
          shape: RoundedRectangleBorder(
            borderRadius: BorderRadius.circular(18),
          ),
        ),
        child: Text(text, style: const TextStyle(fontWeight: FontWeight.w600)),
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    final data =
        DiagnosticSessionStore.selectedExplanation ??
        AppState.selectedFaultExplanation;
    final code =
        DiagnosticSessionStore.selectedCode ?? AppState.selectedFaultCode;

    if (data == null || code == null) {
      return Scaffold(
        backgroundColor: const Color(0xFF0F1115),
        appBar: AppBar(
          backgroundColor: const Color(0xFF0F1115),
          foregroundColor: Colors.white,
          title: const Text('Fault Details'),
        ),
        body: const Center(
          child: Text(
            'No fault explanation loaded.',
            style: TextStyle(color: Colors.white70),
          ),
        ),
      );
    }

    final title = _pick(data, ['title', 'name'], 'Unknown Fault');
    final severity = _pick(data, ['severity'], 'Unknown');
    final description = _pick(data, [
      'description',
      'summary',
    ], 'No description available.');
    final safeToDrive = _pick(data, ['safe_to_drive'], 'Unknown');
    final estimatedCost = _pick(data, [
      'estimated_cost_aed',
      'estimated_cost',
      'cost',
    ], 'N/A');

    final causes = _pickList(data, ['causes', 'likely_causes']);
    final fixes = _pickList(data, [
      'fixes',
      'recommended_fixes',
      'recommended_actions',
    ]);
    final parts = _pickList(data, [
      'spare_parts',
      'recommended_parts',
      'parts',
    ]);

    final severityColor = _severityColor(severity);

    return Scaffold(
      backgroundColor: const Color(0xFF0F1115),
      appBar: AppBar(
        backgroundColor: const Color(0xFF0F1115),
        foregroundColor: Colors.white,
        title: const Text('Fault Details'),
      ),
      body: SafeArea(
        child: ListView(
          padding: const EdgeInsets.all(24),
          children: [
            _card(
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  Text(
                    code,
                    style: const TextStyle(
                      fontSize: 34,
                      color: Colors.white,
                      fontWeight: FontWeight.bold,
                    ),
                  ),
                  const SizedBox(height: 10),
                  Text(
                    title,
                    style: const TextStyle(
                      fontSize: 19,
                      color: Colors.white,
                      height: 1.4,
                    ),
                  ),
                  const SizedBox(height: 14),
                  Container(
                    padding: const EdgeInsets.symmetric(
                      horizontal: 12,
                      vertical: 7,
                    ),
                    decoration: BoxDecoration(
                      color: severityColor.withValues(alpha: 0.14),
                      borderRadius: BorderRadius.circular(12),
                      border: Border.all(
                        color: severityColor.withValues(alpha: 0.24),
                      ),
                    ),
                    child: Text(
                      'Severity: $severity',
                      style: TextStyle(
                        color: severityColor,
                        fontWeight: FontWeight.w700,
                      ),
                    ),
                  ),
                ],
              ),
            ),
            const SizedBox(height: 18),

            _sectionTitle('Description'),
            _card(
              child: Text(
                description,
                style: const TextStyle(
                  color: Colors.white,
                  height: 1.55,
                  fontSize: 15,
                ),
              ),
            ),
            const SizedBox(height: 18),

            _sectionTitle('Possible Causes'),
            if (causes.isEmpty)
              _card(
                child: const Text(
                  'No causes available.',
                  style: TextStyle(color: Colors.white),
                ),
              )
            else
              ...causes.map(
                (e) => Padding(
                  padding: const EdgeInsets.only(bottom: 10),
                  child: _bulletCard(e),
                ),
              ),

            const SizedBox(height: 18),
            _sectionTitle('Recommended Fixes'),
            if (fixes.isEmpty)
              _card(
                child: const Text(
                  'No recommended fixes available.',
                  style: TextStyle(color: Colors.white),
                ),
              )
            else
              ...fixes.map(
                (e) => Padding(
                  padding: const EdgeInsets.only(bottom: 10),
                  child: _bulletCard(e),
                ),
              ),

            const SizedBox(height: 18),
            _sectionTitle('Spare Parts'),
            if (parts.isEmpty)
              _card(
                child: const Text(
                  'No spare parts suggested.',
                  style: TextStyle(color: Colors.white),
                ),
              )
            else
              ...parts.map(
                (e) => Padding(
                  padding: const EdgeInsets.only(bottom: 10),
                  child: _bulletCard(e),
                ),
              ),

            const SizedBox(height: 18),
            _sectionTitle('Safe To Drive'),
            _card(
              child: Text(
                safeToDrive,
                style: const TextStyle(
                  color: Colors.white,
                  height: 1.55,
                  fontSize: 15,
                ),
              ),
            ),

            const SizedBox(height: 18),
            _sectionTitle('Estimated Repair Cost'),
            _card(
              child: Text(
                estimatedCost,
                style: const TextStyle(
                  color: Colors.greenAccent,
                  fontSize: 18,
                  fontWeight: FontWeight.bold,
                ),
              ),
            ),

            const SizedBox(height: 24),
            _buildActionButton(
              text: 'Generate Report',
              filled: true,
              onPressed: () async {
                await ReportGenerator.generateCurrentFaultReport();
              },
            ),
            const SizedBox(height: 12),
            _buildActionButton(
              text: 'Find Nearby Garages',
              onPressed: () {
                AppState.selectedFaultCode = code;
                AppState.selectedFaultExplanation = data;
                Navigator.pushNamed(context, '/garage-list');
              },
            ),
            const SizedBox(height: 12),
            _buildActionButton(
              text: 'View Spare Parts',
              onPressed: () {
                Navigator.pushNamed(context, '/spare-parts');
              },
            ),
          ],
        ),
      ),
    );
  }
}
