import 'package:flutter/material.dart';
import 'package:flutter/cupertino.dart';
import 'package:google_fonts/google_fonts.dart';
import 'package:firebase_core/firebase_core.dart';
import 'package:firebase_auth/firebase_auth.dart';

import 'firebase_options.dart';

import 'screens/home_dashboard.dart';
import 'screens/login_page.dart';
import 'features/diagnostics/presentation/live_diagnostics_screen.dart';
import 'screens/diagnostic_history.dart';
import 'features/faults/presentation/fault_details_screen.dart';
import 'features/faults/presentation/fault_summary_screen.dart';
import 'features/marketplace/presentation/garage_list_screen.dart';
import 'features/marketplace/presentation/garage_details_screen.dart';
import 'screens/forgot_password_screen.dart';
import 'screens/garage_chat.dart';
import 'screens/help_support_screen.dart';
import 'screens/my_quotes_screen.dart';
import 'screens/marketplace_menu.dart';
import 'screens/my_vehicle.dart';
import 'screens/profile_info_screen.dart';
import 'screens/sign_up_screen.dart';
import 'screens/edit_vehicle_screen.dart';
import 'screens/settings_screen.dart';
import 'features/obd/presentation/obd_connect_screen.dart';
import 'screens/obd_error.dart';
import 'features/marketplace/presentation/spare_parts_screen.dart';
import '../screens/splash_screen.dart';

Future<void> main() async {
  WidgetsFlutterBinding.ensureInitialized();
  await Firebase.initializeApp(options: DefaultFirebaseOptions.currentPlatform);

  if (FirebaseAuth.instance.currentUser == null) {
    await FirebaseAuth.instance.signInAnonymously();
  }

  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'AutoXpert',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(
        scaffoldBackgroundColor: const Color(0xFF0F1115),
        brightness: Brightness.dark,
        textTheme: GoogleFonts.interTextTheme(
          Theme.of(context).textTheme.apply(
            bodyColor: Colors.white,
            displayColor: Colors.white,
          ),
        ),
        useMaterial3: true,
        pageTransitionsTheme: const PageTransitionsTheme(
          builders: {
            TargetPlatform.android: CupertinoPageTransitionsBuilder(),
            TargetPlatform.iOS: CupertinoPageTransitionsBuilder(),
          },
        ),
      ),
      initialRoute: '/',
      onGenerateRoute: (settings) {
        return CupertinoPageRoute(
          builder: (context) => _getPage(settings.name),
          settings: settings,
        );
      },
    );
  }

  Widget _getPage(String? name) {
    switch (name) {
      case '/':
        return const SplashScreen();
      case '/login':
        return const LoginPage();
      case '/home':
        return const HomeDashboard();
      case '/live-diagnostics':
        return const LiveDiagnosticsScreen();
      case '/spare-parts':
        return const SparePartsScreen();
      case '/diagnostic-history':
        return const DiagnosticHistory();
      case '/fault-details':
        return const FaultDetailsScreen();
      case '/fault-summary':
        return const FaultSummaryScreen();
      case '/garage-list':
        return const GarageList();
      case '/garage-details':
        return const GarageDetails();
      case '/garage-chat':
        return const GarageChat();
      case '/marketplace':
        return const MarketplaceMenu();
      case '/my-vehicle':
        return const MyVehiclePage();
      case '/profile-info':
        return const ProfileInfoScreen();
      case '/settings':
        return const SettingsScreen();
      case '/help-support':
        return const HelpSupportScreen();
      case '/my-quotes':
        return const MyQuotesScreen();
      case '/edit-vehicle':
        return const EditVehicleScreen();
      case '/forgot-password':
        return const ForgotPasswordScreen();
      case '/sign-up':
        return const SignUpScreen();
      case '/obd-connect':
        return const OBDConnect();
      case '/obd-error':
        return const OBDError();
      default:
        return const SplashScreen();
    }
  }
}
