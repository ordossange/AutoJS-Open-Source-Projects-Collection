YouTube Demo Link:
https://youtu.be/I7FQI3Ik6XU?feature=shared

Website Link:
https://auto-xpert-website.vercel.app/

How to Run the Frontend
Open the Flutter project in VS Code or Android Studio.

Navigate to the Flutter app directory:

cd AutoXpert_Flutter_App

Install packages:

flutter pub get
Connect a real Android phone or launch an emulator.

Run the app:

flutter run
How to Run the Backend

Navigate to the backend folder:

cd backend
Create and activate a virtual environment.

Install dependencies:

pip install -r requirements.txt

Create a .env file and add:

GEMINI_API_KEY=your_gemini_api_key_here

Start the backend:

uvicorn app.main:app --reload --host 0.0.0.0 --port 8000

API Configuration

The frontend API base URL is configured in api_config.dart.

For browser or emulator testing, localhost-based URLs may be used.
For a real Android device, the backend must use the laptop’s local network IP address, and the phone must be connected to the same Wi-Fi network.

Firebase Setup

Firebase Authentication is used for login and secure API access.
Cloud Firestore is used to store user profile data and current vehicle information.

To run the project correctly, Firebase must be configured locally in the Flutter project.

End-User Guide

After opening the application, the user signs in using their credentials. Once authenticated, the user reaches the dashboard, where diagnostics, marketplace, vehicle details, and profile sections are available.

To perform diagnostics, the user selects the OBD-II connection option. The system displays paired Bluetooth devices, and the user chooses the ELM327 scanner. After connection, the application can initialize the scanner and perform an automatic scan. During this process, the application retrieves RPM, vehicle speed, coolant temperature, VIN, and diagnostic trouble codes.

If a fault code is detected, the user can continue to the diagnostic screens. The fault summary screen presents all detected codes, and selecting a code opens the detailed analysis page. This page displays the fault description, severity, likely causes, recommended actions, safe-to-drive guidance, spare parts suggestions, and estimated repair cost in AED.

The user can also open the spare parts screen to review recommended components and search for them online. The garage section provides a list of selected garages in Sharjah and Dubai, and the user can contact a garage directly through WhatsApp with a pre-filled message containing detected fault information. A PDF diagnostic report can also be generated from the fault details screen.

AI Functionality

AutoXpert uses the Gemini API to generate structured automotive explanations for detected vehicle faults and chatbot questions. For common diagnostic trouble codes, the backend first checks a predefined database to provide fast and consistent responses. When deeper explanation is needed, the backend forwards the request to Gemini and returns the structured result to the application.

Garage Listing Note

The current version of AutoXpert does not use a live garages API. Instead, the system includes a manually curated list of selected garages across Sharjah and Dubai. This decision was made during implementation to avoid the high cost and added complexity of third-party places APIs while still demonstrating the intended functionality.

Spare Parts Note

The spare parts screen supports both fallback demo data and backend-assisted recommendations. It also provides a Google Shopping search option for the detected part and vehicle context.
