'use client';

import { useEffect, useRef, useCallback } from 'react';
import { Canvas, Rect, Circle, FabricImage, type FabricObject } from 'fabric';
import { useAnnotationStore } from '@/stores/annotationStore';
import { AnnotationType } from '@/constants';

export default function ScreenshotCanvas() {
  const canvasRef = useRef<HTMLCanvasElement>(null);
  const fabricRef = useRef<Canvas | null>(null);
  const { screenshots, activeScreenshotId, activeTool, addAnnotation, setSelectedAnnotation } = useAnnotationStore();

  const activeScreenshot = screenshots.find((s) => s.id === activeScreenshotId);

  useEffect(() => {
    if (!canvasRef.current) return;
    const canvas = new Canvas(canvasRef.current, {
      width: 800,
      height: 600,
      backgroundColor: '#0a0a1a',
      selection: activeTool === 'select',
    });
    fabricRef.current = canvas;

    canvas.on('selection:created', (e: any) => {
      const obj = e.selected?.[0];
      if (obj) setSelectedAnnotation((obj as FabricObject & { annotationId?: string }).annotationId || null);
    });

    canvas.on('selection:cleared', () => setSelectedAnnotation(null));

    return () => { canvas.dispose(); };
  }, []);

  useEffect(() => {
    const canvas = fabricRef.current;
    if (!canvas) return;
    canvas.selection = activeTool === 'select';
    canvas.forEachObject((obj: FabricObject) => { obj.selectable = activeTool === 'select'; });
  }, [activeTool]);

  useEffect(() => {
    const canvas = fabricRef.current;
    if (!canvas || !activeScreenshot) return;

    canvas.clear();
    FabricImage.fromURL(activeScreenshot.dataUrl).then((img) => {
      const scaleX = 800 / (activeScreenshot.width || 800);
      const scaleY = 600 / (activeScreenshot.height || 600);
      img.scaleX = scaleX;
      img.scaleY = scaleY;
      canvas.backgroundImage = img;
      canvas.renderAll();
    });

    activeScreenshot.annotations.forEach((ann) => {
      let obj: FabricObject;
      if (ann.type === AnnotationType.Region) {
        obj = new Rect({
          left: ann.x, top: ann.y, width: ann.w, height: ann.h,
          fill: '#a78bfa11', stroke: '#a78bfa', strokeWidth: 2,
          selectable: false,
        });
      } else if (ann.type === AnnotationType.Click) {
        obj = new Circle({
          left: ann.x - 6, top: ann.y - 6, radius: 6,
          fill: '#34d399', stroke: '#0f172a', strokeWidth: 2,
          selectable: false,
        });
      } else {
        return;
      }
      (obj as FabricObject & { annotationId?: string }).annotationId = ann.id;
      canvas.add(obj);
    });
    canvas.renderAll();
  }, [activeScreenshotId, activeScreenshot?.annotations.length]);

  const handleCanvasClick = useCallback((e: any) => {
    const canvas = fabricRef.current;
    if (!canvas || !activeScreenshotId || activeTool === 'select') return;

    const pointer = canvas.getScenePoint(e.e as MouseEvent);
    let annotation;

    if (activeTool === 'click') {
      annotation = {
        id: `ann-${Date.now()}`,
        type: AnnotationType.Click,
        x: Math.round(pointer.x),
        y: Math.round(pointer.y),
      };
      const circle = new Circle({
        left: pointer.x - 6, top: pointer.y - 6, radius: 6,
        fill: '#34d399', stroke: '#0f172a', strokeWidth: 2,
        selectable: false,
      });
      (circle as FabricObject & { annotationId?: string }).annotationId = annotation.id;
      canvas.add(circle);
      canvas.renderAll();
    }

    if (annotation) {
      addAnnotation(activeScreenshotId, annotation);
    }
  }, [activeTool, activeScreenshotId, addAnnotation]);

  useEffect(() => {
    const canvas = fabricRef.current;
    if (!canvas) return;
    canvas.on('mouse:down', handleCanvasClick);
    return () => { canvas.off('mouse:down', handleCanvasClick); };
  }, [handleCanvasClick]);

  return (
    <div className="relative">
      <canvas ref={canvasRef} />
      <div className="absolute bottom-2 left-2 bg-slate-900/90 rounded px-2 py-1 text-slate-400 text-[10px]">
        工具: {activeTool}
      </div>
    </div>
  );
}
