import 'package:flutter/material.dart';
import 'package:url_launcher/url_launcher.dart';
import '/core/state/app_state.dart';
import '/core/data/demo_data.dart';
import '/core/api/api_client.dart';

class SparePartsScreen extends StatefulWidget {
  const SparePartsScreen({super.key});

  @override
  State<SparePartsScreen> createState() => _SparePartsScreenState();
}

class _SparePartsScreenState extends State<SparePartsScreen> {
  List<Map<String, dynamic>> _parts = [];
  bool _isLoadingApi = false;

  @override
  void initState() {
    super.initState();
    _loadSpareParts();
  }

  Future<void> _loadSpareParts() async {
    final fault = AppState.selectedFaultExplanation;
    final code = fault?['code'] ?? '';

    // Start with demo data
    setState(() {
      _parts = DemoData.sparePartsForFault(code);
    });

    // Try to load from API in background
    if (code.isNotEmpty) {
      setState(() {
        _isLoadingApi = true;
      });

      try {
        final vehicle = AppState.selectedVehicle;
        final make = vehicle['make']?.toString() ?? '';
        final model = vehicle['model']?.toString() ?? '';
        final year = vehicle['year']?.toString() ?? '';

        final apiParts = await ApiClient().recommendSpareParts(
          faultCode: code,
          vehicleMake: make,
          vehicleModel: model,
          vehicleYear: year,
        );

        if (apiParts.isNotEmpty && mounted) {
          setState(() {
            _parts = apiParts;
          });
        }
      } catch (e) {
        // Keep demo data if API fails
        debugPrint('Failed to load spare parts from API: $e');
      } finally {
        if (mounted) {
          setState(() {
            _isLoadingApi = false;
          });
        }
      }
    }
  }

  Future<void> _searchOnline(BuildContext context, String query) async {
    final url = Uri.https('www.google.com', '/search', {
      'tbm': 'shop',
      'q': query,
    });

    try {
      await launchUrl(url, mode: LaunchMode.externalApplication);
    } catch (_) {
      if (context.mounted) {
        ScaffoldMessenger.of(context).showSnackBar(
          const SnackBar(
            content: Text('Could not open browser for online search.'),
          ),
        );
      }
    }
  }

  @override
  Widget build(BuildContext context) {
    final fault = AppState.selectedFaultExplanation;

    return Scaffold(
      backgroundColor: const Color(0xFF0F1115),
      appBar: AppBar(
        backgroundColor: const Color(0xFF0F1115),
        foregroundColor: Colors.white,
        title: const Text('Recommended Spare Parts'),
        actions: [
          if (_isLoadingApi)
            const Padding(
              padding: EdgeInsets.all(16),
              child: SizedBox(
                width: 20,
                height: 20,
                child: CircularProgressIndicator(
                  strokeWidth: 2,
                  valueColor: AlwaysStoppedAnimation<Color>(Colors.white),
                ),
              ),
            ),
        ],
      ),
      body: ListView(
        padding: const EdgeInsets.all(24),
        children: [
          if (fault != null)
            Container(
              padding: const EdgeInsets.all(16),
              decoration: BoxDecoration(
                color: const Color(0xFF1A1C21),
                borderRadius: BorderRadius.circular(18),
                border: Border.all(color: Colors.white12),
              ),
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  const Text(
                    'Based on Detected Fault',
                    style: TextStyle(
                      color: Colors.white,
                      fontWeight: FontWeight.bold,
                    ),
                  ),
                  const SizedBox(height: 8),
                  Text(
                    '${fault['code']} - ${fault['title']}',
                    style: const TextStyle(color: Colors.white70),
                  ),
                  if (_isLoadingApi)
                    const Padding(
                      padding: EdgeInsets.only(top: 8),
                      child: Text(
                        'Loading AI recommendations...',
                        style: TextStyle(
                          color: Colors.blueAccent,
                          fontSize: 12,
                        ),
                      ),
                    ),
                ],
              ),
            ),
          const SizedBox(height: 20),
          ..._parts.map(
            (part) => Padding(
              padding: const EdgeInsets.only(bottom: 14),
              child: Container(
                padding: const EdgeInsets.all(16),
                decoration: BoxDecoration(
                  color: const Color(0xFF1A1C21),
                  borderRadius: BorderRadius.circular(18),
                  border: Border.all(color: Colors.white12),
                ),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    Text(
                      part['name'],
                      style: const TextStyle(
                        color: Colors.white,
                        fontSize: 17,
                        fontWeight: FontWeight.bold,
                      ),
                    ),
                    const SizedBox(height: 8),
                    Text(
                      'Estimated Price: ${part['price']}',
                      style: const TextStyle(
                        color: Colors.greenAccent,
                        fontWeight: FontWeight.w600,
                      ),
                    ),
                    const SizedBox(height: 14),
                    OutlinedButton(
                      onPressed: () {
                        final vehicle = AppState.selectedVehicle;
                        final vin = vehicle['vin']?.toString().trim() ?? '';
                        final year = vehicle['year']?.toString().trim() ?? '';
                        final make = vehicle['make']?.toString().trim() ?? '';
                        final model = vehicle['model']?.toString().trim() ?? '';
                        final faultCode =
                            fault?['code']?.toString().trim() ?? '';

                        final vehicleName = [
                          year,
                          make,
                          model,
                        ].where((value) => value.isNotEmpty).join(' ');

                        final partName = part['name']?.toString().trim() ?? '';
                        final partQuery = part['query']?.toString().trim();

                        final query = <String>[
                          if (partQuery != null && partQuery.isNotEmpty)
                            partQuery,
                          if (partName.isNotEmpty) partName,
                          if (faultCode.isNotEmpty) faultCode,
                          if (vehicleName.isNotEmpty) vehicleName,
                          if (vin.isNotEmpty) 'VIN $vin',
                        ].join(' ').trim();

                        _searchOnline(context, query);
                      },
                      style: OutlinedButton.styleFrom(
                        foregroundColor: Colors.white,
                        side: const BorderSide(color: Color(0xFF3B82F6)),
                        padding: const EdgeInsets.symmetric(vertical: 14),
                      ),
                      child: const Text('Search Online'),
                    ),
                  ],
                ),
              ),
            ),
          ),
        ],
      ),
    );
  }
}
