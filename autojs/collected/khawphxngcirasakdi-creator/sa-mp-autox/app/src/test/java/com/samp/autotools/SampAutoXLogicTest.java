package com.samp.autotools;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import android.graphics.Bitmap;
import android.graphics.Color;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = {35})
public class SampAutoXLogicTest {

    private GameStateManager state;

    @Before
    public void setUp() {
        state = GameStateManager.getInstance();
        state.triggerEmergencyStop("reset");
        state.resetSessionCounters();
        state.setMiningOreLimit(60);
        state.setFishingRoi(0.65f, 0.16f, 0.94f, 0.84f);
    }

    private void fillRect(Bitmap bmp, int left, int top, int right, int bottom, int color) {
        int w = right - left;
        int h = bottom - top;
        int[] pixels = new int[w * h];
        java.util.Arrays.fill(pixels, color);
        bmp.setPixels(pixels, 0, w, left, top, w, h);
    }

    @Test
    public void testFishingFrameDetectionLocatesGreenBarAndFish() {
        Bitmap bitmap = Bitmap.createBitmap(400, 800, Bitmap.Config.ARGB_8888);
        fillRect(bitmap, 0, 0, 400, 800, Color.rgb(18, 22, 30));

        // Inside ROI x=[260..376], y=[128..672]; place green bar at y=400..540
        fillRect(bitmap, 300, 400, 340, 540, Color.rgb(30, 230, 90));

        // Place orange fish marker above the green bar at y=240..280
        fillRect(bitmap, 305, 240, 335, 280, Color.rgb(255, 165, 0));

        ImageDetection.FishingAnalysisResult result =
                ImageDetection.analyzeFishingFrame(bitmap, state);

        assertTrue("Minigame should be detected", result.minigameVisible);
        assertTrue("Fish indicator should be detected", result.fishDetected);
        assertTrue("Fish should be above target center", result.fishCenterY < result.targetCenterY);

        bitmap.recycle();
    }

    @Test
    public void testOreColorClassification() {
        float[] hsv = new float[3];
        assertEquals(
                GameStateManager.OreType.GREEN,
                ImageDetection.classifyOreColor(Color.rgb(34, 210, 85), hsv)
        );
        assertEquals(
                GameStateManager.OreType.PURPLE,
                ImageDetection.classifyOreColor(Color.rgb(175, 70, 245), hsv)
        );
        assertEquals(
                GameStateManager.OreType.RED,
                ImageDetection.classifyOreColor(Color.rgb(235, 45, 55), hsv)
        );
    }

    @Test
    public void testOreLimitStopsAutomationAt60() {
        state.startSession(GameStateManager.Mode.MINING, "Mining");
        assertTrue(state.isRunning());

        for (int i = 0; i < 59; i++) {
            boolean stopped = state.recordOreAndCheckLimit(GameStateManager.OreType.PURPLE);
            assertFalse(stopped);
            assertTrue(state.isRunning());
        }

        boolean limitTriggered = state.recordOreAndCheckLimit(GameStateManager.OreType.PURPLE);
        assertTrue("Should trigger stop at 60 ores", limitTriggered);
        assertFalse("Running flag must be false after 60 ores", state.isRunning());
        assertEquals(GameStateManager.EngineState.STOPPED, state.getEngineState());
    }

    @Test
    public void testMiningBaselineDeltaDetectsNewOreOnly() {
        Bitmap baselineFrame = Bitmap.createBitmap(400, 300, Bitmap.Config.ARGB_8888);
        fillRect(baselineFrame, 0, 0, 400, 300, Color.rgb(18, 22, 30));
        // Pre-existing static green grass inside ROI
        fillRect(baselineFrame, 20, 20, 80, 60, Color.rgb(34, 210, 85));

        ImageDetection.OreColorStats baseline = ImageDetection.captureMiningColorSnapshot(baselineFrame);

        Bitmap afterMiningFrame = Bitmap.createBitmap(400, 300, Bitmap.Config.ARGB_8888);
        fillRect(afterMiningFrame, 0, 0, 400, 300, Color.rgb(18, 22, 30));
        // Same static green grass plus newly appeared purple ore toast in bottom ROI
        fillRect(afterMiningFrame, 20, 20, 80, 60, Color.rgb(34, 210, 85));
        fillRect(afterMiningFrame, 120, 210, 260, 245, Color.rgb(175, 70, 245));

        ImageDetection.MiningAnalysisResult result =
                ImageDetection.analyzeMiningNotificationWithBaseline(afterMiningFrame, baseline, 0.65f);

        assertEquals(GameStateManager.OreType.PURPLE, result.detectedOre);
        assertTrue(result.completionDetected);

        baselineFrame.recycle();
        afterMiningFrame.recycle();
    }
}
