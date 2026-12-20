import 'package:flutter/material.dart';
import 'package:lucide_icons/lucide_icons.dart';
import '../common/app_card.dart';
import '../common/top_bar.dart';

class MarketplaceMenu extends StatelessWidget {
  const MarketplaceMenu({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: SafeArea(
        child: Column(
          children: [
            const TopBar(title: "Marketplace"),
            Expanded(
              child: ListView(
                padding: const EdgeInsets.fromLTRB(24, 24, 24, 120),
                children: [
                  const Text(
                    "Find garages, compare quotes, and order spare parts",
                    style: TextStyle(color: Colors.grey, fontSize: 14),
                  ),
                  const SizedBox(height: 24),

                  // UPDATED BUTTON:
                  AppCard(
                    onClick: () {
                      Navigator.pushNamed(context, '/garage-list');
                    },
                    children: Row(
                      children: [
                        // ... (Copy the icon/text logic from before or just use the helper below)
                        Container(
                          width: 56,
                          height: 56,
                          decoration: BoxDecoration(
                            borderRadius: BorderRadius.circular(16),
                            gradient: const LinearGradient(
                              colors: [Color(0xFF3B82F6), Color(0xFF60A5FA)],
                            ),
                          ),
                          child: const Icon(
                            LucideIcons.wrench,
                            color: Colors.white,
                            size: 24,
                          ),
                        ),
                        const SizedBox(width: 16),
                        Expanded(
                          child: Column(
                            crossAxisAlignment: CrossAxisAlignment.start,
                            children: [
                              const Text(
                                "Find Garages",
                                style: TextStyle(
                                  fontSize: 16,
                                  fontWeight: FontWeight.w600,
                                ),
                              ),
                              const SizedBox(height: 4),
                              Text(
                                "Browse nearby service centers",
                                style: TextStyle(
                                  color: Colors.grey[400],
                                  fontSize: 12,
                                ),
                              ),
                            ],
                          ),
                        ),
                      ],
                    ),
                  ),

                  const SizedBox(height: 12),
                  _buildMenuOption(
                    "Search Spare Parts",
                    "Find compatible parts",
                    LucideIcons.package,
                    Colors.white10,
                    () {
                      Navigator.pushNamed(context, '/spare-parts');
                    },
                  ),
                  const SizedBox(height: 12),
                  _buildMenuOption(
                    "My Quotes",
                    "View and compare service quotes",
                    LucideIcons.fileText,
                    Colors.white10,
                    () {
                      Navigator.pushNamed(context, '/my-quotes');
                    },
                  ),
                ],
              ),
            ),
          ],
        ),
      ),
    );
  }

  Widget _buildMenuOption(
    String title,
    String subtitle,
    IconData icon,
    Color iconBg,
    VoidCallback onTap,
  ) {
    return AppCard(
      onClick: onTap,
      children: Row(
        children: [
          Container(
            width: 56,
            height: 56,
            decoration: BoxDecoration(
              color: iconBg == Colors.white10
                  ? const Color(0xFF2A2C31)
                  : iconBg,
              borderRadius: BorderRadius.circular(16),
              gradient: iconBg != Colors.white10
                  ? const LinearGradient(
                      colors: [Color(0xFF3B82F6), Color(0xFF60A5FA)],
                    )
                  : null,
            ),
            child: Icon(
              icon,
              color: iconBg == Colors.white10
                  ? const Color(0xFF3B82F6)
                  : Colors.white,
              size: 24,
            ),
          ),
          const SizedBox(width: 16),
          Expanded(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Text(
                  title,
                  style: const TextStyle(
                    fontSize: 16,
                    fontWeight: FontWeight.w600,
                  ),
                ),
                const SizedBox(height: 4),
                Text(
                  subtitle,
                  style: TextStyle(color: Colors.grey[400], fontSize: 12),
                ),
              ],
            ),
          ),
        ],
      ),
    );
  }
}
