import 'package:flutter/material.dart';
import '/core/data/demo_data.dart';

class GarageList extends StatefulWidget {
  const GarageList({super.key});

  @override
  State<GarageList> createState() => _GarageListState();
}

class _GarageListState extends State<GarageList> {
  final TextEditingController _searchController = TextEditingController();
  String _filter = 'All';

  List<Map<String, dynamic>> get _filteredGarages {
    List<Map<String, dynamic>> list = DemoData.garages.where((garage) {
      final q = _searchController.text.trim().toLowerCase();
      final matchesText =
          q.isEmpty ||
          garage['name'].toString().toLowerCase().contains(q) ||
          garage['address'].toString().toLowerCase().contains(q) ||
          garage['speciality'].toString().toLowerCase().contains(q);

      final matchesFilter = switch (_filter) {
        'Open Now' => garage['openNow'] == true,
        'Top Rated' => true,
        _ => true,
      };

      return matchesText && matchesFilter;
    }).toList();

    if (_filter == 'Top Rated') {
      list.sort(
        (a, b) => (b['rating'] as double).compareTo(a['rating'] as double),
      );
    }

    return list;
  }

  @override
  Widget build(BuildContext context) {
    final garages = _filteredGarages;

    return Scaffold(
      backgroundColor: const Color(0xFF0F1115),
      appBar: AppBar(
        backgroundColor: const Color(0xFF0F1115),
        foregroundColor: Colors.white,
        title: const Text('Nearby Garages'),
      ),
      body: Padding(
        padding: const EdgeInsets.all(24),
        child: Column(
          children: [
            TextField(
              controller: _searchController,
              onChanged: (_) => setState(() {}),
              style: const TextStyle(color: Colors.white),
              decoration: InputDecoration(
                hintText: 'Search garages...',
                hintStyle: const TextStyle(color: Colors.grey),
                filled: true,
                fillColor: const Color(0xFF1A1C21),
                border: OutlineInputBorder(
                  borderRadius: BorderRadius.circular(16),
                  borderSide: BorderSide.none,
                ),
                prefixIcon: const Icon(Icons.search, color: Colors.grey),
              ),
            ),
            const SizedBox(height: 16),
            Row(
              children: [
                _chip('All'),
                const SizedBox(width: 8),
                _chip('Open Now'),
                const SizedBox(width: 8),
                _chip('Top Rated'),
              ],
            ),
            const SizedBox(height: 20),
            Expanded(
              child: ListView.separated(
                itemCount: garages.length,
                separatorBuilder: (_, __) => const SizedBox(height: 14),
                itemBuilder: (context, index) {
                  final g = garages[index];
                  final isOpen = g['openNow'] == true;

                  return GestureDetector(
                    onTap: () {
                      Navigator.pushNamed(
                        context,
                        '/garage-details',
                        arguments: g,
                      );
                    },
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
                          Row(
                            children: [
                              Expanded(
                                child: Text(
                                  g['name'],
                                  style: const TextStyle(
                                    color: Colors.white,
                                    fontSize: 17,
                                    fontWeight: FontWeight.bold,
                                  ),
                                ),
                              ),
                              Container(
                                padding: const EdgeInsets.symmetric(
                                  horizontal: 10,
                                  vertical: 6,
                                ),
                                decoration: BoxDecoration(
                                  color: isOpen
                                      ? Colors.green.withOpacity(0.12)
                                      : Colors.red.withOpacity(0.12),
                                  borderRadius: BorderRadius.circular(12),
                                ),
                                child: Text(
                                  isOpen ? 'Open' : 'Closed',
                                  style: TextStyle(
                                    color: isOpen ? Colors.green : Colors.red,
                                    fontSize: 12,
                                    fontWeight: FontWeight.w600,
                                  ),
                                ),
                              ),
                            ],
                          ),
                          const SizedBox(height: 8),
                          Text(
                            g['speciality'],
                            style: const TextStyle(color: Colors.grey),
                          ),
                          const SizedBox(height: 8),
                          Text(
                            g['address'],
                            style: const TextStyle(color: Colors.grey),
                          ),
                          const SizedBox(height: 10),
                          Row(
                            children: [
                              Text(
                                '⭐ ${g['rating']}',
                                style: const TextStyle(color: Colors.amber),
                              ),
                              const SizedBox(width: 16),
                              Expanded(
                                child: Text(
                                  'Inspection: ${g['estimatedInspectionCostAed']}',
                                  style: const TextStyle(
                                    color: Colors.greenAccent,
                                    fontWeight: FontWeight.w600,
                                  ),
                                  overflow: TextOverflow.ellipsis,
                                ),
                              ),
                            ],
                          ),
                        ],
                      ),
                    ),
                  );
                },
              ),
            ),
          ],
        ),
      ),
    );
  }

  Widget _chip(String label) {
    final active = _filter == label;

    return GestureDetector(
      onTap: () => setState(() => _filter = label),
      child: Container(
        padding: const EdgeInsets.symmetric(horizontal: 14, vertical: 10),
        decoration: BoxDecoration(
          color: active ? const Color(0xFF3B82F6) : const Color(0xFF1A1C21),
          borderRadius: BorderRadius.circular(12),
          border: Border.all(
            color: active ? Colors.transparent : Colors.white12,
          ),
        ),
        child: Text(
          label,
          style: TextStyle(
            color: active ? Colors.white : Colors.grey[300],
            fontWeight: FontWeight.w600,
          ),
        ),
      ),
    );
  }
}
