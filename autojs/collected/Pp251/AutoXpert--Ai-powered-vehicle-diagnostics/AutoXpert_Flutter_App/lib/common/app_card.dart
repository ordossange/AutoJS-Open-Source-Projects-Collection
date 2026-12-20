import 'package:flutter/material.dart';

class AppCard extends StatelessWidget {
  final Widget children;
  final VoidCallback? onClick;
  final String? className;
  final Color? borderColor;

  const AppCard({
    super.key,
    required this.children,
    this.onClick,
    this.className,
    this.borderColor,
  });

  @override
  Widget build(BuildContext context) {
    return GestureDetector(
      onTap: onClick,
      child: Container(
        padding: const EdgeInsets.all(24),
        decoration: BoxDecoration(
          // Updated: using withValues(alpha: ...) instead of withOpacity
          color: const Color(0xFF1A1C21),
          borderRadius: BorderRadius.circular(16),
          border: Border.all(
            color: borderColor ?? Colors.white.withValues(alpha: 0.05),
            width: 1,
          ),
          boxShadow: [
            BoxShadow(
              color: Colors.black.withValues(alpha: 0.2),
              blurRadius: 10,
              offset: const Offset(0, 4),
            ),
          ],
        ),
        child: children,
      ),
    );
  }
}