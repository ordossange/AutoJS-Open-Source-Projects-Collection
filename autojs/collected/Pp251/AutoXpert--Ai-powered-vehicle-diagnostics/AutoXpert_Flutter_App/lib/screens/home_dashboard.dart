import 'package:flutter/material.dart';
import 'package:lucide_icons/lucide_icons.dart';
import '../common/app_card.dart';
import '../common/bottom_nav.dart';
import '../common/ai_chatbot.dart';
import '../common/dynamic_island.dart';
import '../common/notifications_popup.dart';
import '../core/state/app_state.dart';
import 'marketplace_menu.dart';
import 'my_vehicle.dart';
import 'diagnostic_history.dart';
import 'profile_screen.dart';

class HomeDashboard extends StatefulWidget {
  const HomeDashboard({super.key});

  @override
  State<HomeDashboard> createState() => _HomeDashboardState();
}

class _HomeDashboardState extends State<HomeDashboard> {
  String _activeTab = 'home';
  bool _showNotifications = false;
  bool _loadingProfile = true;

  @override
  void initState() {
    super.initState();
    _loadProfileAndVehicle();
  }

  Future<void> _loadProfileAndVehicle() async {
    try {
      await AppState.bootstrapFromCloud();
    } catch (_) {
      // Keep graceful fallback
    } finally {
      if (mounted) {
        setState(() {
          _loadingProfile = false;
        });
      }
    }
  }

  Widget _buildContent() {
    return AnimatedSwitcher(
      duration: const Duration(milliseconds: 300),
      transitionBuilder: (child, animation) {
        return FadeTransition(opacity: animation, child: child);
      },
      child: _getContentWidget(_activeTab),
    );
  }

  Widget _getContentWidget(String tab) {
    switch (tab) {
      case 'home':
        return HomeContent(
          loadingProfile: _loadingProfile,
          onNotificationClick: () => setState(() => _showNotifications = true),
          onTabChange: (newTab) => setState(() => _activeTab = newTab),
        );
      case 'diagnostics':
        return const DiagnosticHistory();
      case 'marketplace':
        return const MarketplaceMenu();
      case 'vehicle':
        return const MyVehiclePage();
      case 'profile':
        return const ProfileScreen();
      default:
        return HomeContent(
          loadingProfile: _loadingProfile,
          onNotificationClick: () => setState(() => _showNotifications = true),
          onTabChange: (newTab) => setState(() => _activeTab = newTab),
        );
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Stack(
        children: [
          _buildContent(),
          Positioned(
            left: 0,
            right: 0,
            bottom: 0,
            child: BottomNav(
              activeTab: _activeTab,
              onTabSelect: (tabId) async {
                if (tabId == 'home') {
                  await _loadProfileAndVehicle();
                }
                if (mounted) {
                  setState(() => _activeTab = tabId);
                }
              },
            ),
          ),
          const DynamicIsland(),
          const AIChatbot(),
          NotificationsPopup(
            isOpen: _showNotifications,
            onClose: () => setState(() => _showNotifications = false),
          ),
        ],
      ),
    );
  }
}

class HomeContent extends StatelessWidget {
  final bool loadingProfile;
  final VoidCallback onNotificationClick;
  final Function(String) onTabChange;

  const HomeContent({
    super.key,
    required this.loadingProfile,
    required this.onNotificationClick,
    required this.onTabChange,
  });

  String _vehicleTitle(Map<String, dynamic> vehicle) {
    final year = vehicle['year']?.toString().trim() ?? '';
    final make = vehicle['make']?.toString().trim() ?? '';
    final model = vehicle['model']?.toString().trim() ?? '';

    final parts = [
      year,
      make,
      model,
    ].where((e) => e.isNotEmpty && e != 'Unknown').toList();

    return parts.isEmpty ? 'No vehicle detected yet' : parts.join(' ');
  }

  String _vehicleMileage(Map<String, dynamic> vehicle) {
    final mileage = vehicle['mileage']?.toString().trim();
    if (mileage == null || mileage.isEmpty) {
      return 'Mileage not saved yet';
    }
    return '$mileage km';
  }

  @override
  Widget build(BuildContext context) {
    final userName = AppState.currentUserName;
    final vehicle = AppState.selectedVehicle;
    final vehicleTitle = _vehicleTitle(vehicle);
    final vehicleMileage = _vehicleMileage(vehicle);

    return SingleChildScrollView(
      padding: const EdgeInsets.fromLTRB(24, 60, 24, 100),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Row(
            mainAxisAlignment: MainAxisAlignment.spaceBetween,
            children: [
              Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  Text(
                    "Welcome back",
                    style: TextStyle(color: Colors.grey[400], fontSize: 14),
                  ),
                  const SizedBox(height: 4),
                  Text(
                    userName,
                    style: const TextStyle(
                      fontSize: 24,
                      fontWeight: FontWeight.bold,
                    ),
                  ),
                ],
              ),
              IconButton(
                icon: const Icon(LucideIcons.bell, color: Colors.white),
                onPressed: onNotificationClick,
              ),
            ],
          ),
          const SizedBox(height: 24),

          AppCard(
            onClick: () => onTabChange('vehicle'),
            children: Row(
              mainAxisAlignment: MainAxisAlignment.spaceBetween,
              children: [
                Expanded(
                  child: loadingProfile
                      ? const Column(
                          crossAxisAlignment: CrossAxisAlignment.start,
                          children: [
                            Text(
                              "Current Vehicle",
                              style: TextStyle(
                                color: Colors.grey,
                                fontSize: 14,
                              ),
                            ),
                            SizedBox(height: 8),
                            LinearProgressIndicator(),
                          ],
                        )
                      : Column(
                          crossAxisAlignment: CrossAxisAlignment.start,
                          children: [
                            const Text(
                              "Current Vehicle",
                              style: TextStyle(
                                color: Colors.grey,
                                fontSize: 14,
                              ),
                            ),
                            const SizedBox(height: 4),
                            Text(
                              vehicleTitle,
                              style: const TextStyle(
                                fontSize: 18,
                                fontWeight: FontWeight.w600,
                              ),
                            ),
                            const SizedBox(height: 4),
                            Text(
                              vehicleMileage,
                              style: const TextStyle(
                                color: Colors.grey,
                                fontSize: 14,
                              ),
                            ),
                          ],
                        ),
                ),
                Container(
                  padding: const EdgeInsets.symmetric(
                    horizontal: 12,
                    vertical: 6,
                  ),
                  decoration: BoxDecoration(
                    color: Colors.green.withValues(alpha: 0.1),
                    borderRadius: BorderRadius.circular(12),
                  ),
                  child: const Text(
                    "Saved",
                    style: TextStyle(
                      color: Colors.green,
                      fontSize: 12,
                      fontWeight: FontWeight.bold,
                    ),
                  ),
                ),
              ],
            ),
          ),
          const SizedBox(height: 24),

          _buildActionCard(
            LucideIcons.bluetooth,
            "Connect OBD-II",
            "Run live diagnostics",
            const LinearGradient(
              colors: [Color(0xFF3B82F6), Color(0xFF2563EB)],
            ),
            () {
              Navigator.pushNamed(context, '/obd-connect');
            },
          ),
          const SizedBox(height: 16),
          _buildActionCard(
            LucideIcons.history,
            "Diagnostic History",
            "View past scans",
            null,
            () => onTabChange('diagnostics'),
          ),
          const SizedBox(height: 16),
          _buildActionCard(
            LucideIcons.shoppingBag,
            "Find Parts & Garages",
            "Compare prices",
            null,
            () => onTabChange('marketplace'),
          ),
          const SizedBox(height: 16),

          Row(
            children: [
              Expanded(
                child: AppCard(
                  children: const Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      Text(
                        "Total Scans",
                        style: TextStyle(color: Colors.grey, fontSize: 12),
                      ),
                      SizedBox(height: 4),
                      Text(
                        "—",
                        style: TextStyle(
                          fontSize: 24,
                          fontWeight: FontWeight.bold,
                        ),
                      ),
                    ],
                  ),
                ),
              ),
              const SizedBox(width: 16),
              Expanded(
                child: AppCard(
                  onClick: () => Navigator.pushNamed(context, '/fault-summary'),
                  children: const Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      Text(
                        "Active Faults",
                        style: TextStyle(color: Colors.grey, fontSize: 12),
                      ),
                      SizedBox(height: 4),
                      Text(
                        "—",
                        style: TextStyle(
                          fontSize: 24,
                          fontWeight: FontWeight.bold,
                          color: Colors.orange,
                        ),
                      ),
                    ],
                  ),
                ),
              ),
            ],
          ),
        ],
      ),
    );
  }

  Widget _buildActionCard(
    IconData icon,
    String title,
    String subtitle,
    Gradient? gradient,
    VoidCallback onTap,
  ) {
    return AppCard(
      onClick: onTap,
      children: Row(
        children: [
          Container(
            width: 64,
            height: 64,
            decoration: BoxDecoration(
              gradient: gradient,
              color: gradient == null
                  ? Colors.white.withValues(alpha: 0.05)
                  : null,
              borderRadius: BorderRadius.circular(16),
            ),
            child: Icon(
              icon,
              color: gradient == null ? const Color(0xFF3B82F6) : Colors.white,
              size: 32,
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
                  style: TextStyle(color: Colors.grey[400], fontSize: 14),
                ),
              ],
            ),
          ),
        ],
      ),
    );
  }
}
