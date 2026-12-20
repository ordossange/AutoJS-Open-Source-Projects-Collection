import 'package:flutter/material.dart';

enum ButtonVariant { primary, secondary, outline }

class PrimaryButton extends StatelessWidget {
  final Widget child;
  final VoidCallback? onClick;
  final ButtonVariant variant;
  final bool disabled;

  const PrimaryButton({
    super.key,
    required this.child,
    this.onClick,
    this.variant = ButtonVariant.primary,
    this.disabled = false,
  });

  @override
  Widget build(BuildContext context) {
    BoxDecoration decoration;
    Color textColor;

    switch (variant) {
      case ButtonVariant.primary:
        decoration = BoxDecoration(
          gradient: const LinearGradient(
            colors: [Color(0xFF3B82F6), Color(0xFF2563EB)],
          ),
          borderRadius: BorderRadius.circular(16),
          boxShadow: [
            BoxShadow(
              // Updated: using withValues(alpha: ...)
              color: const Color(0xFF3B82F6).withValues(alpha: 0.4),
              blurRadius: 8,
              offset: const Offset(0, 0),
            ),
          ],
        );
        textColor = Colors.white;
        break;
      case ButtonVariant.secondary:
        decoration = BoxDecoration(
          color: const Color(0xFF1A1C21),
          borderRadius: BorderRadius.circular(16),
          // Updated
          border: Border.all(color: Colors.white.withValues(alpha: 0.1)),
        );
        textColor = Colors.white;
        break;
      case ButtonVariant.outline:
        decoration = BoxDecoration(
          color: Colors.transparent,
          borderRadius: BorderRadius.circular(16),
          // Updated
          border: Border.all(color: const Color(0xFF3B82F6).withValues(alpha: 0.4), width: 2),
        );
        textColor = const Color(0xFF60A5FA);
        break;
    }

    return Opacity(
      opacity: disabled ? 0.5 : 1.0,
      child: GestureDetector(
        onTap: disabled ? null : onClick,
        child: Container(
          width: double.infinity,
          padding: const EdgeInsets.symmetric(vertical: 16, horizontal: 24),
          decoration: decoration,
          child: DefaultTextStyle(
            style: TextStyle(
              color: textColor,
              fontWeight: FontWeight.w600,
              fontSize: 16,
            ),
            textAlign: TextAlign.center,
            child: child,
          ),
        ),
      ),
    );
  }
}