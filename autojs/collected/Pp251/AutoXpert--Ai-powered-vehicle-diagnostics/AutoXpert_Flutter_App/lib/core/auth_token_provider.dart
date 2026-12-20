import 'package:firebase_auth/firebase_auth.dart';

class AuthTokenProvider {
  static Future<String?> getIdToken() async {
    final user = FirebaseAuth.instance.currentUser;
    if (user == null) return null;
    return user.getIdToken(true); // Firebase ID token (JWT)
  }
}
