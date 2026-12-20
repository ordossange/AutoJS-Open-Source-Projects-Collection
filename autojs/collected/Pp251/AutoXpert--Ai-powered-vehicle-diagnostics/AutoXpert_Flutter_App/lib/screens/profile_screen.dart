import 'package:flutter/material.dart';
import 'package:lucide_icons/lucide_icons.dart';
import '../common/app_card.dart';
import '../common/top_bar.dart';

class ProfileScreen extends StatelessWidget {
  const ProfileScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: SafeArea(
        child: Column(
          children: [
            const TopBar(title: "Profile"),
            Expanded(
              child: SingleChildScrollView(
                padding: const EdgeInsets.fromLTRB(24, 24, 24, 120),
                child: Column(
                  children: [
                    // Profile Header
                    const CircleAvatar(
                      radius: 50,
                      backgroundColor: Color(0xFF3B82F6),
                      child: Icon(
                        LucideIcons.user,
                        size: 50,
                        color: Colors.white,
                      ),
                    ),
                    const SizedBox(height: 16),
                    const Text(
                      "Kamran Sheikh",
                      style: TextStyle(
                        fontSize: 24,
                        fontWeight: FontWeight.bold,
                      ),
                    ),
                    const SizedBox(height: 8),
                    Text(
                      "kamranrahman009@gmail.com",
                      style: TextStyle(color: Colors.grey[400], fontSize: 16),
                    ),
                    const SizedBox(height: 32),

                    // Menu Options
                    _buildMenuItem(
                      LucideIcons.user,
                      "Personal Information",
                      () {
                        Navigator.pushNamed(context, '/profile-info');
                      },
                    ),
                    const SizedBox(height: 12),
                    _buildMenuItem(LucideIcons.car, "My Vehicles", () {
                      Navigator.pushNamed(context, '/my-vehicle');
                    }),
                    const SizedBox(height: 12),
                    _buildMenuItem(LucideIcons.settings, "Settings", () {
                      Navigator.pushNamed(context, '/settings');
                    }),
                    const SizedBox(height: 12),
                    _buildMenuItem(
                      LucideIcons.helpCircle,
                      "Help & Support",
                      () {
                        Navigator.pushNamed(context, '/help-support');
                      },
                    ),
                    const SizedBox(height: 12),
                    _buildMenuItem(LucideIcons.logOut, "Sign Out", () {
                      Navigator.pushReplacementNamed(context, '/');
                    }),
                  ],
                ),
              ),
            ),
          ],
        ),
      ),
    );
  }

  Widget _buildMenuItem(IconData icon, String title, VoidCallback onTap) {
    return AppCard(
      onClick: onTap,
      children: Row(
        children: [
          Container(
            width: 48,
            height: 48,
            decoration: BoxDecoration(
              color: const Color(0xFF2A2C31),
              borderRadius: BorderRadius.circular(12),
            ),
            child: Icon(icon, color: const Color(0xFF3B82F6), size: 24),
          ),
          const SizedBox(width: 16),
          Expanded(
            child: Text(
              title,
              style: const TextStyle(fontSize: 16, fontWeight: FontWeight.w600),
            ),
          ),
          const Icon(LucideIcons.chevronRight, color: Colors.grey, size: 20),
        ],
      ),
    );
  }
}
