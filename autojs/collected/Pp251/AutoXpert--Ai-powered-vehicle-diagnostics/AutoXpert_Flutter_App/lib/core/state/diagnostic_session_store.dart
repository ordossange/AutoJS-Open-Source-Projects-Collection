class DiagnosticSessionStore {
  static int? rpm;
  static int? speed;
  static int? coolantTemp;
  static List<String> dtcCodes = [];

  static String? selectedCode;
  static Map<String, dynamic>? selectedExplanation;

  static void reset() {
    rpm = null;
    speed = null;
    coolantTemp = null;
    dtcCodes = [];
    selectedCode = null;
    selectedExplanation = null;
  }
}
