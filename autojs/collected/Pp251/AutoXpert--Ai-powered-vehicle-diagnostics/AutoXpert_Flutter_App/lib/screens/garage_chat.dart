import 'package:flutter/material.dart';
import 'package:lucide_icons/lucide_icons.dart';
import '../common/top_bar.dart';

class GarageChat extends StatefulWidget {
  const GarageChat({super.key});

  @override
  State<GarageChat> createState() => _GarageChatState();
}

class _GarageChatState extends State<GarageChat> {
  final TextEditingController _controller = TextEditingController();
  final ScrollController _scrollController = ScrollController();

  // Hardcoded initial messages from your friend's file
  final List<Map<String, dynamic>> _messages = [
    {
      'id': 1,
      'sender': 'garage',
      'text': 'Hello! Thanks for reaching out to AutoCare Pro Center. How can we help you today?',
      'time': '10:30 AM'
    },
    {
      'id': 2,
      'sender': 'user',
      'text': 'Hi, I got a quote request for brake pad replacement. Can you give me more details about the service?',
      'time': '10:32 AM'
    },
    {
      'id': 3,
      'sender': 'garage',
      'text': 'Of course! For your 2024 BMW M5 CS, we recommend premium BMW M Performance brake pads.',
      'time': '10:33 AM'
    },
    {
      'id': 4,
      'sender': 'garage',
      'text': '• Front and rear M Performance brake pad replacement\n• Brake system inspection\n• Rotor resurfacing\n\nEstimated: \$850-\$1,200',
      'time': '10:33 AM'
    }
  ];

  void _sendMessage() {
    if (_controller.text.trim().isEmpty) return;

    setState(() {
      _messages.add({
        'id': _messages.length + 1,
        'sender': 'user',
        'text': _controller.text,
        'time': 'Now',
      });
      _controller.clear();
    });

    // Auto-scroll to bottom
    Future.delayed(const Duration(milliseconds: 100), () {
      _scrollController.animateTo(
        _scrollController.position.maxScrollExtent,
        duration: const Duration(milliseconds: 300),
        curve: Curves.easeOut,
      );
    });

    // Simulate Garage Response
    Future.delayed(const Duration(seconds: 2), () {
      if (mounted) {
        setState(() {
          _messages.add({
            'id': _messages.length + 1,
            'sender': 'garage',
            'text': 'Thank you! A service advisor will check this and get back to you shortly.',
            'time': 'Now',
          });
        });
        // Auto-scroll again
        Future.delayed(const Duration(milliseconds: 100), () {
          _scrollController.animateTo(
            _scrollController.position.maxScrollExtent,
            duration: const Duration(milliseconds: 300),
            curve: Curves.easeOut,
          );
        });
      }
    });
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: SafeArea(
        child: Column(
          children: [
            // Header
            TopBar(
              title: "AutoCare Pro Center",
              onBack: () => Navigator.pop(context),
            ),

            // Message List
            Expanded(
              child: ListView.builder(
                controller: _scrollController,
                padding: const EdgeInsets.all(24),
                itemCount: _messages.length,
                itemBuilder: (context, index) {
                  final msg = _messages[index];
                  final isUser = msg['sender'] == 'user';

                  return Align(
                    alignment: isUser ? Alignment.centerRight : Alignment.centerLeft,
                    child: Container(
                      margin: const EdgeInsets.only(bottom: 16),
                      padding: const EdgeInsets.all(16),
                      constraints: BoxConstraints(
                        maxWidth: MediaQuery.of(context).size.width * 0.75,
                      ),
                      decoration: BoxDecoration(
                        color: isUser ? const Color(0xFF2563EB) : const Color(0xFF1A1C21),
                        gradient: isUser
                            ? const LinearGradient(colors: [Color(0xFF3B82F6), Color(0xFF2563EB)])
                            : null,
                        borderRadius: BorderRadius.only(
                          topLeft: const Radius.circular(16),
                          topRight: const Radius.circular(16),
                          bottomLeft: isUser ? const Radius.circular(16) : Radius.zero,
                          bottomRight: isUser ? Radius.zero : const Radius.circular(16),
                        ),
                      ),
                      child: Column(
                        crossAxisAlignment: CrossAxisAlignment.start,
                        children: [
                          Text(
                            msg['text'],
                            style: TextStyle(
                              color: isUser ? Colors.white : Colors.grey[200],
                              height: 1.4,
                            ),
                          ),
                          const SizedBox(height: 4),
                          Text(
                            msg['time'],
                            style: TextStyle(
                              color: isUser ? Colors.white70 : Colors.grey[500],
                              fontSize: 10,
                            ),
                          ),
                        ],
                      ),
                    ),
                  );
                },
              ),
            ),

            // Quick Replies (Horizontal Scroll)
            SizedBox(
              height: 40,
              child: ListView(
                scrollDirection: Axis.horizontal,
                padding: const EdgeInsets.symmetric(horizontal: 24),
                children: [
                  _buildQuickReply("Schedule appointment"),
                  const SizedBox(width: 8),
                  _buildQuickReply("Warranty info"),
                  const SizedBox(width: 8),
                  _buildQuickReply("Payment options"),
                ],
              ),
            ),
            const SizedBox(height: 12),

            // Input Area
            Container(
              padding: const EdgeInsets.all(16),
              color: const Color(0xFF0F1115), // Background to cover list content
              child: Row(
                children: [
                  // Attachment Button
                  Container(
                    width: 44,
                    height: 44,
                    decoration: BoxDecoration(
                      color: Colors.white.withValues(alpha: 0.05),
                      borderRadius: BorderRadius.circular(12),
                    ),
                    child: const Icon(LucideIcons.paperclip, color: Colors.grey, size: 20),
                  ),
                  const SizedBox(width: 12),
                  
                  // Text Field
                  Expanded(
                    child: Container(
                      height: 44,
                      decoration: BoxDecoration(
                        color: Colors.white.withValues(alpha: 0.05),
                        borderRadius: BorderRadius.circular(12),
                      ),
                      padding: const EdgeInsets.symmetric(horizontal: 16),
                      alignment: Alignment.centerLeft,
                      child: TextField(
                        controller: _controller,
                        style: const TextStyle(color: Colors.white),
                        decoration: const InputDecoration(
                          hintText: "Type message...",
                          hintStyle: TextStyle(color: Colors.grey),
                          border: InputBorder.none,
                          isDense: true,
                          contentPadding: EdgeInsets.zero,
                        ),
                        onSubmitted: (_) => _sendMessage(),
                      ),
                    ),
                  ),
                  const SizedBox(width: 12),

                  // Send Button
                  GestureDetector(
                    onTap: _sendMessage,
                    child: Container(
                      width: 44,
                      height: 44,
                      decoration: BoxDecoration(
                        gradient: const LinearGradient(colors: [Color(0xFF3B82F6), Color(0xFF2563EB)]),
                        borderRadius: BorderRadius.circular(12),
                        boxShadow: [
                          BoxShadow(color: const Color(0xFF3B82F6).withValues(alpha: 0.4), blurRadius: 8),
                        ],
                      ),
                      child: const Icon(LucideIcons.send, color: Colors.white, size: 20),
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

  Widget _buildQuickReply(String text) {
    return GestureDetector(
      onTap: () {
        _controller.text = text;
      },
      child: Container(
        padding: const EdgeInsets.symmetric(horizontal: 16, vertical: 8),
        decoration: BoxDecoration(
          color: Colors.white.withValues(alpha: 0.05),
          borderRadius: BorderRadius.circular(20),
          border: Border.all(color: Colors.white12),
        ),
        child: Text(text, style: TextStyle(color: Colors.grey[300], fontSize: 12)),
      ),
    );
  }
}