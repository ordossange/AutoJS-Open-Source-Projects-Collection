import 'package:flutter/material.dart';
import 'package:lucide_icons/lucide_icons.dart';

class BottomNav extends StatelessWidget {
  final String activeTab;
  final Function(String) onTabSelect;

  const BottomNav({
    super.key,
    required this.activeTab,
    required this.onTabSelect,
  });

  @override
  Widget build(BuildContext context) {
    return Container(
      padding: const EdgeInsets.symmetric(vertical: 16, horizontal: 24),
      decoration: BoxDecoration(
        // Updated: withValues
        color: const Color(0xFF0F1115).withValues(alpha: 0.9), 
        border: const Border(
          top: BorderSide(color: Colors.white12, width: 1),
        ),
        boxShadow: [
          BoxShadow(
            // Updated: withValues
            color: Colors.black.withValues(alpha: 0.4),
            blurRadius: 20,
            offset: const Offset(0, -5),
          ),
        ],
      ),
      child: SafeArea(
        top: false,
        child: Row(
          mainAxisAlignment: MainAxisAlignment.spaceAround,
          children: [
            _buildNavItem(LucideIcons.home, "Home", "home"),
            _buildNavItem(LucideIcons.activity, "Diagnostics", "diagnostics"),
            _buildNavItem(LucideIcons.shoppingBag, "Market", "marketplace"),
            _buildNavItem(LucideIcons.car, "Vehicle", "vehicle"),
            _buildNavItem(LucideIcons.user, "Profile", "profile"),
          ],
        ),
      ),
    );
  }

  Widget _buildNavItem(IconData icon, String label, String id) {
    final bool isActive = activeTab == id;

    return GestureDetector(
      onTap: () => onTabSelect(id),
      behavior: HitTestBehavior.opaque,
      child: Column(
        mainAxisSize: MainAxisSize.min,
        children: [
          AnimatedContainer(
            duration: const Duration(milliseconds: 200),
            padding: const EdgeInsets.all(8),
            decoration: isActive
                ? BoxDecoration(
                    // Updated: withValues
                    color: const Color(0xFF3B82F6).withValues(alpha: 0.1),
                    borderRadius: BorderRadius.circular(12),
                  )
                : null,
            child: Icon(
              icon,
              size: 24,
              color: isActive ? const Color(0xFF3B82F6) : Colors.grey[600],
            ),
          ),
          const SizedBox(height: 4),
          Text(
            label,
            style: TextStyle(
              fontSize: 10,
              color: isActive ? const Color(0xFF60A5FA) : Colors.grey[600],
              fontWeight: isActive ? FontWeight.w600 : FontWeight.normal,
            ),
          ),
        ],
      ),
    );
  }
}