package com.samp.autotools;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 * Image processing and OCR detection engine for SA-MP Mobile fishing and mining minigames.
 */
public class ImageDetection {

    private static final String TAG = "ImageDetection";

    private static volatile TextRecognizer textRecognizer;

    public static class FishingAnalysisResult {
        public final boolean minigameVisible;
        public final boolean fishDetected;
        public final float fishCenterY;     // normalized 0.0 (top of ROI) .. 1.0 (bottom of ROI)
        public final float targetTopY;      // normalized 0.0 .. 1.0
        public final float targetBottomY;   // normalized 0.0 .. 1.0
        public final float targetCenterY;   // normalized 0.0 .. 1.0
        public final float confidence;

        public FishingAnalysisResult(
                boolean minigameVisible,
                boolean fishDetected,
                float fishCenterY,
                float targetTopY,
                float targetBottomY,
                float confidence
        ) {
            this.minigameVisible = minigameVisible;
            this.fishDetected = fishDetected;
            this.fishCenterY = fishCenterY;
            this.targetTopY = targetTopY;
            this.targetBottomY = targetBottomY;
            this.targetCenterY = (targetTopY + targetBottomY) * 0.5f;
            this.confidence = confidence;
        }
    }

    public static class MiningAnalysisResult {
        public final boolean completionDetected;
        public final GameStateManager.OreType detectedOre;
        public final String recognizedText;
        public final float colorScore;

        public MiningAnalysisResult(
                boolean completionDetected,
                GameStateManager.OreType detectedOre,
                String recognizedText,
                float colorScore
        ) {
            this.completionDetected = completionDetected;
            this.detectedOre = detectedOre;
            this.recognizedText = recognizedText;
            this.colorScore = colorScore;
        }
    }

    private static TextRecognizer getTextRecognizer() {
        if (textRecognizer == null) {
            synchronized (ImageDetection.class) {
                if (textRecognizer == null) {
                    textRecognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
                }
            }
        }
        return textRecognizer;
    }

    /**
     * Analyzes a captured screen frame inside the configured fishing ROI to locate the green target
     * zone and the vertical fish position.
     */
    @NonNull
    public static FishingAnalysisResult analyzeFishingFrame(
            @Nullable Bitmap frame,
            @NonNull GameStateManager state
    ) {
        if (frame == null || frame.isRecycled()) {
            return new FishingAnalysisResult(false, false, 0.5f, 0.4f, 0.6f, 0f);
        }

        int width = frame.getWidth();
        int height = frame.getHeight();
        int left = Math.max(0, Math.min(width - 2, (int) (state.getFishingRoiLeft() * width)));
        int top = Math.max(0, Math.min(height - 2, (int) (state.getFishingRoiTop() * height)));
        int right = Math.max(left + 2, Math.min(width, (int) (state.getFishingRoiRight() * width)));
        int bottom = Math.max(top + 2, Math.min(height, (int) (state.getFishingRoiBottom() * height)));

        int roiW = right - left;
        int roiH = bottom - top;
        if (roiW < 12 || roiH < 24) {
            return new FishingAnalysisResult(false, false, 0.5f, 0.4f, 0.6f, 0f);
        }

        int stepX = Math.max(2, roiW / 60);
        int stepY = Math.max(2, roiH / 140);
        int cols = (roiW + stepX - 1) / stepX;
        int rows = (roiH + stepY - 1) / stepY;

        int[] colGreenCounts = new int[cols];
        int[] rowGreenCounts = new int[rows];
        int totalGreenPixels = 0;

        float[] hsv = new float[3];
        int[] rowPixels = new int[roiW];

        for (int r = 0, y = top; r < rows && y < bottom; r++, y += stepY) {
            frame.getPixels(rowPixels, 0, roiW, left, y, roiW, 1);
            for (int c = 0, xOff = 0; c < cols && xOff < roiW; c++, xOff += stepX) {
                int pixel = rowPixels[xOff];
                if (isGreenTargetColor(pixel, hsv)) {
                    colGreenCounts[c]++;
                    rowGreenCounts[r]++;
                    totalGreenPixels++;
                }
            }
        }

        // Find dominant column cluster for the fishing bar
        int bestCol = -1;
        int bestColSum = 0;
        for (int c = 0; c < cols; c++) {
            int windowSum = colGreenCounts[c];
            if (c > 0) windowSum += colGreenCounts[c - 1];
            if (c + 1 < cols) windowSum += colGreenCounts[c + 1];
            if (windowSum > bestColSum) {
                bestColSum = windowSum;
                bestCol = c;
            }
        }

        // Require coherent vertical green zone (at least 6 sampled rows and minimum pixel density)
        int minGreenThreshold = Math.max(10, (rows * 4) / 100);
        if (bestCol < 0 || totalGreenPixels < minGreenThreshold) {
            return new FishingAnalysisResult(false, false, 0.5f, 0.4f, 0.6f, 0f);
        }

        // Expand around bestCol to cover the entire width of the detected green bar
        int barColThreshold = Math.max(2, colGreenCounts[bestCol] / 3);
        int trackColStart = bestCol;
        while (trackColStart > 0 && colGreenCounts[trackColStart - 1] >= barColThreshold) {
            trackColStart--;
        }
        int trackColEnd = bestCol;
        while (trackColEnd < cols - 1 && colGreenCounts[trackColEnd + 1] >= barColThreshold) {
            trackColEnd++;
        }
        trackColStart = Math.max(0, trackColStart - 2);
        trackColEnd = Math.min(cols - 1, trackColEnd + 2);

        // Locate contiguous green target bar rows
        int targetFirstRow = -1;
        int targetLastRow = -1;
        int coherentGreenRows = 0;
        for (int r = 0; r < rows; r++) {
            if (rowGreenCounts[r] >= 2) {
                if (targetFirstRow == -1) targetFirstRow = r;
                targetLastRow = r;
                coherentGreenRows++;
            }
        }

        if (coherentGreenRows < 4 || targetLastRow <= targetFirstRow) {
            return new FishingAnalysisResult(false, false, 0.5f, 0.4f, 0.6f, 0f);
        }

        float targetTopY = (float) targetFirstRow / rows;
        float targetBottomY = (float) targetLastRow / rows;

        // Scan along the detected track columns for the fish indicator marker
        int fishWeightedRowSum = 0;
        int fishSampleCount = 0;
        int trackStartXOff = trackColStart * stepX;
        int trackEndXOff = Math.min(roiW - 1, trackColEnd * stepX);

        for (int r = 0, y = top; r < rows && y < bottom; r++, y += stepY) {
            frame.getPixels(rowPixels, 0, roiW, left, y, roiW, 1);
            for (int xOff = trackStartXOff; xOff <= trackEndXOff; xOff += stepX) {
                int pixel = rowPixels[xOff];
                if (isFishIndicatorColor(pixel, hsv)) {
                    fishWeightedRowSum += r;
                    fishSampleCount++;
                }
            }
        }

        boolean fishDetected = fishSampleCount >= 3;
        float fishCenterY = fishDetected
                ? Math.max(0f, Math.min(1f, ((float) fishWeightedRowSum / fishSampleCount) / rows))
                : (targetTopY + targetBottomY) * 0.5f;

        float confidence = Math.min(1f, (float) coherentGreenRows / Math.max(6f, rows * 0.25f));
        return new FishingAnalysisResult(
                true,
                fishDetected,
                fishCenterY,
                targetTopY,
                targetBottomY,
                confidence
        );
    }

    public static class OreColorStats {
        public final int greenCount;
        public final int purpleCount;
        public final int redCount;

        public OreColorStats(int greenCount, int purpleCount, int redCount) {
            this.greenCount = greenCount;
            this.purpleCount = purpleCount;
            this.redCount = redCount;
        }
    }

    @Nullable
    public static OreColorStats captureMiningColorSnapshot(@Nullable Bitmap frame) {
        if (frame == null || frame.isRecycled()) {
            return null;
        }
        int width = frame.getWidth();
        int height = frame.getHeight();
        Rect chatRoi = new Rect(
                (int) (width * 0.02f),
                (int) (height * 0.03f),
                (int) (width * 0.78f),
                (int) (height * 0.36f)
        );
        Rect toastRoi = new Rect(
                (int) (width * 0.18f),
                (int) (height * 0.62f),
                (int) (width * 0.82f),
                (int) (height * 0.90f)
        );
        OreColorStats chatStats = scanOreColors(frame, chatRoi);
        OreColorStats toastStats = scanOreColors(frame, toastRoi);
        return new OreColorStats(
                chatStats.greenCount + toastStats.greenCount,
                chatStats.purpleCount + toastStats.purpleCount,
                chatStats.redCount + toastStats.redCount
        );
    }

    /**
     * Analyzes notification/chat areas after mining wait to detect completion messages and ore color
     * (Green, Purple, or Red).
     */
    @NonNull
    public static MiningAnalysisResult analyzeMiningNotification(
            @Nullable Bitmap frame,
            float sensitivity
    ) {
        return analyzeMiningNotificationWithBaseline(frame, null, sensitivity);
    }

    @NonNull
    public static MiningAnalysisResult analyzeMiningNotificationWithBaseline(
            @Nullable Bitmap frame,
            @Nullable OreColorStats baseline,
            float sensitivity
    ) {
        if (frame == null || frame.isRecycled()) {
            return new MiningAnalysisResult(false, GameStateManager.OreType.NONE, "", 0f);
        }

        int width = frame.getWidth();
        int height = frame.getHeight();

        // Chat / server notification ROI (top-left to top-center) and center-bottom HUD ROI
        Rect chatRoi = new Rect(
                (int) (width * 0.02f),
                (int) (height * 0.03f),
                (int) (width * 0.78f),
                (int) (height * 0.36f)
        );
        Rect toastRoi = new Rect(
                (int) (width * 0.18f),
                (int) (height * 0.62f),
                (int) (width * 0.82f),
                (int) (height * 0.90f)
        );

        OreColorStats chatStats = scanOreColors(frame, chatRoi);
        OreColorStats toastStats = scanOreColors(frame, toastRoi);

        int rawGreen = chatStats.greenCount + toastStats.greenCount;
        int rawPurple = chatStats.purpleCount + toastStats.purpleCount;
        int rawRed = chatStats.redCount + toastStats.redCount;

        int greenScore = baseline != null ? Math.max(0, rawGreen - baseline.greenCount) : rawGreen;
        int purpleScore = baseline != null ? Math.max(0, rawPurple - baseline.purpleCount) : rawPurple;
        int redScore = baseline != null ? Math.max(0, rawRed - baseline.redCount) : rawRed;

        // Try ML Kit OCR on the chat/notification region for real text confirmation
        String ocrText = runOcrOnRegion(frame, chatRoi);
        String lowerText = ocrText.toLowerCase(Locale.ROOT);

        boolean keywordMatch = lowerText.contains("ore")
                || lowerText.contains("mine")
                || lowerText.contains("mining")
                || lowerText.contains("success")
                || lowerText.contains("received")
                || lowerText.contains("green")
                || lowerText.contains("purple")
                || lowerText.contains("red")
                || lowerText.contains("+1");

        // Determine dominant ore color
        int minClusterPixels = Math.max(12, Math.round(45 * (1.25f - sensitivity)));
        GameStateManager.OreType detectedOre = GameStateManager.OreType.NONE;
        int bestScore = 0;

        if (lowerText.contains("purple") || lowerText.contains("violet")) {
            detectedOre = GameStateManager.OreType.PURPLE;
            bestScore = Math.max(purpleScore, minClusterPixels);
        } else if (lowerText.contains("green")) {
            detectedOre = GameStateManager.OreType.GREEN;
            bestScore = Math.max(greenScore, minClusterPixels);
        } else if (lowerText.contains("red")) {
            detectedOre = GameStateManager.OreType.RED;
            bestScore = Math.max(redScore, minClusterPixels);
        } else {
            if (greenScore >= purpleScore && greenScore >= redScore && greenScore >= minClusterPixels) {
                detectedOre = GameStateManager.OreType.GREEN;
                bestScore = greenScore;
            } else if (purpleScore >= greenScore && purpleScore >= redScore && purpleScore >= minClusterPixels) {
                detectedOre = GameStateManager.OreType.PURPLE;
                bestScore = purpleScore;
            } else if (redScore >= greenScore && redScore >= purpleScore && redScore >= minClusterPixels) {
                detectedOre = GameStateManager.OreType.RED;
                bestScore = redScore;
            }
        }

        boolean completed = keywordMatch || detectedOre != GameStateManager.OreType.NONE;
        float normalizedScore = Math.min(1f, (float) bestScore / Math.max(20f, minClusterPixels * 2f));
        return new MiningAnalysisResult(completed, detectedOre, ocrText, normalizedScore);
    }

    @NonNull
    private static String runOcrOnRegion(Bitmap fullFrame, Rect roi) {
        Bitmap cropped = null;
        try {
            int w = Math.max(32, roi.width());
            int h = Math.max(32, roi.height());
            int left = Math.max(0, Math.min(fullFrame.getWidth() - w, roi.left));
            int top = Math.max(0, Math.min(fullFrame.getHeight() - h, roi.top));
            cropped = Bitmap.createBitmap(fullFrame, left, top, w, h);
            InputImage inputImage = InputImage.fromBitmap(cropped, 0);
            Text result = Tasks.await(getTextRecognizer().process(inputImage), 450, TimeUnit.MILLISECONDS);
            return result != null ? result.getText().trim() : "";
        } catch (Exception e) {
            Log.d(TAG, "OCR skipped/timed out: " + e.getMessage());
            return "";
        } finally {
            if (cropped != null && !cropped.isRecycled()) {
                cropped.recycle();
            }
        }
    }

    private static OreColorStats scanOreColors(Bitmap frame, Rect roi) {
        int greenCount = 0;
        int purpleCount = 0;
        int redCount = 0;
        int left = Math.max(0, roi.left);
        int top = Math.max(0, roi.top);
        int right = Math.min(frame.getWidth(), roi.right);
        int bottom = Math.min(frame.getHeight(), roi.bottom);
        int w = right - left;
        int h = bottom - top;
        if (w <= 4 || h <= 4) {
            return new OreColorStats(0, 0, 0);
        }

        int step = 3;
        float[] hsv = new float[3];
        int[] rowPixels = new int[w];
        for (int y = top; y < bottom; y += step) {
            frame.getPixels(rowPixels, 0, w, left, y, w, 1);
            for (int x = 0; x < w; x += step) {
                GameStateManager.OreType ore = classifyOreColor(rowPixels[x], hsv);
                if (ore == GameStateManager.OreType.GREEN) greenCount++;
                else if (ore == GameStateManager.OreType.PURPLE) purpleCount++;
                else if (ore == GameStateManager.OreType.RED) redCount++;
            }
        }
        return new OreColorStats(greenCount, purpleCount, redCount);
    }

    public static boolean isGreenTargetColor(int argb, float[] hsvBuffer) {
        Color.colorToHSV(argb, hsvBuffer);
        float hue = hsvBuffer[0];
        float sat = hsvBuffer[1];
        float val = hsvBuffer[2];
        return hue >= 82f && hue <= 158f && sat >= 0.42f && val >= 0.35f;
    }

    public static boolean isFishIndicatorColor(int argb, float[] hsvBuffer) {
        Color.colorToHSV(argb, hsvBuffer);
        float hue = hsvBuffer[0];
        float sat = hsvBuffer[1];
        float val = hsvBuffer[2];
        // Match bright white fish sprite OR vibrant orange/gold/cyan/blue fish marker inside track
        boolean brightWhite = sat <= 0.22f && val >= 0.86f;
        boolean warmFish = ((hue >= 14f && hue <= 62f) || hue >= 340f) && sat >= 0.55f && val >= 0.50f;
        boolean cyanFish = hue >= 175f && hue <= 230f && sat >= 0.48f && val >= 0.48f;
        return brightWhite || warmFish || cyanFish;
    }

    public static GameStateManager.OreType classifyOreColor(int argb, float[] hsvBuffer) {
        Color.colorToHSV(argb, hsvBuffer);
        float hue = hsvBuffer[0];
        float sat = hsvBuffer[1];
        float val = hsvBuffer[2];
        if (sat < 0.45f || val < 0.35f) {
            return GameStateManager.OreType.NONE;
        }
        if (hue >= 95f && hue <= 152f) {
            return GameStateManager.OreType.GREEN;
        }
        if (hue >= 262f && hue <= 316f) {
            return GameStateManager.OreType.PURPLE;
        }
        if (hue >= 342f || hue <= 16f) {
            return GameStateManager.OreType.RED;
        }
        return GameStateManager.OreType.NONE;
    }
}
