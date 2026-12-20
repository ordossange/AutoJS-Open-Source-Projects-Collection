export interface RegionAnnotation {
  id: string;
  type: 'region';
  x: number;
  y: number;
  w: number;
  h: number;
  label?: string;
}

export interface ClickAnnotation {
  id: string;
  type: 'click';
  x: number;
  y: number;
  label?: string;
}

export interface SwipeAnnotation {
  id: string;
  type: 'swipe';
  fromX: number;
  fromY: number;
  toX: number;
  toY: number;
  label?: string;
}

export type Annotation = RegionAnnotation | ClickAnnotation | SwipeAnnotation;

export interface ScreenshotData {
  id: string;
  name: string;
  dataUrl: string;
  width: number;
  height: number;
  annotations: Annotation[];
}
