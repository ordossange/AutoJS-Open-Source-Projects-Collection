/**
 * ui-elements.js — Central map of all Uber app UI elements
 *
 * Pure data module. No functions, no logic.
 * Every element follows: { id, text, description }
 *   - id: Android resource ID (com.ubercab:id/xxx)
 *   - text: Visible text label for fallback matching
 *   - description: Human-readable purpose
 *
 * This is the ONLY place Uber resource IDs are defined.
 * Real IDs will be mapped during actual device testing — these are best-guess placeholders.
 */

var ELEMENTS = {
    // --- Navigation screens ---
    homeTab: {
        id: "com.ubercab:id/bottom_nav_home",
        text: "Home",
        description: "Bottom navigation home tab"
    },
    shuttleTab: {
        id: "com.ubercab:id/bottom_nav_shuttle",
        text: "Shuttle",
        description: "Bottom navigation shuttle tab"
    },
    shuttleSectionHeader: {
        id: "com.ubercab:id/shuttle_section_header",
        text: "Shuttle",
        description: "Shuttle section header on home screen"
    },

    // --- Shuttle booking screen ---
    daySunday: {
        id: "com.ubercab:id/day_selector_sun",
        text: "Sun",
        description: "Sunday day selector button"
    },
    dayMonday: {
        id: "com.ubercab:id/day_selector_mon",
        text: "Mon",
        description: "Monday day selector button"
    },
    dayTuesday: {
        id: "com.ubercab:id/day_selector_tue",
        text: "Tue",
        description: "Tuesday day selector button"
    },
    dayWednesday: {
        id: "com.ubercab:id/day_selector_wed",
        text: "Wed",
        description: "Wednesday day selector button"
    },
    dayThursday: {
        id: "com.ubercab:id/day_selector_thu",
        text: "Thu",
        description: "Thursday day selector button"
    },

    // --- Time slot selection ---
    morningSlot: {
        id: "com.ubercab:id/time_slot_morning",
        text: "Morning",
        description: "Morning time slot selector"
    },
    eveningSlot: {
        id: "com.ubercab:id/time_slot_evening",
        text: "Evening",
        description: "Evening time slot selector"
    },
    timeSlotOption: {
        id: "com.ubercab:id/time_slot_option",
        text: "",
        description: "Individual time slot option in the list"
    },

    // --- Booking actions ---
    confirmButton: {
        id: "com.ubercab:id/confirm_booking_btn",
        text: "Confirm",
        description: "Confirm booking button"
    },
    cancelButton: {
        id: "com.ubercab:id/cancel_booking_btn",
        text: "Cancel",
        description: "Cancel booking button"
    },
    bookRideButton: {
        id: "com.ubercab:id/book_ride_btn",
        text: "Book",
        description: "Book ride button on shuttle screen"
    },

    // --- Pickup / Dropoff ---
    pickupStopSelector: {
        id: "com.ubercab:id/pickup_stop_selector",
        text: "Pickup",
        description: "Pickup stop selection dropdown"
    },
    dropoffStopSelector: {
        id: "com.ubercab:id/dropoff_stop_selector",
        text: "Dropoff",
        description: "Dropoff stop selection dropdown"
    },

    // --- Booking status ---
    bookingConfirmation: {
        id: "com.ubercab:id/booking_confirmation",
        text: "Booked",
        description: "Booking confirmation indicator"
    },
    rideStatusCard: {
        id: "com.ubercab:id/ride_status_card",
        text: "",
        description: "Active ride status card on home screen"
    }
};

// Deep-freeze to prevent runtime mutation
var keys = Object.keys(ELEMENTS);
for (var i = 0; i < keys.length; i++) {
    Object.freeze(ELEMENTS[keys[i]]);
}
Object.freeze(ELEMENTS);

module.exports = ELEMENTS;
