import 'package:flutter/material.dart';
import 'package:url_launcher/url_launcher.dart';
import 'package:whatsapp_unilink/whatsapp_unilink.dart';
import '/core/state/app_state.dart';

class GarageDetails extends StatelessWidget {
  const GarageDetails({super.key});

  Future<void> _openWhatsApp(
    BuildContext context, {
    required String phone,
    required String garageName,
    required String messageText,
  }) async {
    final cleanedPhone = phone.replaceAll(RegExp(r'[^0-9]'), '');
    final link = WhatsAppUnilink(
      phoneNumber: '+$cleanedPhone',
      text: messageText,
    );

    try {
      await launchUrl(link.asUri(), mode: LaunchMode.externalApplication);
    } catch (e) {
      if (context.mounted) {
        ScaffoldMessenger.of(context).showSnackBar(
          const SnackBar(content: Text('Could not open WhatsApp')),
        );
      }
    }
  }

  @override
  Widget build(BuildContext context) {
    final garage =
        ModalRoute.of(context)?.settings.arguments as Map<String, dynamic>?;

    if (garage == null) {
      return Scaffold(
        backgroundColor: const Color(0xFF0F1115),
        appBar: AppBar(
          backgroundColor: const Color(0xFF0F1115),
          foregroundColor: Colors.white,
          title: const Text('Garage Details'),
        ),
        body: const Center(
          child: Text(
            'No garage selected.',
            style: TextStyle(color: Colors.white),
          ),
        ),
      );
    }

    final fault = AppState.selectedFaultExplanation;
    final faultCode = fault?['code'] ?? 'Unknown Code';
    final faultTitle = fault?['title'] ?? 'vehicle issue';
    final faultExplanation = fault?['description'] ?? '';

    final message =
        'Hello ${garage['name']}, I found your garage through AutoXpert. '
        'My car has fault code $faultCode ($faultTitle). '
        '${faultExplanation.isNotEmpty ? '$faultExplanation ' : ''}'
        'Can you please assist with inspection and repair estimate?';

    return Scaffold(
      backgroundColor: const Color(0xFF0F1115),
      appBar: AppBar(
        backgroundColor: const Color(0xFF0F1115),
        foregroundColor: Colors.white,
        title: const Text('Garage Details'),
      ),
      body: ListView(
        padding: const EdgeInsets.all(24),
        children: [
          _card(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Text(
                  garage['name'],
                  style: const TextStyle(
                    color: Colors.white,
                    fontSize: 22,
                    fontWeight: FontWeight.bold,
                  ),
                ),
                const SizedBox(height: 12),
                Text(
                  garage['speciality'],
                  style: const TextStyle(color: Colors.grey, fontSize: 15),
                ),
                const SizedBox(height: 12),
                Text(
                  garage['address'],
                  style: const TextStyle(color: Colors.white70),
                ),
                const SizedBox(height: 10),
                Text(
                  'Phone: ${garage['phone']}',
                  style: const TextStyle(color: Colors.white),
                ),
                const SizedBox(height: 10),
                Text(
                  'Rating: ⭐ ${garage['rating']}',
                  style: const TextStyle(color: Colors.amber),
                ),
                const SizedBox(height: 10),
                Text(
                  'Hours: ${garage['hours']}',
                  style: const TextStyle(color: Colors.white70),
                ),
                const SizedBox(height: 10),
                Text(
                  'Estimated Inspection: ${garage['estimatedInspectionCostAed']}',
                  style: const TextStyle(
                    color: Colors.greenAccent,
                    fontWeight: FontWeight.w600,
                  ),
                ),
              ],
            ),
          ),
          const SizedBox(height: 20),
          if (fault != null)
            _card(
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  const Text(
                    'Detected Fault',
                    style: TextStyle(
                      color: Colors.white,
                      fontWeight: FontWeight.bold,
                    ),
                  ),
                  const SizedBox(height: 10),
                  Text(
                    '${fault['code']} - ${fault['title']}',
                    style: const TextStyle(color: Colors.white70),
                  ),
                  const SizedBox(height: 8),
                  Text(
                    'Estimated Repair Cost: ${fault['estimated_cost_aed'] ?? 'AED 0 - AED 0'}',
                    style: const TextStyle(
                      color: Colors.greenAccent,
                      fontWeight: FontWeight.w600,
                    ),
                  ),
                ],
              ),
            ),
          const SizedBox(height: 24),
          ElevatedButton(
            onPressed: () => _openWhatsApp(
              context,
              phone: garage['phone'],
              garageName: garage['name'],
              messageText: message,
            ),
            style: ElevatedButton.styleFrom(
              backgroundColor: const Color(0xFF25D366),
              foregroundColor: Colors.white,
              padding: const EdgeInsets.symmetric(vertical: 18),
            ),
            child: const Text('Chat Now on WhatsApp'),
          ),
        ],
      ),
    );
  }

  Widget _card({required Widget child}) {
    return Container(
      width: double.infinity,
      padding: const EdgeInsets.all(16),
      decoration: BoxDecoration(
        color: const Color(0xFF1A1C21),
        borderRadius: BorderRadius.circular(18),
        border: Border.all(color: Colors.white12),
      ),
      child: child,
    );
  }
}
