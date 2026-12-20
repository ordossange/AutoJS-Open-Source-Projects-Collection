package org.openmobile.agent;

/** Stateless periodic motion shared by the Android mascot and host tests. */
final class RobotMotion {
    private RobotMotion() {}
    static double phase(long millis, long period) {
        return Math.floorMod(millis, period) * (2.0 * Math.PI / period);
    }
    static float bob(long millis, boolean working, boolean happy) {
        return (float) ((happy ? 2.1 : working ? 1.6 : 1.15) * Math.sin(phase(millis, happy ? 880 : working ? 1200 : 2400)));
    }
    static float tilt(long millis, boolean working, boolean error) {
        return (float)((error ? 2.6 : working ? 2.0 : 1.0) * Math.sin(phase(millis, error ? 480 : working ? 1400 : 3200)));
    }
    static float arm(long millis, boolean working, boolean happy) {
        return (float)((happy ? 17.0 : working ? 11.0 : 3.0) * Math.sin(phase(millis, happy ? 880 : working ? 1200 : 2400)));
    }
    static float blink(long millis) {
        long t = Math.floorMod(millis, 3800L);
        if (t < 3500L) return 1f;
        return (float)(1.0 - 0.92 * Math.sin(Math.PI * (t - 3500L) / 300.0));
    }
    static float pulse(long millis, boolean working) {
        return (float)(0.5 + 0.5 * Math.sin(phase(millis, working ? 800 : 2400)));
    }
    static long delay(boolean busy, boolean powerSaver) {
        return powerSaver ? (busy ? 85L : 150L) : (busy ? 33L : 65L);
    }
}
