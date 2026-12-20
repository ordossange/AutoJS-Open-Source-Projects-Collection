import 'package:flutter/material.dart';
import 'package:lucide_icons/lucide_icons.dart';

class NotificationsPopup extends StatelessWidget {
  final bool isOpen;
  final VoidCallback onClose;

  const NotificationsPopup({
    super.key,
    required this.isOpen,
    required this.onClose,
  });

  @override
  Widget build(BuildContext context) {
    if (!isOpen) return const SizedBox.shrink();

    return Stack(
      children: [
        // Backdrop (Click to close)
        GestureDetector(
          onTap: onClose,
          child: Container(
            color: Colors.black.withValues(alpha: 0.6),
          ),
        ),

        // Popup Content
        Positioned(
          top: 80,
          left: 24,
          right: 24,
          child: Container(
            constraints: const BoxConstraints(maxHeight: 600),
            decoration: BoxDecoration(
              color: const Color(0xFF1A1C21),
              borderRadius: BorderRadius.circular(24),
              border: Border.all(color: Colors.white.withValues(alpha: 0.1)),
              boxShadow: const [
                 BoxShadow(color: Colors.black, blurRadius: 60, offset: Offset(0, 20)),
              ],
            ),
            child: Column(
              mainAxisSize: MainAxisSize.min,
              children: [
                // Header
                Padding(
                  padding: const EdgeInsets.all(16),
                  child: Row(
                    mainAxisAlignment: MainAxisAlignment.spaceBetween,
                    children: [
                      Row(
                        children: [
                          Container(
                            padding: const EdgeInsets.all(8),
                            decoration: const BoxDecoration(
                              gradient: LinearGradient(colors: [Color(0xFF3B82F6), Color(0xFF2563EB)]),
                              shape: BoxShape.circle,
                            ),
                            child: const Icon(LucideIcons.bell, color: Colors.white, size: 20),
                          ),
                          const SizedBox(width: 12),
                          const Column(
                            crossAxisAlignment: CrossAxisAlignment.start,
                            children: [
                              Text("Notifications", style: TextStyle(fontWeight: FontWeight.bold, fontSize: 16)),
                              Text("2 new", style: TextStyle(color: Colors.grey, fontSize: 12)),
                            ],
                          ),
                        ],
                      ),
                      IconButton(
                        icon: const Icon(LucideIcons.x, color: Colors.grey),
                        onPressed: onClose,
                      ),
                    ],
                  ),
                ),
                const Divider(height: 1, color: Colors.white10),
                
                // List
                Flexible(
                  child: SingleChildScrollView(
                    padding: const EdgeInsets.all(16),
                    child: Column(
                      children: [
                        _buildItem(LucideIcons.wrench, "Oil Change Due Soon", "Due in 2,500 miles", "2h ago", Colors.blue, true),
                        _buildItem(LucideIcons.messageCircle, "Message from AutoCare", "Quote received.", "5h ago", Colors.green, true),
                        _buildItem(LucideIcons.calendar, "Tire Rotation", "Scheduled for next week", "1d ago", Colors.orange, false),
                      ],
                    ),
                  ),
                ),
                
                // Footer
                const Divider(height: 1, color: Colors.white10),
                Padding(
                  padding: const EdgeInsets.all(12),
                  child: TextButton(
                    onPressed: () {
                      ScaffoldMessenger.of(context).showSnackBar(
                        const SnackBar(content: Text('All notifications marked as read!')),
                      );
                    },
                    child: const Text("Mark all as read", style: TextStyle(color: Color(0xFF3B82F6))),
                  ),
                ),
              ],
            ),
          ),
        ),
      ],
    );
  }

  Widget _buildItem(IconData icon, String title, String msg, String time, Color color, bool unread) {
    return Container(
      margin: const EdgeInsets.only(bottom: 12),
      padding: const EdgeInsets.all(12),
      decoration: BoxDecoration(
        color: Colors.white.withValues(alpha: 0.05),
        borderRadius: BorderRadius.circular(16),
        border: unread ? const Border(left: BorderSide(color: Color(0xFF3B82F6), width: 2)) : null,
      ),
      child: Row(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Container(
            padding: const EdgeInsets.all(8),
            decoration: BoxDecoration(
              color: color.withValues(alpha: 0.1),
              borderRadius: BorderRadius.circular(12),
            ),
            child: Icon(icon, color: color, size: 20),
          ),
          const SizedBox(width: 12),
          Expanded(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Row(
                  mainAxisAlignment: MainAxisAlignment.spaceBetween,
                  children: [
                    Text(title, style: const TextStyle(fontWeight: FontWeight.w600, fontSize: 14)),
                    if (unread)
                      Container(width: 8, height: 8, decoration: const BoxDecoration(color: Color(0xFF3B82F6), shape: BoxShape.circle)),
                  ],
                ),
                const SizedBox(height: 4),
                Text(msg, style: TextStyle(color: Colors.grey[400], fontSize: 12)),
                const SizedBox(height: 4),
                Text(time, style: TextStyle(color: Colors.grey[600], fontSize: 10)),
              ],
            ),
          ),
        ],
      ),
    );
  }
}