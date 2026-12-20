import 'dart:math';
import 'package:flutter/material.dart';

class CircleGauge extends StatelessWidget {
  final double value;
  final double max;
  final String label;
  final String unit;
  final double size;

  const CircleGauge({
    super.key,
    required this.value,
    required this.max,
    required this.label,
    required this.unit,
    this.size = 200,
  });

  @override
  Widget build(BuildContext context) {
    return SizedBox(
      width: size,
      height: size,
      child: Stack(
        alignment: Alignment.center,
        children: [
          // The Gauge Painter
          CustomPaint(
            size: Size(size, size),
            painter: _GaugePainter(value: value, max: max),
          ),
          // The Text in the middle
          Column(
            mainAxisSize: MainAxisSize.min,
            children: [
              Text(
                value.toStringAsFixed(0),
                style: TextStyle(
                  fontSize: size * 0.25,
                  fontWeight: FontWeight.bold,
                  color: Colors.white,
                  shadows: [
                    Shadow(
                      color: const Color(0xFF3B82F6).withValues(alpha: 0.3),
                      blurRadius: 20,
                    )
                  ],
                ),
              ),
              Text(
                unit,
                style: const TextStyle(
                  color: Color(0xFF60A5FA),
                  fontWeight: FontWeight.bold,
                  fontSize: 14,
                ),
              ),
              const SizedBox(height: 4),
              Text(
                label,
                style: TextStyle(
                  color: Colors.grey[500],
                  fontSize: 12,
                ),
              ),
            ],
          ),
        ],
      ),
    );
  }
}

class _GaugePainter extends CustomPainter {
  final double value;
  final double max;

  _GaugePainter({required this.value, required this.max});

  @override
  void paint(Canvas canvas, Size size) {
    final center = Offset(size.width / 2, size.height / 2);
    final radius = (size.width / 2) - 10;
    const startAngle = -pi / 2; // Start from top
    const fullCircle = 2 * pi;

    // 1. Draw Background Ring
    final bgPaint = Paint()
      ..color = const Color(0xFF1A1C21)
      ..style = PaintingStyle.stroke
      ..strokeWidth = 16
      ..strokeCap = StrokeCap.round;

    canvas.drawCircle(center, radius, bgPaint);

    // 2. Draw Gradient Progress Ring
    final percentage = (value / max).clamp(0.0, 1.0);
    final sweepAngle = fullCircle * percentage;

    final gradientPaint = Paint()
      ..shader = const LinearGradient(
        colors: [Color(0xFF60A5FA), Color(0xFF3B82F6), Color(0xFF2563EB)],
      ).createShader(Rect.fromCircle(center: center, radius: radius))
      ..style = PaintingStyle.stroke
      ..strokeWidth = 16
      ..strokeCap = StrokeCap.round;

    canvas.drawArc(
      Rect.fromCircle(center: center, radius: radius),
      startAngle,
      sweepAngle,
      false,
      gradientPaint,
    );
  }

  @override
  bool shouldRepaint(covariant CustomPainter oldDelegate) => true;
}