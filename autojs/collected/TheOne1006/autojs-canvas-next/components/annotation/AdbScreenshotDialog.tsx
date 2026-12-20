'use client';

import { useState, useEffect, useCallback } from 'react';
import Modal from '@/components/common/Modal';
import type { AdbDevice } from '@/types/adb';
import { AdbDeviceState } from '@/constants';

interface AdbScreenshotDialogProps {
  projectId: string;
  /** 截图直接存入的目标类型，默认 'screenshot' */
  targetType?: 'screenshot' | 'template' | 'refImage';
  onClose: () => void;
  /** 确认回调，直接拿到 API 路径和文件名，无需二次上传 */
  onConfirm: (imageUrl: string, filename: string) => void;
}

export default function AdbScreenshotDialog({
  projectId,
  targetType = 'screenshot',
  onClose,
  onConfirm,
}: AdbScreenshotDialogProps) {
  const [devices, setDevices] = useState<AdbDevice[]>([]);
  const [selectedSerial, setSelectedSerial] = useState<string | null>(null);
  const [loading, setLoading] = useState(false);
  const [scanning, setScanning] = useState(false);
  /** 预览图 URL：直接使用 API 路径，无需 Blob URL */
  const [previewUrl, setPreviewUrl] = useState<string | null>(null);
  const [capturedFilename, setCapturedFilename] = useState<string | null>(null);
  const [error, setError] = useState<string | null>(null);

  const scanDevices = useCallback(async () => {
    setScanning(true);
    setError(null);
    setDevices([]);
    setSelectedSerial(null);

    try {
      const res = await fetch('/api/adb/devices');
      const data = await res.json();

      if (!res.ok) {
        throw new Error(data.error || '获取设备列表失败');
      }

      const onlineDevices = (data.devices as AdbDevice[]).filter(
        (d) => d.state === AdbDeviceState.Device,
      );

      setDevices(onlineDevices);

      if (onlineDevices.length > 0) {
        setSelectedSerial(onlineDevices[0].serial);
      }
    } catch (err) {
      setError(err instanceof Error ? err.message : '扫描设备失败');
    } finally {
      setScanning(false);
    }
  }, []);

  // 打开对话框时自动扫描
  useEffect(() => {
    scanDevices();
  }, [scanDevices]);

  const handleCapture = async () => {
    if (!selectedSerial) return;

    setLoading(true);
    setError(null);
    setPreviewUrl(null);

    try {
      const res = await fetch('/api/adb/screenshot', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          projectId,
          serial: selectedSerial,
          type: targetType,
        }),
      });

      const data = await res.json();

      if (!res.ok) {
        throw new Error(data.error || '截图失败');
      }

      // 直接使用 API 路径作为预览 URL，无需 Blob URL
      const imageUrl = `/api/projects/${projectId}/images/${data.filename}`;
      setPreviewUrl(imageUrl);
      setCapturedFilename(data.filename);
    } catch (err) {
      setError(err instanceof Error ? err.message : '截图失败');
    } finally {
      setLoading(false);
    }
  };

  const handleConfirm = () => {
    if (previewUrl && capturedFilename) {
      onConfirm(previewUrl, capturedFilename);
      onClose();
    }
  };

  const hasNoDevices = !scanning && devices.length === 0;

  return (
    <Modal title="ADB 截图" onClose={onClose} width={640}>
      <div className="space-y-4">
        {/* 设备选择区 */}
        <div>
          <div className="flex items-center justify-between mb-2">
            <span className="text-slate-300 text-sm">设备选择</span>
            <button
              onClick={scanDevices}
              disabled={scanning}
              className="text-slate-400 hover:text-slate-200 text-xs disabled:opacity-50"
            >
              {scanning ? '扫描中...' : '刷新'}
            </button>
          </div>

          {scanning && devices.length === 0 ? (
            <div className="text-slate-500 text-sm py-4 text-center">
              正在扫描设备...
            </div>
          ) : hasNoDevices ? (
            <div className="text-slate-500 text-sm py-4 text-center">
              未检测到已连接的设备
            </div>
          ) : (
            <div className="space-y-1">
              {devices.map((device) => (
                <label
                  key={device.serial}
                  className={`flex items-center gap-3 px-3 py-2 rounded cursor-pointer border ${
                    selectedSerial === device.serial
                      ? 'border-blue-500 bg-slate-700/50'
                      : 'border-slate-600 bg-slate-700/30 hover:bg-slate-700/50'
                  }`}
                >
                  <input
                    type="radio"
                    name="adb-device"
                    value={device.serial}
                    checked={selectedSerial === device.serial}
                    onChange={() => setSelectedSerial(device.serial)}
                    className="accent-blue-500"
                  />
                  <div className="flex-1 min-w-0">
                    <div className="text-slate-200 text-sm truncate">
                      {device.model || device.serial}
                    </div>
                    <div className="text-slate-500 text-xs truncate">
                      {device.serial}
                    </div>
                  </div>
                  <span
                    className={`text-xs px-1.5 py-0.5 rounded ${
                      device.state === AdbDeviceState.Device
                        ? 'bg-green-900/50 text-green-400'
                        : 'bg-yellow-900/50 text-yellow-400'
                    }`}
                  >
                    {device.state === AdbDeviceState.Device ? '已连接' : device.state}
                  </span>
                </label>
              ))}
            </div>
          )}
        </div>

        {/* 错误提示 */}
        {error && (
          <div className="text-red-400 text-sm bg-red-900/20 border border-red-800 rounded px-3 py-2">
            {error}
          </div>
        )}

        {/* 截图预览区 */}
        <div>
          <span className="text-slate-300 text-sm">截图预览</span>
          <div className="mt-2 bg-slate-900 border border-slate-600 rounded aspect-video flex items-center justify-center overflow-hidden">
            {loading ? (
              <div className="text-slate-500 text-sm">截图中...</div>
            ) : previewUrl ? (
              // eslint-disable-next-line @next/next/no-img-element
              <img src={previewUrl} alt="ADB 截图预览" className="max-w-full max-h-full object-contain" />
            ) : (
              <div className="text-slate-600 text-sm">点击截图后显示预览</div>
            )}
          </div>
        </div>

        {/* 操作按钮 */}
        <div className="flex justify-between pt-2">
          <button
            onClick={handleCapture}
            disabled={!selectedSerial || loading || hasNoDevices}
            className="bg-blue-600 hover:bg-blue-700 disabled:opacity-50 disabled:cursor-not-allowed text-white rounded px-4 py-1.5 text-sm"
          >
            {loading ? '截图中...' : '截图'}
          </button>
          <div className="flex gap-2">
            <button
              onClick={onClose}
              className="bg-slate-700 border border-slate-600 hover:bg-slate-600 text-slate-200 rounded px-4 py-1.5 text-sm"
            >
              取消
            </button>
            <button
              onClick={handleConfirm}
              disabled={!previewUrl}
              className="bg-green-600 hover:bg-green-700 disabled:opacity-50 disabled:cursor-not-allowed text-white rounded px-4 py-1.5 text-sm"
            >
              确认上传
            </button>
          </div>
        </div>
      </div>
    </Modal>
  );
}
