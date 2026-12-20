EN
AutoXCarLauncher — v0.1.0-alpha (First public test)
Welcome to the AutoXCarLauncher repository—a minimalist car launcher developed in Kotlin and Jetpack Compose.

The interface is inspired by modern Android Automotive systems (Polestar/Volvo) and adapted for ultra-wide car screens (including 1920x720, 12.3-inch aspect ratios).
⚠️ IMPORTANT: Current project status
This is the very first, early alpha version (WIP — Work in Progress). The product is currently in its infancy; the architecture is being actively refined. Bugs, crashes, and instability on specific Chinese head units (HUs) may occur.

This release is primarily intended to find like-minded users, test the basic interface grid, and verify compatibility with various media systems.

🛠 What's already implemented in this version:
Adaptive grid for wide screens: Widgets are arranged in a single row closer to the bottom of the screen, leaving the top area free for wallpaper, date, and time.

Dynamic scaling (UI Scale): A unique custom scaling engine has been implemented. The settings allow you to smoothly change the size of the entire interface (from 70% to 150%), which solves the problem of gigantic elements on screens with non-standard system DPI.

Full Screen (Immersive Mode): The launcher automatically hides the standard Android top bar and bottom navigation buttons, taking up 100% of the display's usable area.

Music Brings to Life: * Supports interception of metadata and actual album art (tested on Yandex.Music, Spotify, and VK) via MediaSession.

Control buttons send standard global system media keys.

Inaccessible system playlists have been replaced with a legal workaround: "Listening History" on the player screen.

Weather with Geocoder: Works via the free Open-Meteo API. Manual city search by name is now available; coordinates are determined automatically via the geocoder.

Customizable Dock and Widgets: Ability to assign launches to any installed apps with a long press. Data is securely stored via Jetpack DataStore.

📋 Requirements for Correct Operation
For full testing, the launcher requires the following system permissions (requested on the Setup Screen):

Notification access (required to intercept album art and track titles from third-party players).

Accessibility Service access (required to emulate the "Back" and "Recent" buttons on non-rooted radios).

Geolocation access (for the weather widget).
🤝 Feedback
I welcome constructive criticism, bug reports, and suggestions for interface improvements. If the launcher displays incorrectly at your screen resolution, please create an issue specifying your head unit model and its resolution.
