import 'package:flutter/material.dart';

import '/core/state/app_state.dart';
import '/core/api/api_client.dart';
import '../../../core/state/diagnostic_session_store.dart';
import '../data/obd_bluetooth_service.dart';
import '../data/obd_command_service.dart';
import '../domain/obd_models.dart';
import '../domain/obd_parser.dart';

class ObdTerminalScreen extends StatefulWidget {
  final ObdDeviceInfo device;

  const ObdTerminalScreen({super.key, required this.device});

  @override
  State<ObdTerminalScreen> createState() => _ObdTerminalScreenState();
}

class _ObdTerminalScreenState extends State<ObdTerminalScreen> {
  final ObdBluetoothService _bluetoothService = ObdBluetoothService();
  late final ObdCommandService _commandService;

  final List<String> _logs = [];

  bool _connecting = true;
  bool _connected = false;
  bool _autoScanRunning = false;
  bool _scanFinished = false;

  int? rpm;
  int? speed;
  int? coolantTemp;
  List<String> dtcCodes = [];

  @override
  void initState() {
    super.initState();
    _commandService = ObdCommandService(_bluetoothService);
    _connect();
  }

  Future<void> _connect() async {
    try {
      _append('Connecting to ${widget.device.name}...');
      final connected = await _bluetoothService.connect(widget.device.address);

      if (!connected) {
        throw Exception('Failed to connect to device.');
      }

      _append('Connected.');

      if (!mounted) return;
      setState(() {
        _connecting = false;
        _connected = true;
      });
    } catch (e) {
      _append('Connection failed: $e');

      if (!mounted) return;
      setState(() {
        _connecting = false;
        _connected = false;
      });
    }
  }

  void _append(String text) {
    if (!mounted) return;
    setState(() {
      _logs.add(text);
    });
  }

  void _clearLogs() {
    if (!mounted) return;
    setState(() {
      _logs.clear();
    });
  }

  void _syncStore() {
    DiagnosticSessionStore.rpm = rpm;
    DiagnosticSessionStore.speed = speed;
    DiagnosticSessionStore.coolantTemp = coolantTemp;
    DiagnosticSessionStore.dtcCodes = List<String>.from(dtcCodes);
  }

  Future<void> _initialize() async {
    try {
      _append('Running ELM327 init...');
      final responses = await _commandService.initializeElm327();

      for (final r in responses) {
        _append(r.isEmpty ? '(no response)' : r);
      }
    } catch (e) {
      _append('Init Error: $e');
    }
  }

  Future<void> _readRPM() async {
    try {
      final res = await _commandService.sendAndReadWithRetry(
        '010C',
        retries: 3,
        wait: const Duration(milliseconds: 1400),
      );
      final value = ObdParser.parseRPM(res);

      _append('> 010C');
      _append(res);
      _append('Parsed RPM: ${value ?? 'N/A'}');

      if (!mounted) return;
      setState(() {
        if (value != null) rpm = value;
      });
      _syncStore();
    } catch (e) {
      _append('RPM Error: $e');
    }
  }

  Future<void> _readSpeed() async {
    try {
      final res = await _commandService.sendAndReadWithRetry(
        '010D',
        retries: 3,
        wait: const Duration(milliseconds: 1400),
      );
      final value = ObdParser.parseSpeed(res);

      _append('> 010D');
      _append(res);
      _append('Parsed Speed: ${value ?? 'N/A'}');

      if (!mounted) return;
      setState(() {
        if (value != null) speed = value;
      });
      _syncStore();
    } catch (e) {
      _append('Speed Error: $e');
    }
  }

  Future<void> _readTemp() async {
    try {
      final res = await _commandService.sendAndReadWithRetry(
        '0105',
        retries: 3,
        wait: const Duration(milliseconds: 1400),
      );
      final value = ObdParser.parseCoolantTemp(res);

      _append('> 0105');
      _append(res);
      _append('Parsed Temp: ${value ?? 'N/A'}');

      if (!mounted) return;
      setState(() {
        if (value != null) coolantTemp = value;
      });
      _syncStore();
    } catch (e) {
      _append('Temp Error: $e');
    }
  }

  Future<void> _readDTC() async {
    try {
      final res = await _commandService.sendAndReadWithRetry(
        '03',
        retries: 4,
        wait: const Duration(milliseconds: 1900),
      );
      final codes = ObdParser.parseDTC(res);

      _append('> 03');
      _append(res);

      if (!mounted) return;
      setState(() {
        dtcCodes = codes;
      });
      _syncStore();

      _append('Parsed DTC: ${codes.isEmpty ? 'None' : codes.join(', ')}');
    } catch (e) {
      _append('DTC Error: $e');
    }
  }

  Future<void> _readVin() async {
    try {
      final res = await _commandService.sendAndReadWithRetry(
        '0902',
        retries: 4,
        wait: const Duration(milliseconds: 1800),
        gapBetweenRetries: const Duration(milliseconds: 800),
      );

      final vin = ObdParser.parseVin(res);

      if (vin != null) {
        final existingMileage = AppState.selectedVehicle['mileage']?.toString();

        try {
          final apiClient = ApiClient();
          final decoded = await apiClient.decodeVin(vin: vin);

          await AppState.setVehicleAndPersist(
            vin: decoded['vin']?.toString(),
            make: decoded['make']?.toString(),
            model: decoded['model']?.toString(),
            year: decoded['year']?.toString(),
            engine: decoded['engine']?.toString(),
            transmission: decoded['transmission']?.toString(),
            mileage: existingMileage,
          );
        } catch (apiError) {
          _append('Backend VIN decode failed: $apiError');

          final decoded = ObdParser.decodeVin(vin);
          await AppState.setVehicleAndPersist(
            vin: decoded['vin']?.toString(),
            make: decoded['make']?.toString(),
            model: decoded['model']?.toString(),
            year: decoded['year']?.toString(),
            engine: 'Unknown',
            transmission: 'Unknown',
            mileage: existingMileage,
          );
        }
      }

      _append('> 0902');
      _append(res);
      _append('Parsed VIN: ${vin ?? 'Unavailable'}');
    } catch (e) {
      _append('VIN Error: $e');
    }
  }

  Future<void> _autoScan() async {
    if (_autoScanRunning) return;

    try {
      if (!mounted) return;
      setState(() {
        _autoScanRunning = true;
        _scanFinished = false;
      });

      _append('Starting Auto Scan...');
      DiagnosticSessionStore.reset();

      await _initialize();
      await Future.delayed(const Duration(milliseconds: 600));

      await _readRPM();
      await Future.delayed(const Duration(milliseconds: 500));

      await _readSpeed();
      await Future.delayed(const Duration(milliseconds: 500));

      await _readTemp();
      await Future.delayed(const Duration(milliseconds: 500));

      await _readDTC();
      await Future.delayed(const Duration(milliseconds: 500));
      await _readVin();

      _append('Scan Complete');

      if (!mounted) return;
      setState(() {
        _scanFinished = true;
      });
    } catch (e) {
      _append('Auto Scan Error: $e');
    } finally {
      if (mounted) {
        setState(() {
          _autoScanRunning = false;
        });
      }
    }
  }

  Widget _buildLiveDataCard() {
    return Container(
      width: double.infinity,
      padding: const EdgeInsets.all(14),
      margin: const EdgeInsets.only(bottom: 12),
      decoration: BoxDecoration(
        color: const Color(0xFF1A1C21),
        borderRadius: BorderRadius.circular(16),
        border: Border.all(color: Colors.white12),
      ),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          const Text(
            'Live Data',
            style: TextStyle(
              color: Colors.white,
              fontWeight: FontWeight.bold,
              fontSize: 16,
            ),
          ),
          const SizedBox(height: 10),
          Text(
            'RPM: ${rpm ?? '--'}',
            style: const TextStyle(color: Colors.greenAccent, fontSize: 16),
          ),
          const SizedBox(height: 4),
          Text(
            'Speed: ${speed ?? '--'} km/h',
            style: const TextStyle(color: Colors.white, fontSize: 15),
          ),
          const SizedBox(height: 4),
          Text(
            'Coolant Temp: ${coolantTemp ?? '--'} °C',
            style: const TextStyle(color: Colors.white, fontSize: 15),
          ),
          const SizedBox(height: 10),
          const Text(
            'Fault Codes:',
            style: TextStyle(
              color: Colors.redAccent,
              fontWeight: FontWeight.w600,
            ),
          ),
          const SizedBox(height: 4),
          if (dtcCodes.isEmpty)
            const Text('• None', style: TextStyle(color: Colors.white70))
          else
            ...dtcCodes.map(
              (code) =>
                  Text('• $code', style: const TextStyle(color: Colors.white)),
            ),
        ],
      ),
    );
  }

  Widget _buildLogPanel() {
    return Expanded(
      child: Container(
        width: double.infinity,
        padding: const EdgeInsets.all(14),
        decoration: BoxDecoration(
          color: const Color(0xFF1A1C21),
          borderRadius: BorderRadius.circular(16),
          border: Border.all(color: Colors.white12),
        ),
        child: ListView.builder(
          itemCount: _logs.length,
          itemBuilder: (context, index) {
            return Padding(
              padding: const EdgeInsets.only(bottom: 8),
              child: Text(
                _logs[index],
                style: const TextStyle(
                  color: Colors.white,
                  fontFamily: 'monospace',
                  fontSize: 14,
                ),
              ),
            );
          },
        ),
      ),
    );
  }

  @override
  void dispose() {
    _bluetoothService.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: const Color(0xFF0F1115),
      appBar: AppBar(
        backgroundColor: const Color(0xFF0F1115),
        foregroundColor: Colors.white,
        title: Text(widget.device.name),
        actions: [
          IconButton(
            onPressed: _clearLogs,
            icon: const Icon(Icons.delete_outline),
          ),
        ],
      ),
      body: Padding(
        padding: const EdgeInsets.all(16),
        child: Column(
          children: [
            if (_connecting) const LinearProgressIndicator(),
            const SizedBox(height: 12),
            Row(
              children: [
                Expanded(
                  child: ElevatedButton(
                    onPressed: _connected ? _initialize : null,
                    child: const Text('Init ELM327'),
                  ),
                ),
                const SizedBox(width: 8),
                Expanded(
                  child: ElevatedButton(
                    onPressed: _connected
                        ? () async {
                            final res = await _commandService
                                .sendAndReadWithRetry(
                                  '0100',
                                  retries: 2,
                                  wait: const Duration(milliseconds: 1500),
                                );
                            _append('> 0100');
                            _append(res);
                          }
                        : null,
                    child: const Text('0100'),
                  ),
                ),
              ],
            ),
            const SizedBox(height: 8),
            Row(
              children: [
                Expanded(
                  child: ElevatedButton(
                    onPressed: _connected ? _readRPM : null,
                    child: const Text('RPM'),
                  ),
                ),
                const SizedBox(width: 8),
                Expanded(
                  child: ElevatedButton(
                    onPressed: _connected ? _readSpeed : null,
                    child: const Text('Speed'),
                  ),
                ),
              ],
            ),
            const SizedBox(height: 8),
            Row(
              children: [
                Expanded(
                  child: ElevatedButton(
                    onPressed: _connected ? _readTemp : null,
                    child: const Text('Temp'),
                  ),
                ),
              ],
            ),
            const SizedBox(height: 8),
            Row(
              children: [
                Expanded(
                  child: ElevatedButton(
                    onPressed: _connected ? _readDTC : null,
                    child: const Text('Read DTC'),
                  ),
                ),
                const SizedBox(width: 8),
                Expanded(
                  child: ElevatedButton(
                    onPressed: _connected ? _readVin : null,
                    child: const Text('Read VIN'),
                  ),
                ),
              ],
            ),
            const SizedBox(height: 8),
            SizedBox(
              width: double.infinity,
              child: ElevatedButton(
                onPressed: _connected && !_autoScanRunning ? _autoScan : null,
                child: Text(_autoScanRunning ? 'Scanning...' : 'Auto Scan Now'),
              ),
            ),
            const SizedBox(height: 12),
            _buildLiveDataCard(),
            if (_scanFinished)
              Padding(
                padding: const EdgeInsets.only(bottom: 12),
                child: SizedBox(
                  width: double.infinity,
                  child: ElevatedButton(
                    onPressed: () {
                      Navigator.pushReplacementNamed(
                        context,
                        '/live-diagnostics',
                      );
                    },
                    child: const Text('Continue to Diagnostics'),
                  ),
                ),
              ),
            _buildLogPanel(),
          ],
        ),
      ),
    );
  }
}
