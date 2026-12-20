import 'package:flutter/material.dart';
import 'package:lucide_icons/lucide_icons.dart';
import '../common/top_bar.dart';
import '../common/primary_button.dart';

class OBDError extends StatelessWidget {
  const OBDError({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: SafeArea(
        child: Column(
          children: [
            TopBar(
              title: "Connection Failed",
              onBack: () => Navigator.pop(context),
            ),

            Expanded(
              child: Padding(
                padding: const EdgeInsets.all(24.0),
                child: Column(
                  children: [
                    const Spacer(),

                    // Error Icon
                    Container(
                      width: 120,
                      height: 120,
                      decoration: BoxDecoration(
                        color: Colors.red.withValues(alpha: 0.1),
                        shape: BoxShape.circle,
                      ),
                      child: const Icon(
                        LucideIcons.alertCircle,
                        color: Colors.red,
                        size: 64,
                      ),
                    ),

                    const SizedBox(height: 32),

                    const Text(
                      "Connection Failed",
                      style: TextStyle(
                        fontSize: 24,
                        fontWeight: FontWeight.bold,
                      ),
                    ),
                    const SizedBox(height: 12),
                    Text(
                      "Unable to connect to your OBD-II adapter. Please check the following:",
                      textAlign: TextAlign.center,
                      style: TextStyle(color: Colors.grey[400], height: 1.5),
                    ),

                    const SizedBox(height: 32),

                    // Troubleshooting Steps
                    _buildCheckItem(
                      "Adapter is plugged in",
                      "Make sure the OBD-II adapter is firmly connected",
                    ),
                    _buildCheckItem(
                      "Ignition is on",
                      "Turn your car's ignition to the ON position",
                    ),
                    _buildCheckItem(
                      "Bluetooth is enabled",
                      "Check that Bluetooth is turned on in settings",
                    ),

                    const Spacer(),

                    // Buttons
                    PrimaryButton(
                      child: const Row(
                        mainAxisAlignment: MainAxisAlignment.center,
                        children: [
                          Icon(
                            LucideIcons.refreshCw,
                            color: Colors.white,
                            size: 20,
                          ),
                          SizedBox(width: 8),
                          Text("Try Again"),
                        ],
                      ),
                      onClick: () {
                        // Replace with new scan attempt
                        Navigator.pushReplacementNamed(context, '/obd-connect');
                      },
                    ),
                    const SizedBox(height: 12),
                    PrimaryButton(
                      variant: ButtonVariant.outline,
                      child: const Text("Back to Home"),
                      onClick: () {
                        // Go back to the very beginning (Dashboard)
                        Navigator.popUntil(
                          context,
                          ModalRoute.withName('/home'),
                        );
                      },
                    ),
                  ],
                ),
              ),
            ),
          ],
        ),
      ),
    );
  }

  Widget _buildCheckItem(String title, String subtitle) {
    return Container(
      margin: const EdgeInsets.only(bottom: 12),
      padding: const EdgeInsets.all(16),
      decoration: BoxDecoration(
        color: const Color(0xFF1A1C21),
        borderRadius: BorderRadius.circular(16),
      ),
      child: Row(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          const Icon(LucideIcons.check, color: Colors.green, size: 20),
          const SizedBox(width: 12),
          Expanded(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Text(
                  title,
                  style: const TextStyle(fontWeight: FontWeight.w600),
                ),
                const SizedBox(height: 4),
                Text(
                  subtitle,
                  style: TextStyle(color: Colors.grey[500], fontSize: 12),
                ),
              ],
            ),
          ),
        ],
      ),
    );
  }
}
