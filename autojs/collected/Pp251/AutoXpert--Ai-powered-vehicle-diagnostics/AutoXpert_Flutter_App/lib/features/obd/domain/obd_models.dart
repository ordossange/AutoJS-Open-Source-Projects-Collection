class ObdDeviceInfo {
  final String name;
  final String address;
  final bool isPaired;

  ObdDeviceInfo({
    required this.name,
    required this.address,
    required this.isPaired,
  });
}

class ObdConnectionState {
  final bool isConnected;
  final String? deviceName;
  final String? deviceAddress;

  const ObdConnectionState({
    required this.isConnected,
    this.deviceName,
    this.deviceAddress,
  });

  const ObdConnectionState.disconnected()
    : isConnected = false,
      deviceName = null,
      deviceAddress = null;

  const ObdConnectionState.connected({
    required String name,
    required String address,
  }) : isConnected = true,
       deviceName = name,
       deviceAddress = address;
}
