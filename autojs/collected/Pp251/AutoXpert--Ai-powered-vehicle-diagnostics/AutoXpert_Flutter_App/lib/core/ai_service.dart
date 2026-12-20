import '../core/api/api_client.dart';

class AIService {
  final ApiClient _apiClient = ApiClient();

  Future<Map<String, dynamic>> explain(
    String code, {
    String? make,
    String? model,
    int? year,
    String? engine,
  }) async {
    try {
      return await _apiClient.getFaultExplanation(
        code: code,
        make: make,
        model: model,
        year: year,
        engine: engine,
      );
    } catch (_) {
      return _localFallback(code);
    }
  }

  static const Map<String, Map<String, dynamic>> _knownFaultFallbacks = {
    'P0043': {
      'code': 'P0043',
      'title': 'Heated Oxygen Sensor Heater Control Circuit Low',
      'severity': 'Medium',
      'description':
          'P0043 indicates a low signal or control issue in the heated oxygen sensor heater circuit, typically affecting bank 1 sensor 3.',
      'causes': [
        'Faulty oxygen sensor heater',
        'Damaged wiring or connector',
        'Short to ground in the heater circuit',
        'Exhaust-side sensor failure',
      ],
      'recommended_actions': [
        'Inspect oxygen sensor wiring and connector',
        'Measure heater circuit resistance',
        'Replace the affected oxygen sensor if necessary',
        'Check for wiring shorts and heat damage near the exhaust',
      ],
      'safe_to_drive':
          'Usually yes for short distances, but avoid prolonged driving until fixed.',
      'estimated_cost': 'AED 250 - AED 600',
      'spare_parts': [
        'Oxygen sensor',
        'Sensor connector repair kit',
        'Wiring repair sleeves',
      ],
    },
  };

  Map<String, dynamic> _localFallback(String code) {
    final upperCode = code.toUpperCase().trim();
    if (_knownFaultFallbacks.containsKey(upperCode)) {
      return _knownFaultFallbacks[upperCode]!;
    }

    return {
      'code': code,
      'title': 'Unknown Fault Code',
      'severity': 'Unknown',
      'description': 'No detailed explanation is available yet for this code.',
      'causes': ['Manufacturer-specific or unsupported fault'],
      'recommended_actions': ['Run a professional diagnostic inspection'],
      'safe_to_drive':
          'Use caution. If drivability is poor or warning lights flash, stop driving.',
      'estimated_cost': 'N/A',
      'spare_parts': <String>[],
    };
  }
}
