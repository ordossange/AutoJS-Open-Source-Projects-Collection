import 'package:flutter/material.dart';

import '../../../core/state/diagnostic_session_store.dart';

class LiveDiagnosticsScreen extends StatelessWidget {
  const LiveDiagnosticsScreen({super.key});

  Widget _card(String title, String value, {String? subValue}) {
    return Expanded(
      child: Container(
        padding: const EdgeInsets.all(16),
        decoration: BoxDecoration(
          color: const Color(0xFF1A1C21),
          borderRadius: BorderRadius.circular(16),
          border: Border.all(color: Colors.white12),
        ),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            Text(title, style: const TextStyle(color: Colors.grey)),
            const SizedBox(height: 8),
            Text(
              value,
              style: const TextStyle(fontSize: 28, color: Colors.white),
            ),
            if (subValue != null) ...[
              const SizedBox(height: 4),
              Text(subValue, style: const TextStyle(color: Colors.greenAccent)),
            ],
          ],
        ),
      ),
    );
  }

  Widget _metricTile(String title, String value) {
    return Container(
      padding: const EdgeInsets.all(16),
      decoration: BoxDecoration(
        color: const Color(0xFF1A1C21),
        borderRadius: BorderRadius.circular(16),
        border: Border.all(color: Colors.white12),
      ),
      child: Row(
        mainAxisAlignment: MainAxisAlignment.spaceBetween,
        children: [
          Text(title, style: const TextStyle(color: Colors.white)),
          Text(
            value,
            style: const TextStyle(
              color: Colors.white,
              fontWeight: FontWeight.bold,
            ),
          ),
        ],
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    final rpm = DiagnosticSessionStore.rpm;
    final speed = DiagnosticSessionStore.speed;
    final coolantTemp = DiagnosticSessionStore.coolantTemp;
    final dtcCodes = DiagnosticSessionStore.dtcCodes;

    return Scaffold(
      backgroundColor: const Color(0xFF0F1115),
      appBar: AppBar(
        backgroundColor: const Color(0xFF0F1115),
        foregroundColor: Colors.white,
        title: const Text('Live Diagnostics'),
      ),
      body: ListView(
        padding: const EdgeInsets.all(24),
        children: [
          Row(
            children: [
              _card('RPM', '${rpm ?? '--'}', subValue: 'Live'),
              const SizedBox(width: 12),
              _card('Speed', '${speed ?? '--'} km/h', subValue: 'Live'),
            ],
          ),
          const SizedBox(height: 12),
          Row(
            children: [
              _card('Coolant', '${coolantTemp ?? '--'} °C', subValue: 'Live'),
              const SizedBox(width: 12),
              _card('Faults', '${dtcCodes.length}', subValue: 'Detected'),
            ],
          ),
          const SizedBox(height: 20),
          GestureDetector(
            onTap: () => Navigator.pushNamed(context, '/fault-summary'),
            child: Container(
              padding: const EdgeInsets.all(16),
              decoration: BoxDecoration(
                color: const Color(0xFF1A1C21),
                borderRadius: BorderRadius.circular(16),
                border: Border.all(color: Colors.white12),
              ),
              child: Row(
                children: [
                  const Icon(
                    Icons.warning_amber_rounded,
                    color: Colors.amber,
                    size: 30,
                  ),
                  const SizedBox(width: 12),
                  Expanded(
                    child: Text(
                      dtcCodes.isEmpty
                          ? 'No fault codes detected'
                          : '${dtcCodes.length} Fault Code(s) Detected\nTap to view details',
                      style: const TextStyle(color: Colors.white, fontSize: 16),
                    ),
                  ),
                ],
              ),
            ),
          ),
          const SizedBox(height: 20),
          _metricTile('Engine RPM', '${rpm ?? '--'}'),
          const SizedBox(height: 12),
          _metricTile('Vehicle Speed', '${speed ?? '--'} km/h'),
          const SizedBox(height: 12),
          _metricTile('Coolant Temperature', '${coolantTemp ?? '--'} °C'),
        ],
      ),
    );
  }
}
