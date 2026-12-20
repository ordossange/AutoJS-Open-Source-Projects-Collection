import 'package:flutter/material.dart';
import 'package:lucide_icons/lucide_icons.dart';
//import 'primary_button.dart'; // Just in case you need buttons later

class TopBar extends StatelessWidget {
  final String? title;
  final VoidCallback? onBack;
  final VoidCallback? onSettings;

  const TopBar({
    super.key,
    this.title,
    this.onBack,
    this.onSettings,
  });

  @override
  Widget build(BuildContext context) {
    return Container(
      // CHANGED: Increased top padding from 'vertical: 16' to explicit 'top: 60'
      // This pushes the content down to clear the Dynamic Island
      padding: const EdgeInsets.fromLTRB(24, 60, 24, 16),
      color: const Color(0xFF0F1115),
      child: Row(
        mainAxisAlignment: MainAxisAlignment.spaceBetween,
        children: [
          // Left: Back Button
          SizedBox(
            width: 40,
            child: onBack != null
                ? IconButton(
                    icon: const Icon(LucideIcons.arrowLeft, color: Colors.white),
                    onPressed: onBack,
                    padding: EdgeInsets.zero,
                    alignment: Alignment.centerLeft,
                  )
                : null,
          ),
          
          // Center: Title
          if (title != null)
            Expanded(
              child: Text(
                title!,
                textAlign: TextAlign.center,
                style: const TextStyle(
                  color: Colors.white,
                  fontSize: 18,
                  fontWeight: FontWeight.w600,
                ),
              ),
            ),

          // Right: Settings or Spacer
          SizedBox(
            width: 40,
            child: onSettings != null
                ? IconButton(
                    icon: const Icon(LucideIcons.settings, color: Colors.white),
                    onPressed: onSettings,
                    padding: EdgeInsets.zero,
                    alignment: Alignment.centerRight,
                  )
                : null,
          ),
        ],
      ),
    );
  }
}