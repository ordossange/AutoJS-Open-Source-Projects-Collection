import 'dart:async';

import 'obd_bluetooth_service.dart';

class ObdCommandService {
  final ObdBluetoothService bluetoothService;

  ObdCommandService(this.bluetoothService);

  Future<String> sendAndRead(
    String command, {
    Duration wait = const Duration(milliseconds: 1400),
  }) async {
    final buffer = StringBuffer();
    late final StreamSubscription<String> sub;

    sub = bluetoothService.incomingDataStream.listen((chunk) {
      buffer.write(chunk);
    });

    final sent = await bluetoothService.sendCommand(command);
    if (!sent) {
      await sub.cancel();
      throw Exception('Failed to send command: $command');
    }

    await Future.delayed(wait);
    await sub.cancel();

    return buffer.toString().trim();
  }

  Future<String> sendAndReadWithRetry(
    String command, {
    int retries = 3,
    Duration wait = const Duration(milliseconds: 1400),
    Duration gapBetweenRetries = const Duration(milliseconds: 450),
  }) async {
    String last = '';

    for (int i = 0; i < retries; i++) {
      last = await sendAndRead(command, wait: wait);

      final upper = last.toUpperCase();
      final hasUsefulResponse = upper.contains('41') || upper.contains('43');

      final noData = upper.contains('NO DATA') || upper.trim().isEmpty;

      if (hasUsefulResponse && !noData) {
        return last;
      }

      await Future.delayed(gapBetweenRetries);
    }

    return last;
  }

  Future<List<String>> initializeElm327() async {
    final responses = <String>[];

    responses.add(
      await sendAndRead('ATZ', wait: const Duration(milliseconds: 1800)),
    );
    responses.add(
      await sendAndRead('ATE0', wait: const Duration(milliseconds: 1200)),
    );
    responses.add(
      await sendAndRead('ATL0', wait: const Duration(milliseconds: 1200)),
    );
    responses.add(
      await sendAndRead('ATS0', wait: const Duration(milliseconds: 1200)),
    );
    responses.add(
      await sendAndRead('ATH0', wait: const Duration(milliseconds: 1200)),
    );
    responses.add(
      await sendAndRead('ATSP0', wait: const Duration(milliseconds: 1400)),
    );

    return responses;
  }
}
