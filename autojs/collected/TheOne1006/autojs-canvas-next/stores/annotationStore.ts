import { create } from 'zustand';
import type { ScreenshotData, Annotation } from '@/types/annotation';

/** Available annotation drawing tools on the screenshot canvas. */
type AnnotationTool = 'select' | 'region' | 'click' | 'swipe';

/**
 * Annotation store for the screenshot annotation editor.
 *
 * @description Manages a list of {@link ScreenshotData} objects (each with
 * its own annotation list), the active screenshot, the active drawing tool,
 * and the selected annotation. Used by the annotation page to render the
 * screenshot canvas and annotation controls.
 */

interface AnnotationState {
  /** All loaded screenshots with their annotations. */
  screenshots: ScreenshotData[];
  /** ID of the currently displayed screenshot, or null. */
  activeScreenshotId: string | null;
  /** The currently selected drawing tool. */
  activeTool: AnnotationTool;
  /** ID of the selected annotation, or null. */
  selectedAnnotationId: string | null;

  /**
   * Adds a new screenshot and sets it as active.
   *
   * @param screenshot - The screenshot data to add.
   */
  addScreenshot: (screenshot: ScreenshotData) => void;

  /**
   * Removes a screenshot by ID. If it was active, falls back to the first
   * remaining screenshot.
   *
   * @param id - The screenshot ID to remove.
   */
  removeScreenshot: (id: string) => void;

  /** Switches the active screenshot. */
  setActiveScreenshot: (id: string | null) => void;

  /** Switches the active drawing tool. */
  setActiveTool: (tool: AnnotationTool) => void;

  /** Selects an annotation (or deselects if null). */
  setSelectedAnnotation: (id: string | null) => void;

  /**
   * Replaces the entire screenshot list (used when loading from API).
   * Auto-selects the first screenshot.
   *
   * @param screenshots - The full screenshot array to load.
   */
  loadScreenshots: (screenshots: ScreenshotData[]) => void;

  /**
   * Adds an annotation to a specific screenshot.
   *
   * @param screenshotId - The target screenshot ID.
   * @param annotation - The annotation to add.
   */
  addAnnotation: (screenshotId: string, annotation: Annotation) => void;

  /**
   * Merges partial data into an existing annotation.
   *
   * @param screenshotId - The screenshot containing the annotation.
   * @param annotationId - The annotation ID to update.
   * @param data - Partial annotation fields to merge.
   */
  updateAnnotation: (screenshotId: string, annotationId: string, data: Partial<Annotation>) => void;

  /**
   * Removes an annotation from a screenshot.
   *
   * @param screenshotId - The screenshot containing the annotation.
   * @param annotationId - The annotation ID to remove.
   */
  removeAnnotation: (screenshotId: string, annotationId: string) => void;
}

export const useAnnotationStore = create<AnnotationState>((set, get) => ({
  screenshots: [],
  activeScreenshotId: null,
  activeTool: 'select',
  selectedAnnotationId: null,

  addScreenshot: (screenshot) => {
    set({
      screenshots: [...get().screenshots, screenshot],
      activeScreenshotId: screenshot.id,
    });
  },

  removeScreenshot: (id) => {
    const remaining = get().screenshots.filter((s) => s.id !== id);
    set({
      screenshots: remaining,
      activeScreenshotId: get().activeScreenshotId === id
        ? (remaining[0]?.id ?? null)
        : get().activeScreenshotId,
    });
  },

  setActiveScreenshot: (id) => set({ activeScreenshotId: id }),
  setActiveTool: (tool) => set({ activeTool: tool }),
  setSelectedAnnotation: (id) => set({ selectedAnnotationId: id }),

  loadScreenshots: (screenshots) => {
    set({
      screenshots,
      activeScreenshotId: screenshots[0]?.id ?? null,
      selectedAnnotationId: null,
    });
  },

  addAnnotation: (screenshotId, annotation) => {
    set({
      screenshots: get().screenshots.map((s) =>
        s.id === screenshotId
          ? { ...s, annotations: [...s.annotations, annotation] }
          : s
      ),
    });
  },

  updateAnnotation: (screenshotId, annotationId, data) => {
    set({
      screenshots: get().screenshots.map((s) =>
        s.id === screenshotId
          ? {
              ...s,
              annotations: s.annotations.map((a) =>
                a.id === annotationId ? { ...a, ...data } as Annotation : a
              ),
            }
          : s
      ),
    });
  },

  removeAnnotation: (screenshotId, annotationId) => {
    set({
      screenshots: get().screenshots.map((s) =>
        s.id === screenshotId
          ? { ...s, annotations: s.annotations.filter((a) => a.id !== annotationId) }
          : s
      ),
    });
  },
}));
