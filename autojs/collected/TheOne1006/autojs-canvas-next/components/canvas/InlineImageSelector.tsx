'use client';

import { useState, useRef, useCallback, useMemo, useEffect } from 'react';
import type { Region } from '@/types/config';
import { SelectorMode } from '@/constants';
import { computeImgRect, mouseToCoords, toRegion, imgCoordToStyle } from '@/utils/imageSelector';

interface InlineImageSelectorProps {
  projectId: string;
  refImages: string[];
  mode: 'region' | 'click';
  /** Controlled region value (for region mode) */
  region?: Region | null;
  /** Controlled point value (for click mode) */
  point?: { x: number; y: number } | null;
  /** Real-time region change callback */
  onRegionChange?: (region: Region) => void;
  /** Real-time point change callback */
  onPointChange?: (point: { x: number; y: number }) => void;
  /** Read-only preview mode — shows image but disables interaction */
  readOnly?: boolean;
}

export default function InlineImageSelector({
  projectId,
  refImages,
  mode,
  region = null,
  point = null,
  onRegionChange,
  onPointChange,
  readOnly = false,
}: InlineImageSelectorProps) {
  const [currentImageIndex, setCurrentImageIndex] = useState(0);
  const [imgNatural, setImgNatural] = useState({ w: 0, h: 0 });

  // Drawing state (refs to avoid re-renders during drag)
  const isDrawing = useRef(false);
  const drawStart = useRef<{ x: number; y: number } | null>(null);
  const containerRef = useRef<HTMLDivElement>(null);

  // Live drag preview
  const [dragRegion, setDragRegion] = useState<Region | null>(null);

  // Crosshair cursor state
  const [cursorImg, setCursorImg] = useState<{ x: number; y: number } | null>(null);
  const [cursorContainer, setCursorContainer] = useState<{ x: number; y: number } | null>(null);
  const [overImage, setOverImage] = useState(false);

  // Container dimensions (responsive)
  const [containerSize, setContainerSize] = useState({ width: 600, height: 450 });

  // Observe container resize
  useEffect(() => {
    const container = containerRef.current;
    if (!container) return;
    const observer = new ResizeObserver((entries) => {
      const entry = entries[0];
      if (entry) {
        setContainerSize({
          width: Math.floor(entry.contentRect.width),
          height: Math.floor(entry.contentRect.height),
        });
      }
    });
    observer.observe(container);
    return () => observer.disconnect();
  }, []);

  // Compute the actual image display rect within the container (object-contain behavior)
  const imgRect = useMemo(
    () => computeImgRect(imgNatural.w, imgNatural.h, containerSize.width, containerSize.height),
    [imgNatural, containerSize],
  );

  // Convert mouse event to image pixel coords + container coords
  const handleMouseToCoords = useCallback((e: React.MouseEvent) => {
    const container = containerRef.current;
    if (!container) return null;
    return mouseToCoords(e, container, imgRect, imgNatural.w, imgNatural.h);
  }, [imgRect, imgNatural]);

  // Mouse handlers for region mode
  const handleRegionMouseDown = useCallback((e: React.MouseEvent) => {
    if (mode !== SelectorMode.Region || readOnly) return;
    const coords = handleMouseToCoords(e);
    if (!coords || !coords.overImage) return;
    isDrawing.current = true;
    drawStart.current = coords.img;
    setDragRegion(null);
  }, [mode, readOnly, handleMouseToCoords]);

  const handleMouseMove = useCallback((e: React.MouseEvent) => {
    const coords = handleMouseToCoords(e);
    if (!coords) {
      setCursorImg(null);
      setCursorContainer(null);
      return;
    }

    if (coords.overImage) {
      setCursorImg(coords.img);
      setCursorContainer(coords.container);
      setOverImage(true);
    } else {
      setCursorImg(null);
      setCursorContainer(null);
      setOverImage(false);
    }

    if (!isDrawing.current || !drawStart.current) return;
    setDragRegion(toRegion(drawStart.current, coords.img));
  }, [handleMouseToCoords]);

  const handleRegionMouseUp = useCallback((e: React.MouseEvent) => {
    if (!isDrawing.current || !drawStart.current) return;
    const coords = handleMouseToCoords(e);
    if (!coords) return;

    const newRegion = toRegion(drawStart.current, coords.img);
    isDrawing.current = false;
    drawStart.current = null;
    setDragRegion(null);

    if (newRegion[2] > 0 && newRegion[3] > 0) {
      onRegionChange?.(newRegion);
    }
  }, [handleMouseToCoords, onRegionChange]);

  // Mouse handler for click mode
  const handleClick = useCallback((e: React.MouseEvent) => {
    if (mode !== SelectorMode.Click || readOnly) return;
    const coords = handleMouseToCoords(e);
    if (!coords || !coords.overImage) return;
    onPointChange?.(coords.img);
  }, [mode, readOnly, handleMouseToCoords, onPointChange]);

  const handleMouseLeave = useCallback(() => {
    if (isDrawing.current) {
      isDrawing.current = false;
      drawStart.current = null;
      setDragRegion(null);
    }
    setCursorImg(null);
    setCursorContainer(null);
    setOverImage(false);
  }, []);

  const filename = refImages[currentImageIndex];
  const imageUrl = filename ? `/api/projects/${projectId}/images/${filename}` : null;

  return (
    <div className="flex flex-col h-full">
      {/* Thumbnail bar */}
      {refImages.length > 1 && (
        <div className="flex gap-1.5 p-2 border-b border-slate-700 overflow-x-auto shrink-0">
          {refImages.map((fn, index) => (
            <button
              key={fn}
              onClick={() => {
                setCurrentImageIndex(index);
                setDragRegion(null);
                setImgNatural({ w: 0, h: 0 });
              }}
              className={`flex-shrink-0 w-14 h-10 rounded border-2 overflow-hidden transition-colors ${
                index === currentImageIndex
                  ? 'border-blue-500'
                  : 'border-slate-600 hover:border-slate-400'
              }`}
            >
              <img
                src={`/api/projects/${projectId}/images/${fn}`}
                alt={`Reference ${index + 1}`}
                className="w-full h-full object-cover"
              />
            </button>
          ))}
        </div>
      )}

      {/* Image area */}
      <div className="flex-1 min-h-0 p-2">
        <div
          ref={containerRef}
          className="relative w-full h-full select-none"
          style={{ cursor: !readOnly && overImage ? 'none' : 'default' }}
          onMouseDown={mode === SelectorMode.Region ? handleRegionMouseDown : handleClick}
          onMouseMove={handleMouseMove}
          onMouseUp={handleRegionMouseUp}
          onMouseLeave={handleMouseLeave}
        >
          {imageUrl ? (
            <img
              src={imageUrl}
              alt="Reference"
              className="pointer-events-none"
              draggable={false}
              style={{
                position: 'absolute',
                left: imgRect.left,
                top: imgRect.top,
                width: imgRect.width,
                height: imgRect.height,
              }}
              onLoad={(e) => {
                const img = e.currentTarget;
                setImgNatural({ w: img.naturalWidth, h: img.naturalHeight });
              }}
            />
          ) : (
            <div className="w-full h-full flex items-center justify-center text-slate-500 text-xs">
              No reference images
            </div>
          )}

          {/* Overlays — positioned in image-pixel space */}
          {imgNatural.w > 0 && (
            <div
              className="absolute pointer-events-none"
              style={{
                left: imgRect.left,
                top: imgRect.top,
                width: imgRect.width,
                height: imgRect.height,
              }}
            >
              {/* Region overlay — drag preview (dashed) */}
              {mode === SelectorMode.Region && dragRegion && (
                <>
                  <div
                    style={imgCoordToStyle(dragRegion[0], dragRegion[1], dragRegion[2], dragRegion[3], imgRect.scale)}
                    className="border-[3px] border-dashed border-blue-400 bg-blue-500/20 shadow-[0_0_12px_rgba(59,130,246,0.5)]"
                  />
                  <div
                    style={{
                      ...imgCoordToStyle(dragRegion[0], dragRegion[1], undefined, undefined, imgRect.scale),
                      transform: 'translateY(-100%)',
                    }}
                    className="absolute text-sm font-medium text-white bg-slate-900/90 border border-slate-500 px-2 py-1 rounded whitespace-nowrap"
                  >
                    [{dragRegion[0]}, {dragRegion[1]}, {dragRegion[2]}, {dragRegion[3]}]
                  </div>
                </>
              )}

              {/* Region overlay — committed (solid) */}
              {mode === SelectorMode.Region && !dragRegion && region && (
                <>
                  <div
                    style={imgCoordToStyle(region[0], region[1], region[2], region[3], imgRect.scale)}
                    className="border-[3px] border-blue-400 bg-blue-500/30 shadow-[0_0_12px_rgba(59,130,246,0.5)]"
                  />
                  <div
                    style={{
                      ...imgCoordToStyle(region[0], region[1], undefined, undefined, imgRect.scale),
                      transform: 'translateY(-100%)',
                    }}
                    className="absolute text-sm font-medium text-white bg-slate-900/90 border border-slate-500 px-2 py-1 rounded whitespace-nowrap"
                  >
                    [{region[0]}, {region[1]}, {region[2]}, {region[3]}]
                  </div>
                </>
              )}

              {/* Point overlay */}
              {mode === SelectorMode.Click && point && (
                <>
                  <div
                    style={{
                      ...imgCoordToStyle(point.x, point.y, undefined, undefined, imgRect.scale),
                      transform: 'translate(-50%, -50%)',
                    }}
                    className="absolute w-4 h-4 rounded-full bg-red-500 border-2 border-white shadow-[0_0_10px_rgba(239,68,68,0.6)]"
                  />
                  <div
                    style={{
                      ...imgCoordToStyle(point.x, point.y, undefined, undefined, imgRect.scale),
                      transform: 'translate(8px, -50%)',
                    }}
                    className="absolute text-sm font-medium text-white bg-slate-900/90 border border-slate-500 px-2 py-1 rounded whitespace-nowrap"
                  >
                    ({point.x}, {point.y})
                  </div>
                </>
              )}
            </div>
          )}

          {/* Crosshair cursor — in container space */}
          {!readOnly && cursorContainer && cursorImg && (
            <>
              <div
                className="absolute top-0 bottom-0 w-px bg-white/50 pointer-events-none"
                style={{ left: cursorContainer.x }}
              />
              <div
                className="absolute left-0 right-0 h-px bg-white/50 pointer-events-none"
                style={{ top: cursorContainer.y }}
              />
              <div
                className="absolute w-1.5 h-1.5 rounded-full bg-white pointer-events-none"
                style={{
                  left: cursorContainer.x,
                  top: cursorContainer.y,
                  transform: 'translate(-50%, -50%)',
                }}
              />
              <div
                className="absolute text-[11px] text-amber-300 bg-slate-900/90 border border-slate-600 px-2 py-1 rounded pointer-events-none whitespace-nowrap"
                style={{
                  left: cursorContainer.x + 14,
                  top: cursorContainer.y - 10,
                }}
              >
                ({cursorImg.x}, {cursorImg.y})
              </div>
            </>
          )}
        </div>
      </div>
    </div>
  );
}
