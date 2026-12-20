import 'dart:async';

import 'package:flutter_bluetooth_classic_serial/flutter_bluetooth_classic.dart';
import 'package:permission_handler/permission_handler.dart';

import '../domain/obd_models.dart';

class ObdBluetoothService {
  final FlutterBluetoothClassic _bluetooth = FlutterBluetoothClassic();

  StreamSubscription<BluetoothData>? _dataSubscription;
  StreamSubscription<BluetoothConnectionState>? _connectionSubscription;

  final StreamController<String> _incomingController =
      StreamController<String>.broadcast();

  Stream<String> get incomingDataStream => _incomingController.stream;

  Future<void> requestPermissions() async {
    await [
      Permission.bluetoothScan,
      Permission.bluetoothConnect,
      Permission.locationWhenInUse,
    ].request();
  }

  Future<List<ObdDeviceInfo>> getBondedDevices() async {
    final devices = await _bluetooth.getPairedDevices();

    return devices
        .map(
          (d) => ObdDeviceInfo(
            name: d.name,
            address: d.address,
            isPaired: d.paired,
          ),
        )
        .toList();
  }

  Future<bool> connect(String address) async {
    _dataSubscription?.cancel();
    _connectionSubscription?.cancel();

    final connected = await _bluetooth.connect(address);

    _dataSubscription = _bluetooth.onDataReceived.listen((data) {
      _incomingController.add(data.asString());
    });

    _connectionSubscription = _bluetooth.onConnectionChanged.listen((state) {
      if (!state.isConnected) {
        _incomingController.add('[DISCONNECTED] ${state.status}');
      }
    });

    return connected;
  }

  Future<bool> sendCommand(String command) async {
    return _bluetooth.sendString('$command\r');
  }

  Future<bool> disconnect() async {
    return _bluetooth.disconnect();
  }

  void dispose() {
    _dataSubscription?.cancel();
    _connectionSubscription?.cancel();
    _incomingController.close();
  }
}
