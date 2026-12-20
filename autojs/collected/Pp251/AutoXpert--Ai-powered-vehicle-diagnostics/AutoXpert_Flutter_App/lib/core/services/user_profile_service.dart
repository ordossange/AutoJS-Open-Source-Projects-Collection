import 'package:cloud_firestore/cloud_firestore.dart';
import 'package:firebase_auth/firebase_auth.dart';

class UserProfileService {
  static final FirebaseAuth _auth = FirebaseAuth.instance;
  static final FirebaseFirestore _db = FirebaseFirestore.instance;

  static User? get currentUser => _auth.currentUser;

  static String _fallbackDisplayName(User user) {
    final email = user.email?.trim();
    if (email != null && email.isNotEmpty && email.contains('@')) {
      return email.split('@').first;
    }
    return 'Driver';
  }

  static Future<void> ensureUserProfileExists() async {
    final user = currentUser;
    if (user == null) {
      throw Exception('No Firebase user signed in.');
    }

    final doc = _db.collection('users').doc(user.uid);

    await doc.set({
      'uid': user.uid,
      'email': user.email ?? '',
      'display_name': (user.displayName?.trim().isNotEmpty ?? false)
          ? user.displayName!.trim()
          : _fallbackDisplayName(user),
      'last_login_at': FieldValue.serverTimestamp(),
      'updated_at': FieldValue.serverTimestamp(),
    }, SetOptions(merge: true));
  }

  static Future<Map<String, dynamic>> loadUserProfile() async {
    final user = currentUser;
    if (user == null) return {};

    final snap = await _db.collection('users').doc(user.uid).get();
    return snap.data() ?? {};
  }

  static Future<Map<String, dynamic>> loadCurrentVehicle() async {
    final user = currentUser;
    if (user == null) return {};

    final snap = await _db.collection('users').doc(user.uid).get();
    final data = snap.data() ?? {};
    final vehicle = data['current_vehicle'];

    if (vehicle is Map<String, dynamic>) {
      return vehicle;
    }

    if (vehicle is Map) {
      return Map<String, dynamic>.from(vehicle);
    }

    return {};
  }

  static Future<void> saveCurrentVehicle(Map<String, dynamic> vehicle) async {
    final user = currentUser;
    if (user == null) {
      throw Exception('No Firebase user signed in.');
    }

    final cleaned = <String, dynamic>{};
    for (final entry in vehicle.entries) {
      if (entry.value != null) {
        cleaned[entry.key] = entry.value;
      }
    }

    await _db.collection('users').doc(user.uid).set({
      'current_vehicle': cleaned,
      'vehicle_updated_at': FieldValue.serverTimestamp(),
      'updated_at': FieldValue.serverTimestamp(),
    }, SetOptions(merge: true));
  }
}
