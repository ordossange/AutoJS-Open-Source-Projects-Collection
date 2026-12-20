import 'package:flutter/material.dart';
import 'package:lucide_icons/lucide_icons.dart';
import '../common/app_card.dart';
import '../common/top_bar.dart';

class DiagnosticHistory extends StatelessWidget {
  const DiagnosticHistory({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: SafeArea(
        child: Column(
          children: [
            const TopBar(title: "Diagnostic History"),
            Expanded(
              child: ListView(
                padding: const EdgeInsets.fromLTRB(24, 24, 24, 120),
                children: [
                  // Summary Stats
                  Row(
                    children: [
                      Expanded(
                        child: _buildSummaryCard(
                          "Total Scans",
                          "24",
                          Colors.white,
                        ),
                      ),
                      const SizedBox(width: 8),
                      Expanded(
                        child: _buildSummaryCard("Active", "1", Colors.yellow),
                      ),
                      const SizedBox(width: 8),
                      Expanded(
                        child: _buildSummaryCard(
                          "Resolved",
                          "22",
                          Colors.green,
                        ),
                      ),
                    ],
                  ),
                  const SizedBox(height: 24),

                  // History Item 1
                  _buildHistoryItem(
                    "Nov 16, 2025",
                    "2:45 PM",
                    1,
                    "Active",
                    Colors.yellow,
                    () {
                      Navigator.pushNamed(context, '/fault-details');
                    },
                  ),
                  const SizedBox(height: 12),
                  // History Item 2
                  _buildHistoryItem(
                    "Nov 10, 2025",
                    "10:30 AM",
                    0,
                    "Clean",
                    Colors.green,
                    null,
                  ),
                ],
              ),
            ),
          ],
        ),
      ),
    );
  }

  Widget _buildSummaryCard(String label, String value, Color color) {
    return AppCard(
      children: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Text(label, style: const TextStyle(color: Colors.grey, fontSize: 10)),
          const SizedBox(height: 4),
          Text(
            value,
            style: TextStyle(
              color: color,
              fontSize: 20,
              fontWeight: FontWeight.bold,
            ),
          ),
        ],
      ),
    );
  }

  Widget _buildHistoryItem(
    String date,
    String time,
    int faults,
    String status,
    Color color,
    VoidCallback? onTap,
  ) {
    return AppCard(
      onClick: onTap ?? () {},
      borderColor: status != "Clean" ? color.withValues(alpha: 0.2) : null,
      children: Row(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Container(
            padding: const EdgeInsets.all(10),
            decoration: BoxDecoration(
              color: color.withValues(alpha: 0.1),
              borderRadius: BorderRadius.circular(12),
            ),
            child: Icon(
              status == "Clean"
                  ? LucideIcons.checkCircle2
                  : LucideIcons.alertTriangle,
              color: color,
              size: 20,
            ),
          ),
          const SizedBox(width: 16),
          Expanded(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Row(
                  children: [
                    const Icon(
                      LucideIcons.calendar,
                      size: 12,
                      color: Colors.grey,
                    ),
                    const SizedBox(width: 4),
                    Text(
                      "$date • $time",
                      style: const TextStyle(color: Colors.grey, fontSize: 12),
                    ),
                  ],
                ),
                const SizedBox(height: 8),
                Text(
                  faults > 0
                      ? "$faults Fault Codes Detected"
                      : "No Issues Detected",
                  style: const TextStyle(fontWeight: FontWeight.w600),
                ),
                const SizedBox(height: 8),
                Row(
                  children: [
                    Container(
                      width: 6,
                      height: 6,
                      decoration: BoxDecoration(
                        color: color,
                        shape: BoxShape.circle,
                      ),
                    ),
                    const SizedBox(width: 6),
                    Text(status, style: TextStyle(color: color, fontSize: 12)),
                  ],
                ),
              ],
            ),
          ),
        ],
      ),
    );
  }
}
