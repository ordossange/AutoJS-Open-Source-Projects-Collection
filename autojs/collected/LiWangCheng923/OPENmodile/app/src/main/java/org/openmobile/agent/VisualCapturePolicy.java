package org.openmobile.agent;

/** Pure helper for a display screenshot crop and compatible text-only retry. */
final class VisualCapturePolicy {
    private VisualCapturePolicy() {}
    static int[] crop(int[] bounds, int width, int height) {
        if (bounds == null || bounds.length != 4 || width <= 0 || height <= 0) return null;
        int l = Math.max(0, bounds[0]), t = Math.max(0, bounds[1]);
        int r = Math.min(width, bounds[2]), b = Math.min(height, bounds[3]);
        if (r <= l || b <= t) return null;
        return new int[]{l,t,r-l,b-t};
    }
    static boolean mayRetryText(String message) {
        return message != null && (message.startsWith("HTTP 400 ") ||
            message.startsWith("HTTP 415 ") || message.startsWith("HTTP 422 "));
    }
}
