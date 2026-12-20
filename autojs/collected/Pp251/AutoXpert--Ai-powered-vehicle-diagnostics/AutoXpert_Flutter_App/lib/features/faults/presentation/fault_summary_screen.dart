import 'package:flutter/material.dart';

import '../../../core/ai_service.dart';
import '../../../core/state/diagnostic_session_store.dart';

class FaultSummaryScreen extends StatefulWidget {
  const FaultSummaryScreen({super.key});

  @override
  State<FaultSummaryScreen> createState() => _FaultSummaryScreenState();
}

class _FaultSummaryScreenState extends State<FaultSummaryScreen> {
  final AIService _aiService = AIService();

  final Map<String, Map<String, dynamic>> _cache = {};
  bool _loading = false;

  Future<Map<String, dynamic>> _getFault(String code) async {
    if (_cache.containsKey(code)) return _cache[code]!;

    final data = await _aiService.explain(code);
    _cache[code] = data;
    return data;
  }

  Future<void> _openFault(String code) async {
    try {
      setState(() => _loading = true);

      final data = await _getFault(code);

      DiagnosticSessionStore.selectedCode = code;
      DiagnosticSessionStore.selectedExplanation = data;

      if (!mounted) return;
      Navigator.pushNamed(context, '/fault-details');
    } catch (e) {
      if (!mounted) return;
      ScaffoldMessenger.of(
        context,
      ).showSnackBar(SnackBar(content: Text('Failed to load fault: $e')));
    } finally {
      if (mounted) setState(() => _loading = false);
    }
  }

  Color _severityColor(String severity) {
    switch (severity.toLowerCase()) {
      case 'high':
        return Colors.redAccent;
      case 'medium':
        return Colors.amber;
      case 'low':
        return Colors.lightBlueAccent;
      default:
        return Colors.grey;
    }
  }

  @override
  Widget build(BuildContext context) {
    final dtcCodes = DiagnosticSessionStore.dtcCodes;

    return Scaffold(
      backgroundColor: const Color(0xFF0F1115),
      appBar: AppBar(
        backgroundColor: const Color(0xFF0F1115),
        foregroundColor: Colors.white,
        title: const Text('Fault Summary'),
      ),
      body: Stack(
        children: [
          if (dtcCodes.isEmpty)
            const Center(
              child: Text(
                'No fault codes detected.',
                style: TextStyle(color: Colors.white70),
              ),
            )
          else
            ListView.separated(
              padding: const EdgeInsets.all(24),
              itemCount: dtcCodes.length,
              separatorBuilder: (_, __) => const SizedBox(height: 14),
              itemBuilder: (context, index) {
                final code = dtcCodes[index];

                return FutureBuilder<Map<String, dynamic>>(
                  future: _getFault(code),
                  builder: (context, snapshot) {
                    if (!snapshot.hasData) {
                      return _loadingCard(code);
                    }

                    final data = snapshot.data!;
                    final title = data['title'] ?? 'Unknown fault';
                    final severity = data['severity'] ?? 'Unknown';
                    final cost = data['estimated_cost'] ?? 'N/A';

                    return GestureDetector(
                      onTap: () => _openFault(code),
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
                            Row(
                              children: [
                                Text(
                                  code,
                                  style: const TextStyle(
                                    color: Colors.white,
                                    fontSize: 18,
                                    fontWeight: FontWeight.bold,
                                  ),
                                ),
                                const SizedBox(width: 10),
                                Container(
                                  padding: const EdgeInsets.symmetric(
                                    horizontal: 8,
                                    vertical: 4,
                                  ),
                                  decoration: BoxDecoration(
                                    color: _severityColor(
                                      severity,
                                    ).withOpacity(0.15),
                                    borderRadius: BorderRadius.circular(8),
                                  ),
                                  child: Text(
                                    severity,
                                    style: TextStyle(
                                      color: _severityColor(severity),
                                      fontSize: 12,
                                    ),
                                  ),
                                ),
                                const Spacer(),
                                const Icon(
                                  Icons.chevron_right,
                                  color: Colors.grey,
                                ),
                              ],
                            ),
                            const SizedBox(height: 10),
                            Text(
                              title,
                              style: const TextStyle(
                                color: Colors.white,
                                fontSize: 15,
                              ),
                            ),
                            const SizedBox(height: 10),
                            Text(
                              'Estimated Cost: $cost',
                              style: const TextStyle(
                                color: Colors.greenAccent,
                                fontWeight: FontWeight.w600,
                              ),
                            ),
                          ],
                        ),
                      ),
                    );
                  },
                );
              },
            ),
          if (_loading)
            Container(
              color: Colors.black45,
              child: const Center(child: CircularProgressIndicator()),
            ),
        ],
      ),
    );
  }

  Widget _loadingCard(String code) {
    return Container(
      padding: const EdgeInsets.all(16),
      decoration: BoxDecoration(
        color: const Color(0xFF1A1C21),
        borderRadius: BorderRadius.circular(16),
      ),
      child: Text(
        '$code - Loading...',
        style: const TextStyle(color: Colors.white70),
      ),
    );
  }
}
