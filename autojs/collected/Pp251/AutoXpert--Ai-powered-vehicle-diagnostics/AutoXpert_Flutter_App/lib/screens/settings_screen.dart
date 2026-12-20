import 'package:flutter/material.dart';
import '../common/top_bar.dart';
import '../common/app_card.dart';

class SettingsScreen extends StatefulWidget {
  const SettingsScreen({super.key});

  @override
  State<SettingsScreen> createState() => _SettingsScreenState();
}

class _SettingsScreenState extends State<SettingsScreen> {
  bool notifications = true;
  bool darkMode = true;
  bool autoScan = false;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: SafeArea(
        child: Column(
          children: [
            TopBar(title: 'Settings', onBack: () => Navigator.pop(context)),
            Expanded(
              child: ListView(
                padding: const EdgeInsets.fromLTRB(24, 24, 24, 120),
                children: [
                  AppCard(
                    children: SwitchListTile(
                      title: const Text('Notifications'),
                      value: notifications,
                      onChanged: (value) =>
                          setState(() => notifications = value),
                      secondary: const Icon(
                        Icons.notifications,
                        color: Color(0xFF3B82F6),
                      ),
                    ),
                  ),
                  const SizedBox(height: 12),
                  AppCard(
                    children: SwitchListTile(
                      title: const Text('Dark Mode'),
                      value: darkMode,
                      onChanged: (value) => setState(() => darkMode = value),
                      secondary: const Icon(
                        Icons.dark_mode,
                        color: Color(0xFF3B82F6),
                      ),
                    ),
                  ),
                  const SizedBox(height: 12),
                  AppCard(
                    children: SwitchListTile(
                      title: const Text('Auto Diagnostics'),
                      value: autoScan,
                      onChanged: (value) => setState(() => autoScan = value),
                      secondary: const Icon(
                        Icons.speed,
                        color: Color(0xFF3B82F6),
                      ),
                    ),
                  ),
                ],
              ),
            ),
          ],
        ),
      ),
    );
  }
}
