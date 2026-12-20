import 'dart:convert';
import 'package:http/http.dart' as http;
import 'package:firebase_auth/firebase_auth.dart';
import 'api_config.dart';

class ApiClient {
  Future<String?> _token() async {
    final user = FirebaseAuth.instance.currentUser;
    if (user == null) return null;
    return user.getIdToken(true);
  }

  Map<String, String> _headers({String? token}) {
    return {
      'Content-Type': 'application/json',
      if (token != null) 'Authorization': 'Bearer $token',
    };
  }

  Future<Map<String, dynamic>> health() async {
    final url = Uri.parse('${ApiConfig.baseUrl}/health');
    final res = await http.get(url);

    if (res.statusCode == 200) {
      return jsonDecode(res.body) as Map<String, dynamic>;
    }
    throw Exception('Backend error: ${res.statusCode} ${res.body}');
  }

  Future<Map<String, dynamic>> diagnosticsScan({
    required Map<String, dynamic> payload,
  }) async {
    final url = Uri.parse('${ApiConfig.baseUrl}/diagnostics/scan');

    final t = await _token();
    if (t == null) {
      throw Exception(
        'No Firebase user signed in. Cannot call protected APIs.',
      );
    }

    final res = await http.post(
      url,
      headers: _headers(token: t),
      body: jsonEncode(payload),
    );

    if (res.statusCode == 200) {
      return jsonDecode(res.body) as Map<String, dynamic>;
    }

    throw Exception('Backend error: ${res.statusCode} ${res.body}');
  }

  Future<Map<String, dynamic>> decodeVin({required String vin}) async {
    final url = Uri.parse('${ApiConfig.baseUrl}/diagnostics/decode-vin');

    final t = await _token();
    if (t == null) {
      throw Exception(
        'No Firebase user signed in. Cannot call protected APIs.',
      );
    }

    final res = await http.post(
      url,
      headers: _headers(token: t),
      body: jsonEncode({'vin': vin}),
    );

    if (res.statusCode == 200) {
      return jsonDecode(res.body) as Map<String, dynamic>;
    }

    throw Exception('VIN decode failed: ${res.statusCode} ${res.body}');
  }

  Future<List<Map<String, dynamic>>> recommendSpareParts({
    required String faultCode,
    required String vehicleMake,
    required String vehicleModel,
    required String vehicleYear,
  }) async {
    final url = Uri.parse(
      '${ApiConfig.baseUrl}/diagnostics/recommend-spare-parts',
    );

    final t = await _token();
    if (t == null) {
      throw Exception(
        'No Firebase user signed in. Cannot call protected APIs.',
      );
    }

    final res = await http.post(
      url,
      headers: _headers(token: t),
      body: jsonEncode({
        'fault_code': faultCode,
        'vehicle_make': vehicleMake,
        'vehicle_model': vehicleModel,
        'vehicle_year': vehicleYear,
      }),
    );

    if (res.statusCode == 200) {
      final data = jsonDecode(res.body) as Map<String, dynamic>;
      return (data['parts'] as List).cast<Map<String, dynamic>>();
    }

    throw Exception(
      'Spare parts recommendation failed: ${res.statusCode} ${res.body}',
    );
  }

  Future<Map<String, dynamic>> getMockScan() async {
    final url = Uri.parse('${ApiConfig.baseUrl}/phase1/mock-scan');
    final res = await http.get(url);

    if (res.statusCode == 200) {
      return jsonDecode(res.body) as Map<String, dynamic>;
    }

    throw Exception('Mock scan failed: ${res.statusCode} ${res.body}');
  }

  Future<Map<String, dynamic>> getFaultExplanation({
    required String code,
    String? make,
    String? model,
    int? year,
    String? engine,
  }) async {
    final url = Uri.parse('${ApiConfig.baseUrl}/diagnostics/fault-details');

    final t = await _token();
    if (t == null) {
      throw Exception(
        'No Firebase user signed in. Cannot call protected APIs.',
      );
    }

    final payload = {
      'code': code,
      'make': make,
      'model': model,
      'year': year,
      'engine': engine,
    };

    final res = await http.post(
      url,
      headers: _headers(token: t),
      body: jsonEncode(payload),
    );

    if (res.statusCode == 200) {
      return jsonDecode(res.body) as Map<String, dynamic>;
    }

    throw Exception('Fault explanation failed: ${res.statusCode} ${res.body}');
  }

  Future<Map<String, dynamic>> chatAssistant({
    required String message,
    String? faultCode,
    String? faultTitle,
    String? faultDescription,
    Map<String, dynamic>? liveData,
  }) async {
    final url = Uri.parse('${ApiConfig.baseUrl}/assistant/chat');

    final t = await _token();
    if (t == null) {
      throw Exception(
        'No Firebase user signed in. Cannot call protected APIs.',
      );
    }

    final payload = {
      'message': message,
      'fault_code': faultCode,
      'fault_title': faultTitle,
      'fault_description': faultDescription,
      'live_data': liveData ?? {},
    };

    final res = await http.post(
      url,
      headers: _headers(token: t),
      body: jsonEncode(payload),
    );

    if (res.statusCode == 200) {
      return jsonDecode(res.body) as Map<String, dynamic>;
    }

    throw Exception('AI chatbot failed: ${res.statusCode} ${res.body}');
  }
}
