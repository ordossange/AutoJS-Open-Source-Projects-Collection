class DemoData {
  static final List<Map<String, dynamic>> garages = [
    {
      "id": "g1",
      "name": "Al Noor Auto Workshop",
      "address": "Sharjah Industrial Area 4, Sharjah",
      "phone": "+971521425888",
      "rating": 4.7,
      "speciality": "Diagnostics, German Cars",
      "openNow": true,
      "hours": "Mon-Sat • 8:00 AM - 8:00 PM",
      "estimatedInspectionCostAed": "AED 150 - AED 250",
    },
    {
      "id": "g2",
      "name": "Blue Line Garage",
      "address": "Al Quoz Industrial Area 2, Dubai",
      "phone": "+971502345678",
      "rating": 4.5,
      "speciality": "General Repair, Engine Work",
      "openNow": true,
      "hours": "Mon-Sat • 9:00 AM - 7:00 PM",
      "estimatedInspectionCostAed": "AED 120 - AED 220",
    },
    {
      "id": "g3",
      "name": "Prime Auto Care",
      "address": "Al Qusais Industrial Area, Dubai",
      "phone": "+971503456789",
      "rating": 4.6,
      "speciality": "OBD Diagnostics, Electrical",
      "openNow": false,
      "hours": "Mon-Fri • 8:30 AM - 6:30 PM",
      "estimatedInspectionCostAed": "AED 130 - AED 240",
    },
    {
      "id": "g4",
      "name": "Royal Motor Garage",
      "address": "Mussafah M-10, Abu Dhabi",
      "phone": "+971504567890",
      "rating": 4.8,
      "speciality": "Luxury Cars, Exhaust Systems",
      "openNow": true,
      "hours": "Mon-Sat • 8:00 AM - 9:00 PM",
      "estimatedInspectionCostAed": "AED 180 - AED 300",
    },
    {
      "id": "g5",
      "name": "Fast Track Auto Service",
      "address": "Industrial Area 6, Sharjah",
      "phone": "+971505678901",
      "rating": 4.4,
      "speciality": "Quick Service, Cooling System",
      "openNow": true,
      "hours": "Daily • 8:00 AM - 10:00 PM",
      "estimatedInspectionCostAed": "AED 100 - AED 180",
    },
    {
      "id": "g6",
      "name": "Desert Piston Garage",
      "address": "Ras Al Khor, Dubai",
      "phone": "+971506789012",
      "rating": 4.3,
      "speciality": "Engine Repair, Performance",
      "openNow": false,
      "hours": "Mon-Sat • 9:00 AM - 6:00 PM",
      "estimatedInspectionCostAed": "AED 140 - AED 260",
    },
    {
      "id": "g7",
      "name": "Titan Auto Hub",
      "address": "Ajman Industrial Area 2, Ajman",
      "phone": "+971507890123",
      "rating": 4.5,
      "speciality": "Suspension, Diagnostics",
      "openNow": true,
      "hours": "Mon-Sat • 8:30 AM - 8:30 PM",
      "estimatedInspectionCostAed": "AED 120 - AED 210",
    },
    {
      "id": "g8",
      "name": "German Tech Motors",
      "address": "Al Quoz Industrial Area 3, Dubai",
      "phone": "+971508901234",
      "rating": 4.9,
      "speciality": "BMW, Mercedes, Audi",
      "openNow": true,
      "hours": "Mon-Sat • 8:00 AM - 7:00 PM",
      "estimatedInspectionCostAed": "AED 200 - AED 350",
    },
    {
      "id": "g9",
      "name": "EcoFix Garage",
      "address": "Industrial Area, Abu Dhabi",
      "phone": "+971509012345",
      "rating": 4.2,
      "speciality": "Emissions, Catalytic Systems",
      "openNow": true,
      "hours": "Mon-Fri • 8:00 AM - 6:00 PM",
      "estimatedInspectionCostAed": "AED 110 - AED 200",
    },
    {
      "id": "g10",
      "name": "Auto Experts Center",
      "address": "Industrial Area 10, Sharjah",
      "phone": "+971501112223",
      "rating": 4.6,
      "speciality": "Fuel System, Sensors",
      "openNow": true,
      "hours": "Daily • 9:00 AM - 9:00 PM",
      "estimatedInspectionCostAed": "AED 130 - AED 230",
    },
  ];

  static List<Map<String, dynamic>> sparePartsForFault(String code) {
    switch (code) {
      case 'P0420':
        return [
          {
            "name": "Catalytic Converter",
            "price": "AED 1800 - AED 4000",
            "query": "BMW M5 CS catalytic converter UAE",
          },
          {
            "name": "Oxygen Sensor",
            "price": "AED 250 - AED 900",
            "query": "BMW M5 CS oxygen sensor UAE",
          },
          {
            "name": "Exhaust Gasket",
            "price": "AED 50 - AED 180",
            "query": "BMW exhaust gasket UAE",
          },
        ];
      case 'P0171':
        return [
          {
            "name": "MAF Sensor",
            "price": "AED 250 - AED 850",
            "query": "BMW M5 CS MAF sensor UAE",
          },
          {
            "name": "Vacuum Hose",
            "price": "AED 40 - AED 150",
            "query": "BMW vacuum hose UAE",
          },
          {
            "name": "Fuel Injector",
            "price": "AED 350 - AED 1200",
            "query": "BMW M5 CS fuel injector UAE",
          },
        ];
      case 'P0128':
        return [
          {
            "name": "Thermostat",
            "price": "AED 180 - AED 650",
            "query": "BMW M5 CS thermostat UAE",
          },
          {
            "name": "Coolant Temperature Sensor",
            "price": "AED 80 - AED 300",
            "query": "BMW coolant temperature sensor UAE",
          },
          {
            "name": "Coolant",
            "price": "AED 60 - AED 180",
            "query": "BMW coolant UAE",
          },
        ];
      default:
        return [
          {
            "name": "Diagnostic Replacement Part",
            "price": "AED 100 - AED 500",
            "query": "car spare parts UAE",
          },
        ];
    }
  }
}
