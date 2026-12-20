import '../services/user_profile_service.dart';

class AppState {
  static String? selectedFaultCode;
  static Map<String, dynamic>? selectedFaultExplanation;

  static String currentUserName = 'Driver';
  static String currentUserEmail = '';

  static Map<String, dynamic> selectedVehicle = {
    'make': 'Unknown',
    'model': 'Unknown',
    'year': 'Unknown',
    'vin': '',
    'mileage': null,
    'engine': 'Unknown',
    'transmission': 'Unknown',
  };

  static Future<void> bootstrapFromCloud() async {
    await UserProfileService.ensureUserProfileExists();

    final profile = await UserProfileService.loadUserProfile();
    currentUserName =
        (profile['display_name']?.toString().trim().isNotEmpty ?? false)
        ? profile['display_name'].toString().trim()
        : 'Driver';

    currentUserEmail = profile['email']?.toString() ?? '';

    final vehicle = await UserProfileService.loadCurrentVehicle();
    if (vehicle.isNotEmpty) {
      selectedVehicle = {...selectedVehicle, ...vehicle};
    }
  }

  static void setSelectedFault({
    required String code,
    required Map<String, dynamic> explanation,
  }) {
    selectedFaultCode = code;
    selectedFaultExplanation = explanation;
  }

  static void clearFault() {
    selectedFaultCode = null;
    selectedFaultExplanation = null;
  }

  static void setVehicle({
    String? make,
    String? model,
    String? year,
    String? vin,
    String? mileage,
    String? engine,
    String? transmission,
  }) {
    if (make != null) selectedVehicle['make'] = make;
    if (model != null) selectedVehicle['model'] = model;
    if (year != null) selectedVehicle['year'] = year;
    if (vin != null) selectedVehicle['vin'] = vin;
    if (mileage != null) selectedVehicle['mileage'] = mileage;
    if (engine != null) selectedVehicle['engine'] = engine;
    if (transmission != null) selectedVehicle['transmission'] = transmission;
  }

  static Future<void> persistVehicle() async {
    await UserProfileService.saveCurrentVehicle(selectedVehicle);
  }

  static Future<void> setVehicleAndPersist({
    String? make,
    String? model,
    String? year,
    String? vin,
    String? mileage,
    String? engine,
    String? transmission,
  }) async {
    setVehicle(
      make: make,
      model: model,
      year: year,
      vin: vin,
      mileage: mileage,
      engine: engine,
      transmission: transmission,
    );
    await persistVehicle();
  }
}
