class ObdParser {
  static List<int> _hexBytes(String raw) {
    var s = raw.toUpperCase();

    s = s
        .replaceAll('SEARCHING...', ' ')
        .replaceAll('SEARCHING', ' ')
        .replaceAll('NO DATA', ' ')
        .replaceAll('STOPPED', ' ')
        .replaceAll('UNABLE TO CONNECT', ' ')
        .replaceAll('BUS INIT', ' ')
        .replaceAll('OK', ' ')
        .replaceAll('ELM327', ' ')
        .replaceAll('>', ' ')
        .replaceAll('\r', ' ')
        .replaceAll('\n', ' ');

    s = s.replaceAll(RegExp(r'[^0-9A-F ]'), ' ');
    s = s.replaceAll(' ', '');

    if (s.length.isOdd) {
      s = s.substring(0, s.length - 1);
    }

    final bytes = <int>[];
    for (int i = 0; i < s.length; i += 2) {
      final pair = s.substring(i, i + 2);
      bytes.add(int.parse(pair, radix: 16));
    }
    return bytes;
  }

  static List<int> _allModePidIndexes(List<int> bytes, int mode, int pid) {
    final indexes = <int>[];
    for (int i = 0; i < bytes.length - 1; i++) {
      if (bytes[i] == mode && bytes[i + 1] == pid) {
        indexes.add(i);
      }
    }
    return indexes;
  }

  static int? parseRPM(String raw) {
    final bytes = _hexBytes(raw);
    final indexes = _allModePidIndexes(bytes, 0x41, 0x0C);
    if (indexes.isEmpty) return null;

    final values = <int>[];
    for (final idx in indexes) {
      if (idx + 3 < bytes.length) {
        final a = bytes[idx + 2];
        final b = bytes[idx + 3];
        final rpm = ((a * 256) + b) ~/ 4;
        if (rpm > 0 && rpm < 10000) {
          values.add(rpm);
        }
      }
    }

    if (values.isEmpty) return null;

    // Prefer the highest non-zero plausible value
    values.sort();
    return values.last;
  }

  static int? parseSpeed(String raw) {
    final bytes = _hexBytes(raw);
    final indexes = _allModePidIndexes(bytes, 0x41, 0x0D);
    if (indexes.isEmpty) return null;

    final values = <int>[];
    for (final idx in indexes) {
      if (idx + 2 < bytes.length) {
        final speed = bytes[idx + 2];
        if (speed >= 0 && speed <= 260) {
          values.add(speed);
        }
      }
    }

    if (values.isEmpty) return null;

    // Speed can legitimately be 0, so prefer latest plausible value
    return values.last;
  }

  static int? parseCoolantTemp(String raw) {
    final bytes = _hexBytes(raw);
    final indexes = _allModePidIndexes(bytes, 0x41, 0x05);
    if (indexes.isEmpty) return null;

    final values = <int>[];
    for (final idx in indexes) {
      if (idx + 2 < bytes.length) {
        final temp = bytes[idx + 2] - 40;
        if (temp >= -40 && temp <= 215) {
          values.add(temp);
        }
      }
    }

    if (values.isEmpty) return null;

    return values.last;
  }

  static List<String> parseDTC(String raw) {
    final bytes = _hexBytes(raw);
    final codes = <String>[];

    for (int i = 0; i < bytes.length; i++) {
      if (bytes[i] != 0x43) continue;

      // After 0x43, read two-byte pairs until another 0x43 or end
      for (int j = i + 1; j + 1 < bytes.length; j += 2) {
        // If another mode-43 header starts, stop this block
        if (bytes[j] == 0x43) break;

        final a = bytes[j];
        final b = bytes[j + 1];

        if (a == 0x00 && b == 0x00) continue;

        final type = ['P', 'C', 'B', 'U'][(a & 0xC0) >> 6];
        final d1 = ((a & 0x30) >> 4).toString();
        final d2 = (a & 0x0F).toRadixString(16).toUpperCase();
        final d3 = ((b & 0xF0) >> 4).toRadixString(16).toUpperCase();
        final d4 = (b & 0x0F).toRadixString(16).toUpperCase();

        final code = '$type$d1$d2$d3$d4';
        if (code != 'P0000') {
          codes.add(code);
        }
      }
    }

    return codes.toSet().toList();
  }

  static String? parseVin(String raw) {
    final bytes = _hexBytes(raw);
    final vinBytes = <int>[];

    for (int i = 0; i < bytes.length - 2; i++) {
      if (bytes[i] == 0x49 && bytes[i + 1] == 0x02) {
        for (int j = i + 3; j < bytes.length; j++) {
          if (bytes[j] == 0x49 &&
              j + 1 < bytes.length &&
              bytes[j + 1] == 0x02) {
            break;
          }
          if (bytes[j] == 0x00) continue;
          if (bytes[j] >= 0x20 && bytes[j] <= 0x7E) {
            vinBytes.add(bytes[j]);
          }
        }
      }
    }

    if (vinBytes.isEmpty) {
      return null;
    }

    final vin = String.fromCharCodes(vinBytes).trim();
    return vin.isEmpty ? null : vin;
  }

  static Map<String, String> decodeVin(String vin) {
    final yearCode = vin.length >= 10 ? vin[9] : '';
    final year = _vinYearMap[yearCode] ?? 'Unknown';
    final wmi = vin.length >= 3 ? vin.substring(0, 3) : '';
    final prefix2 = vin.length >= 2 ? vin.substring(0, 2) : '';
    final make =
        _wmiManufacturers[wmi] ?? _wmiManufacturers[prefix2] ?? 'Unknown';
    final model = _vinModels[wmi] ?? make;

    return {'vin': vin, 'make': make, 'model': model, 'year': year};
  }

  static const Map<String, String> _vinYearMap = {
    'A': '2010',
    'B': '2011',
    'C': '2012',
    'D': '2013',
    'E': '2014',
    'F': '2015',
    'G': '2016',
    'H': '2017',
    'J': '2018',
    'K': '2019',
    'L': '2020',
    'M': '2021',
    'N': '2022',
    'P': '2023',
    'R': '2024',
    'S': '2025',
    'T': '2026',
    'V': '2027',
    'W': '2028',
    'X': '2029',
    'Y': '2030',
    '1': '2001',
    '2': '2002',
    '3': '2003',
    '4': '2004',
    '5': '2005',
    '6': '2006',
    '7': '2007',
    '8': '2008',
    '9': '2009',
    '0': '2000',
  };

  static const Map<String, String> _wmiManufacturers = {
    'WBA': 'BMW',
    'WBS': 'BMW',
    '5UX': 'BMW',
    '1HG': 'Honda',
    '2HG': 'Honda',
    'JHM': 'Honda',
    '1FA': 'Ford',
    '1FT': 'Ford',
    '1C4': 'Jeep',
    '3FA': 'Ford',
    '4T1': 'Toyota',
    '5YJ': 'Tesla',
    'WDB': 'Mercedes-Benz',
    'WDC': 'Mercedes-Benz',
    '1G1': 'Chevrolet',
    '1G2': 'Pontiac',
    'JM1': 'Mazda',
  };

  static const Map<String, String> _vinModels = {
    'WBS': 'M5 CS',
    'WBA': '5 Series',
    '1HG': 'Accord',
    '2HG': 'Civic',
    'JHM': 'Accord',
    '1FA': 'F-150',
    '1FT': 'F-150',
    '1C4': 'Wrangler',
    '4T1': 'Camry',
    '5YJ': 'Model 3',
    'WDB': 'C-Class',
    'WDC': 'GLE',
    '1G1': 'Cruze',
    'JM1': 'Mazda3',
  };
}
